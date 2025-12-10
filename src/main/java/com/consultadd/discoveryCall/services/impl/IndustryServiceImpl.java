package com.consultadd.discoveryCall.services.impl;

import com.consultadd.discoveryCall.dto.IndustryDto;
import com.consultadd.discoveryCall.repositories.IndustryRepository;
import com.consultadd.discoveryCall.services.IndustryService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class IndustryServiceImpl implements IndustryService {

    private final IndustryRepository industryRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<IndustryDto> getAllIndustries() {
        return industryRepository
                .findAll()
                .stream()
                .map(data -> modelMapper.map(data, IndustryDto.class)).collect(Collectors.toList());
    }
}
