package com.consultadd.discoveryCall.repositories;

import com.consultadd.discoveryCall.entities.IndustryEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IndustryRepository extends MongoRepository<IndustryEntity, String> {
}
