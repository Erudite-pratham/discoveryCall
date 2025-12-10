package com.consultadd.discoveryCall.services.impl;

import com.consultadd.discoveryCall.dto.CallTranscriptDto;
import com.consultadd.discoveryCall.entities.CallTranscriptEntity;
import com.consultadd.discoveryCall.exceptions.ResourceNotFoundException;
import com.consultadd.discoveryCall.repositories.CallTranscriptRepository;
import com.consultadd.discoveryCall.services.CallTranscriptService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CallTranscriptServiceImpl implements CallTranscriptService {

    private final CallTranscriptRepository callTranscriptRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<CallTranscriptDto> getAllAnalysedCalls() {
        List<CallTranscriptEntity> callTranscriptEntityList = callTranscriptRepository.findAll();
        return callTranscriptEntityList.stream()
                .map(entity -> modelMapper.map(entity, CallTranscriptDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<CallTranscriptDto> getCallsByIndustry(String industryType) {
        List<CallTranscriptEntity> entities = callTranscriptRepository.findByCompanyClassificationIndustryIgnoreCase(industryType);

        return entities.stream()
                .map(entity -> modelMapper.map(entity, CallTranscriptDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public CallTranscriptDto getCallDetailsByCallId(String callId) {
        CallTranscriptEntity callTranscriptEntity = callTranscriptRepository.findById(callId).orElseThrow(() -> new ResourceNotFoundException("Call details not found"));
        return modelMapper.map(callTranscriptEntity, CallTranscriptDto.class);
    }
}
