package com.consultadd.discoveryCall.services;

import com.consultadd.discoveryCall.dto.CallTranscriptDto;

import java.util.List;

public interface CallTranscriptService {

    List<CallTranscriptDto> getAllAnalysedCalls();

    List<CallTranscriptDto> getCallsByIndustry(String industryType);

    CallTranscriptDto getCallDetailsByCallId(String callId);
}
