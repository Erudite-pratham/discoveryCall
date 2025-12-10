package com.consultadd.discoveryCall.controllers;

import com.consultadd.discoveryCall.dto.CallTranscriptDto;
import com.consultadd.discoveryCall.services.CallTranscriptService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/api/calls")
@RequiredArgsConstructor
public class CallTranscriptController {

    private final CallTranscriptService callTranscriptService;

    /**
     * GET  /api/calls
     * Return all analyzed calls.
     */
    @GetMapping
    public ResponseEntity<List<CallTranscriptDto>> getAllAnalysedCalls() {
        List<CallTranscriptDto> results = callTranscriptService.getAllAnalysedCalls();
        return ResponseEntity.ok(results);
    }

    /**
     * GET  /api/calls/industry/{industry}
     * Return calls filtered by industry type (case-insensitive).
     */
    @GetMapping("/industry/{industryType}")
    public ResponseEntity<List<CallTranscriptDto>> getCallsByIndustry(@PathVariable String industryType) {
        List<CallTranscriptDto> results = callTranscriptService.getCallsByIndustry(industryType);
        return ResponseEntity.ok(results);
    }

    @GetMapping("/{callId}")
    public ResponseEntity<CallTranscriptDto> getCallDetailsByCallId(@PathVariable String callId) {
        CallTranscriptDto callTranscriptDto = callTranscriptService.getCallDetailsByCallId(callId);
        if (callTranscriptDto == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(callTranscriptDto);
    }
}
