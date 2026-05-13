package com.example.legacy.controller;

import com.example.legacy.dto.PerformanceReviewDTO;
import com.example.legacy.model.PerformanceReview;
import com.example.legacy.service.PerformanceReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reviews")
public class PerformanceReviewController {

    @Autowired
    private PerformanceReviewService performanceReviewService;

    @RequestMapping(value = "", method = RequestMethod.GET)
    public ResponseEntity<List<PerformanceReviewDTO>> getAllReviews() {
        List<PerformanceReview> reviews = performanceReviewService.getAllReviews();
        List<PerformanceReviewDTO> dtoList = performanceReviewService.convertToDTOList(reviews);
        return new ResponseEntity<List<PerformanceReviewDTO>>(dtoList, HttpStatus.OK);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public ResponseEntity<PerformanceReviewDTO> getReviewById(@PathVariable Long id) {
        PerformanceReview review = performanceReviewService.getReviewById(id);
        PerformanceReviewDTO dto = performanceReviewService.convertToDTO(review);
        return new ResponseEntity<PerformanceReviewDTO>(dto, HttpStatus.OK);
    }

    @RequestMapping(value = "/employee/{employeeId}", method = RequestMethod.POST)
    public ResponseEntity<PerformanceReviewDTO> createReview(
            @PathVariable Long employeeId,
            @Valid @RequestBody PerformanceReview review) {
        PerformanceReview saved = performanceReviewService.createReview(employeeId, review);
        PerformanceReviewDTO dto = performanceReviewService.convertToDTO(saved);
        return new ResponseEntity<PerformanceReviewDTO>(dto, HttpStatus.CREATED);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.PUT)
    public ResponseEntity<PerformanceReviewDTO> updateReview(
            @PathVariable Long id,
            @Valid @RequestBody PerformanceReview reviewDetails) {
        PerformanceReview updated = performanceReviewService.updateReview(id, reviewDetails);
        PerformanceReviewDTO dto = performanceReviewService.convertToDTO(updated);
        return new ResponseEntity<PerformanceReviewDTO>(dto, HttpStatus.OK);
    }

    @RequestMapping(value = "/{id}/submit", method = RequestMethod.PUT)
    public ResponseEntity<PerformanceReviewDTO> submitReview(@PathVariable Long id) {
        PerformanceReview submitted = performanceReviewService.submitReview(id);
        PerformanceReviewDTO dto = performanceReviewService.convertToDTO(submitted);
        return new ResponseEntity<PerformanceReviewDTO>(dto, HttpStatus.OK);
    }

    @RequestMapping(value = "/{id}/acknowledge", method = RequestMethod.PUT)
    public ResponseEntity<PerformanceReviewDTO> acknowledgeReview(
            @PathVariable Long id,
            @RequestParam(required = false) String comments) {
        PerformanceReview acknowledged = performanceReviewService.acknowledgeReview(id, comments);
        PerformanceReviewDTO dto = performanceReviewService.convertToDTO(acknowledged);
        return new ResponseEntity<PerformanceReviewDTO>(dto, HttpStatus.OK);
    }

    @RequestMapping(value = "/employee/{employeeId}", method = RequestMethod.GET)
    public ResponseEntity<List<PerformanceReviewDTO>> getReviewsByEmployee(
            @PathVariable Long employeeId) {
        List<PerformanceReview> reviews = performanceReviewService.getReviewsByEmployee(employeeId);
        List<PerformanceReviewDTO> dtoList = performanceReviewService.convertToDTOList(reviews);
        return new ResponseEntity<List<PerformanceReviewDTO>>(dtoList, HttpStatus.OK);
    }

    @RequestMapping(value = "/period/{period}", method = RequestMethod.GET)
    public ResponseEntity<List<PerformanceReviewDTO>> getReviewsByPeriod(@PathVariable String period) {
        List<PerformanceReview> reviews = performanceReviewService.getReviewsByPeriod(period);
        List<PerformanceReviewDTO> dtoList = performanceReviewService.convertToDTOList(reviews);
        return new ResponseEntity<List<PerformanceReviewDTO>>(dtoList, HttpStatus.OK);
    }

    @RequestMapping(value = "/period/{period}/distribution", method = RequestMethod.GET)
    public ResponseEntity<Map<Integer, Integer>> getRatingDistribution(@PathVariable String period) {
        Map<Integer, Integer> distribution = performanceReviewService.getRatingDistribution(period);
        return new ResponseEntity<Map<Integer, Integer>>(distribution, HttpStatus.OK);
    }

    @RequestMapping(value = "/period/{period}/average", method = RequestMethod.GET)
    public ResponseEntity<Map<String, Object>> getAverageRating(@PathVariable String period) {
        List<PerformanceReview> reviews = performanceReviewService.getReviewsByPeriod(period);
        Double averageRating = performanceReviewService.calculateAverageRating(reviews);
        Map<String, Object> response = new HashMap<String, Object>();
        response.put("period", period);
        response.put("averageRating", averageRating);
        response.put("totalReviews", Integer.valueOf(reviews.size()));
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }
}
