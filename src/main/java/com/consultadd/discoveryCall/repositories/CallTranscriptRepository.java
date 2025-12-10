package com.consultadd.discoveryCall.repositories;

import com.consultadd.discoveryCall.entities.CallTranscriptEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CallTranscriptRepository extends MongoRepository<CallTranscriptEntity, String> {
    // recommended: case-insensitive lookup (preferred)
    List<CallTranscriptEntity> findByCompanyClassificationIndustryIgnoreCase(String industry);

}
