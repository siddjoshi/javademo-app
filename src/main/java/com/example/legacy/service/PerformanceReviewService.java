package com.example.legacy.service;

import com.example.legacy.dto.PerformanceReviewDTO;
import com.example.legacy.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityNotFoundException;
import java.text.SimpleDateFormat;
import java.util.*;

@Service
@Transactional
public class PerformanceReviewService {

    @Autowired
    private PerformanceReviewRepository performanceReviewRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private NotificationRepository notificationRepository;

    public List<PerformanceReview> getAllReviews() {
        List<PerformanceReview> reviews = performanceReviewRepository.findAll();
        Collections.sort(reviews, new Comparator<PerformanceReview>() {
            @Override
            public int compare(PerformanceReview r1, PerformanceReview r2) {
                if (r1.getCreatedDate() == null || r2.getCreatedDate() == null) {
                    return 0;
                }
                return r2.getCreatedDate().compareTo(r1.getCreatedDate());
            }
        });
        return reviews;
    }

    public PerformanceReview getReviewById(Long id) {
        Optional<PerformanceReview> optional = performanceReviewRepository.findById(id);
        if (optional.isPresent()) {
            return optional.get();
        } else {
            throw new EntityNotFoundException("Performance review not found with id: " + id);
        }
    }

    public PerformanceReview createReview(Long employeeId, PerformanceReview review) {
        Optional<Employee> optionalEmployee = employeeRepository.findById(employeeId);
        if (!optionalEmployee.isPresent()) {
            throw new EntityNotFoundException("Employee not found with id: " + employeeId);
        }
        Employee employee = optionalEmployee.get();

        review.setEmployee(employee);
        review.setEmployeeName(employee.getFirstName() + " " + employee.getLastName());
        review.setStatus(PerformanceReview.STATUS_DRAFT);
        review.setCreatedDate(new Date());

        return performanceReviewRepository.save(review);
    }

    public PerformanceReview updateReview(Long id, PerformanceReview reviewDetails) {
        PerformanceReview review = getReviewById(id);
        review.setReviewerName(reviewDetails.getReviewerName());
        review.setRating(reviewDetails.getRating());
        review.setStrengths(reviewDetails.getStrengths());
        review.setAreasForImprovement(reviewDetails.getAreasForImprovement());
        review.setGoals(reviewDetails.getGoals());
        review.setManagerComments(reviewDetails.getManagerComments());
        return performanceReviewRepository.save(review);
    }

    public PerformanceReview submitReview(Long id) {
        PerformanceReview review = getReviewById(id);
        review.setStatus(PerformanceReview.STATUS_SUBMITTED);
        review.setSubmittedDate(new Date());

        // Create notification for the employee
        Notification notification = new Notification(
                review.getEmployeeName(),
                "Performance Review Available",
                "Your performance review for " + review.getReviewPeriod() +
                        " has been submitted by " + review.getReviewerName() +
                        ". Please review and acknowledge.",
                Notification.TYPE_ACTION_REQUIRED
        );
        notification.setEmployee(review.getEmployee());
        notification.setRelatedEntityType("PerformanceReview");
        notification.setRelatedEntityId(review.getId());
        notificationRepository.save(notification);

        return performanceReviewRepository.save(review);
    }

    public PerformanceReview acknowledgeReview(Long id, String employeeComments) {
        PerformanceReview review = getReviewById(id);
        review.setStatus(PerformanceReview.STATUS_ACKNOWLEDGED);
        review.setAcknowledgedDate(new Date());
        review.setEmployeeComments(employeeComments);
        return performanceReviewRepository.save(review);
    }

    public List<PerformanceReview> getReviewsByEmployee(Long employeeId) {
        return performanceReviewRepository.findByEmployeeId(employeeId);
    }

    public List<PerformanceReview> getReviewsByPeriod(String period) {
        return performanceReviewRepository.findByReviewPeriod(period);
    }

    public List<PerformanceReview> getReviewsByStatus(String status) {
        return performanceReviewRepository.findByStatus(status);
    }

    /**
     * Legacy: calculate average rating using manual iteration
     */
    public Double calculateAverageRating(List<PerformanceReview> reviews) {
        if (reviews == null || reviews.isEmpty()) {
            return Double.valueOf(0.0);
        }
        double totalRating = 0.0;
        int count = 0;
        for (int i = 0; i < reviews.size(); i++) {
            PerformanceReview review = reviews.get(i);
            if (review.getRating() != null) {
                totalRating = totalRating + review.getRating().doubleValue();
                count = count + 1;
            }
        }
        if (count == 0) {
            return Double.valueOf(0.0);
        }
        double average = totalRating / (double) count;
        return Double.valueOf(Math.round(average * 100.0) / 100.0);
    }

    /**
     * Legacy: get rating distribution using manual counting
     */
    public Map<Integer, Integer> getRatingDistribution(String period) {
        List<PerformanceReview> reviews = performanceReviewRepository.findByReviewPeriod(period);
        Map<Integer, Integer> distribution = new HashMap<Integer, Integer>();
        distribution.put(Integer.valueOf(1), Integer.valueOf(0));
        distribution.put(Integer.valueOf(2), Integer.valueOf(0));
        distribution.put(Integer.valueOf(3), Integer.valueOf(0));
        distribution.put(Integer.valueOf(4), Integer.valueOf(0));
        distribution.put(Integer.valueOf(5), Integer.valueOf(0));

        for (PerformanceReview review : reviews) {
            if (review.getRating() != null) {
                Integer currentCount = distribution.get(review.getRating());
                distribution.put(review.getRating(), Integer.valueOf(currentCount.intValue() + 1));
            }
        }

        return distribution;
    }

    public PerformanceReviewDTO convertToDTO(PerformanceReview review) {
        PerformanceReviewDTO dto = new PerformanceReviewDTO();
        dto.setId(review.getId());
        if (review.getEmployee() != null) {
            dto.setEmployeeId(review.getEmployee().getId());
        }
        dto.setEmployeeName(review.getEmployeeName());
        dto.setReviewerName(review.getReviewerName());
        dto.setReviewPeriod(review.getReviewPeriod());
        dto.setRating(review.getRating());
        dto.setStrengths(review.getStrengths());
        dto.setAreasForImprovement(review.getAreasForImprovement());
        dto.setGoals(review.getGoals());
        dto.setManagerComments(review.getManagerComments());
        dto.setEmployeeComments(review.getEmployeeComments());
        dto.setStatus(review.getStatus());

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        if (review.getCreatedDate() != null) {
            dto.setCreatedDate(sdf.format(review.getCreatedDate()));
        }
        if (review.getSubmittedDate() != null) {
            dto.setSubmittedDate(sdf.format(review.getSubmittedDate()));
        }

        return dto;
    }

    public List<PerformanceReviewDTO> convertToDTOList(List<PerformanceReview> reviews) {
        List<PerformanceReviewDTO> dtoList = new ArrayList<PerformanceReviewDTO>();
        for (PerformanceReview review : reviews) {
            dtoList.add(convertToDTO(review));
        }
        return dtoList;
    }
}
