package com.consultadd.discoveryCall.repositories;

import com.consultadd.discoveryCall.entities.UserEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends MongoRepository<UserEntity, String> {

    Boolean existsByEmail(String email);

    Optional<UserEntity> findByEmail(String email);
}
