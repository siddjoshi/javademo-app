package com.example.legacy.controller;

import com.example.legacy.dto.TimeOffRequestDTO;
import com.example.legacy.model.TimeOffRequest;
import com.example.legacy.service.TimeOffService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/time-off")
public class TimeOffController {

    @Autowired
    private TimeOffService timeOffService;

    @RequestMapping(value = "", method = RequestMethod.GET)
    public ResponseEntity<List<TimeOffRequestDTO>> getAllRequests() {
        List<TimeOffRequest> requests = timeOffService.getAllRequests();
        List<TimeOffRequestDTO> dtoList = timeOffService.convertToDTOList(requests);
        return new ResponseEntity<List<TimeOffRequestDTO>>(dtoList, HttpStatus.OK);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public ResponseEntity<TimeOffRequestDTO> getRequestById(@PathVariable Long id) {
        TimeOffRequest request = timeOffService.getRequestById(id);
        TimeOffRequestDTO dto = timeOffService.convertToDTO(request);
        return new ResponseEntity<TimeOffRequestDTO>(dto, HttpStatus.OK);
    }

    @RequestMapping(value = "/employee/{employeeId}", method = RequestMethod.POST)
    public ResponseEntity<TimeOffRequestDTO> createRequest(
            @PathVariable Long employeeId,
            @Valid @RequestBody TimeOffRequest request) {
        TimeOffRequest saved = timeOffService.createRequest(employeeId, request);
        TimeOffRequestDTO dto = timeOffService.convertToDTO(saved);
        return new ResponseEntity<TimeOffRequestDTO>(dto, HttpStatus.CREATED);
    }

    @RequestMapping(value = "/{id}/approve", method = RequestMethod.PUT)
    public ResponseEntity<TimeOffRequestDTO> approveRequest(
            @PathVariable Long id,
            @RequestParam String reviewerName,
            @RequestParam(required = false) String notes) {
        TimeOffRequest approved = timeOffService.approveRequest(id, reviewerName, notes);
        TimeOffRequestDTO dto = timeOffService.convertToDTO(approved);
        return new ResponseEntity<TimeOffRequestDTO>(dto, HttpStatus.OK);
    }

    @RequestMapping(value = "/{id}/reject", method = RequestMethod.PUT)
    public ResponseEntity<TimeOffRequestDTO> rejectRequest(
            @PathVariable Long id,
            @RequestParam String reviewerName,
            @RequestParam String notes) {
        TimeOffRequest rejected = timeOffService.rejectRequest(id, reviewerName, notes);
        TimeOffRequestDTO dto = timeOffService.convertToDTO(rejected);
        return new ResponseEntity<TimeOffRequestDTO>(dto, HttpStatus.OK);
    }

    @RequestMapping(value = "/{id}/cancel", method = RequestMethod.PUT)
    public ResponseEntity<TimeOffRequestDTO> cancelRequest(@PathVariable Long id) {
        TimeOffRequest cancelled = timeOffService.cancelRequest(id);
        TimeOffRequestDTO dto = timeOffService.convertToDTO(cancelled);
        return new ResponseEntity<TimeOffRequestDTO>(dto, HttpStatus.OK);
    }

    @RequestMapping(value = "/employee/{employeeId}", method = RequestMethod.GET)
    public ResponseEntity<List<TimeOffRequestDTO>> getRequestsByEmployee(
            @PathVariable Long employeeId) {
        List<TimeOffRequest> requests = timeOffService.getRequestsByEmployee(employeeId);
        List<TimeOffRequestDTO> dtoList = timeOffService.convertToDTOList(requests);
        return new ResponseEntity<List<TimeOffRequestDTO>>(dtoList, HttpStatus.OK);
    }

    @RequestMapping(value = "/pending", method = RequestMethod.GET)
    public ResponseEntity<List<TimeOffRequestDTO>> getPendingRequests() {
        List<TimeOffRequest> requests = timeOffService.getPendingRequests();
        List<TimeOffRequestDTO> dtoList = timeOffService.convertToDTOList(requests);
        return new ResponseEntity<List<TimeOffRequestDTO>>(dtoList, HttpStatus.OK);
    }

    @RequestMapping(value = "/employee/{employeeId}/balance", method = RequestMethod.GET)
    public ResponseEntity<Map<String, Object>> getPTOBalance(
            @PathVariable Long employeeId,
            @RequestParam(defaultValue = "20") Integer annualAllowance) {
        Integer remaining = timeOffService.getRemainingPTODays(employeeId, annualAllowance);
        Map<String, Object> response = new HashMap<String, Object>();
        response.put("employeeId", employeeId);
        response.put("annualAllowance", annualAllowance);
        response.put("remainingDays", remaining);
        response.put("usedDays", Integer.valueOf(annualAllowance.intValue() - remaining.intValue()));
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }
}
