package com.example.legacy.service;

import com.example.legacy.dto.TimeOffRequestDTO;
import com.example.legacy.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityNotFoundException;
import java.text.SimpleDateFormat;
import java.util.*;

@Service
@Transactional
public class TimeOffService {

    @Autowired
    private TimeOffRequestRepository timeOffRequestRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private NotificationRepository notificationRepository;

    public List<TimeOffRequest> getAllRequests() {
        List<TimeOffRequest> requests = timeOffRequestRepository.findAll();
        Collections.sort(requests, new Comparator<TimeOffRequest>() {
            @Override
            public int compare(TimeOffRequest r1, TimeOffRequest r2) {
                if (r1.getCreatedDate() == null || r2.getCreatedDate() == null) {
                    return 0;
                }
                return r2.getCreatedDate().compareTo(r1.getCreatedDate());
            }
        });
        return requests;
    }

    public TimeOffRequest getRequestById(Long id) {
        Optional<TimeOffRequest> optional = timeOffRequestRepository.findById(id);
        if (optional.isPresent()) {
            return optional.get();
        } else {
            throw new EntityNotFoundException("Time off request not found with id: " + id);
        }
    }

    public TimeOffRequest createRequest(Long employeeId, TimeOffRequest request) {
        Optional<Employee> optionalEmployee = employeeRepository.findById(employeeId);
        if (!optionalEmployee.isPresent()) {
            throw new EntityNotFoundException("Employee not found with id: " + employeeId);
        }
        Employee employee = optionalEmployee.get();

        request.setEmployee(employee);
        request.setEmployeeName(employee.getFirstName() + " " + employee.getLastName());
        request.setStatus(TimeOffRequest.STATUS_PENDING);
        request.setCreatedDate(new Date());

        if (request.getTotalDays() == null) {
            request.setTotalDays(calculateBusinessDays(request.getStartDate(), request.getEndDate()));
        }

        TimeOffRequest saved = timeOffRequestRepository.save(request);

        // Create notification for the employee
        Notification notification = new Notification(
                employee.getFirstName() + " " + employee.getLastName(),
                "Time Off Request Submitted",
                "Your " + request.getRequestType() + " request for " + request.getTotalDays() +
                        " days has been submitted and is pending approval.",
                Notification.TYPE_INFO
        );
        notification.setEmployee(employee);
        notification.setRelatedEntityType("TimeOffRequest");
        notification.setRelatedEntityId(saved.getId());
        notificationRepository.save(notification);

        return saved;
    }

    public TimeOffRequest approveRequest(Long id, String reviewerName, String notes) {
        TimeOffRequest request = getRequestById(id);
        request.setStatus(TimeOffRequest.STATUS_APPROVED);
        request.setReviewedBy(reviewerName);
        request.setReviewedDate(new Date());
        request.setReviewNotes(notes);

        // Create notification
        Notification notification = new Notification(
                request.getEmployeeName(),
                "Time Off Request Approved",
                "Your " + request.getRequestType() + " request has been approved by " + reviewerName + ".",
                Notification.TYPE_INFO
        );
        notification.setEmployee(request.getEmployee());
        notification.setRelatedEntityType("TimeOffRequest");
        notification.setRelatedEntityId(request.getId());
        notificationRepository.save(notification);

        return timeOffRequestRepository.save(request);
    }

    public TimeOffRequest rejectRequest(Long id, String reviewerName, String notes) {
        TimeOffRequest request = getRequestById(id);
        request.setStatus(TimeOffRequest.STATUS_REJECTED);
        request.setReviewedBy(reviewerName);
        request.setReviewedDate(new Date());
        request.setReviewNotes(notes);

        // Create notification
        Notification notification = new Notification(
                request.getEmployeeName(),
                "Time Off Request Rejected",
                "Your " + request.getRequestType() + " request has been rejected by " +
                        reviewerName + ". Reason: " + notes,
                Notification.TYPE_WARNING
        );
        notification.setEmployee(request.getEmployee());
        notification.setRelatedEntityType("TimeOffRequest");
        notification.setRelatedEntityId(request.getId());
        notificationRepository.save(notification);

        return timeOffRequestRepository.save(request);
    }

