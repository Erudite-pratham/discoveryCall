package com.consultadd.discoveryCall.controllers;

import com.consultadd.discoveryCall.dto.IndustryDto;
import com.consultadd.discoveryCall.services.IndustryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/industries")
@RequiredArgsConstructor
public class IndustryController {

    private final IndustryService industryService;

    /**
     * Fetch all industries sorted in a meaningful order.
     */
    @GetMapping
    public ResponseEntity<List<IndustryDto>> fetchAllIndustries() {
        List<IndustryDto> industries = industryService.getAllIndustries();
        return ResponseEntity.ok(industries);
    }
}