    public TimeOffRequest cancelRequest(Long id) {
        TimeOffRequest request = getRequestById(id);
        request.setStatus(TimeOffRequest.STATUS_CANCELLED);
        return timeOffRequestRepository.save(request);
    }

    public List<TimeOffRequest> getRequestsByEmployee(Long employeeId) {
        return timeOffRequestRepository.findByEmployeeId(employeeId);
    }

    public List<TimeOffRequest> getPendingRequests() {
        return timeOffRequestRepository.findPendingRequests();
    }

    public List<TimeOffRequest> getRequestsByStatus(String status) {
        return timeOffRequestRepository.findByStatus(status);
    }

    /**
     * Legacy: calculate business days manually
     */
    private Integer calculateBusinessDays(Date start, Date end) {
        if (start == null || end == null) {
            return Integer.valueOf(0);
        }
        Calendar startCal = Calendar.getInstance();
        startCal.setTime(start);
        Calendar endCal = Calendar.getInstance();
        endCal.setTime(end);

        int businessDays = 0;
        while (startCal.before(endCal) || startCal.equals(endCal)) {
            int dayOfWeek = startCal.get(Calendar.DAY_OF_WEEK);
            if (dayOfWeek != Calendar.SATURDAY && dayOfWeek != Calendar.SUNDAY) {
                businessDays = businessDays + 1;
            }
            startCal.add(Calendar.DATE, 1);
        }
        return Integer.valueOf(businessDays);
    }

    /**
     * Legacy: get remaining PTO balance using manual calculation
     */
    public Integer getRemainingPTODays(Long employeeId, Integer annualAllowance) {
        List<TimeOffRequest> requests = timeOffRequestRepository.findByEmployeeId(employeeId);
        int usedDays = 0;
        for (int i = 0; i < requests.size(); i++) {
            TimeOffRequest request = requests.get(i);
            if (TimeOffRequest.STATUS_APPROVED.equals(request.getStatus())) {
                if (request.getTotalDays() != null) {
                    usedDays = usedDays + request.getTotalDays().intValue();
                }
            }
        }
        return Integer.valueOf(annualAllowance.intValue() - usedDays);
    }

    public TimeOffRequestDTO convertToDTO(TimeOffRequest request) {
        TimeOffRequestDTO dto = new TimeOffRequestDTO();
        dto.setId(request.getId());
        if (request.getEmployee() != null) {
            dto.setEmployeeId(request.getEmployee().getId());
        }
        dto.setEmployeeName(request.getEmployeeName());
        dto.setRequestType(request.getRequestType());
        dto.setStatus(request.getStatus());
        dto.setTotalDays(request.getTotalDays());
        dto.setReason(request.getReason());
        dto.setReviewedBy(request.getReviewedBy());
        dto.setReviewNotes(request.getReviewNotes());

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        if (request.getStartDate() != null) {
            dto.setStartDate(sdf.format(request.getStartDate()));
        }
        if (request.getEndDate() != null) {
            dto.setEndDate(sdf.format(request.getEndDate()));
        }
        SimpleDateFormat sdfTimestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        if (request.getCreatedDate() != null) {
            dto.setCreatedDate(sdfTimestamp.format(request.getCreatedDate()));
        }

        return dto;
    }

    public List<TimeOffRequestDTO> convertToDTOList(List<TimeOffRequest> requests) {
        List<TimeOffRequestDTO> dtoList = new ArrayList<TimeOffRequestDTO>();
        for (TimeOffRequest request : requests) {
            dtoList.add(convertToDTO(request));
        }
        return dtoList;
    }
}
