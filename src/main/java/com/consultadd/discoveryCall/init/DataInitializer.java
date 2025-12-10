package com.consultadd.discoveryCall.init;

import com.consultadd.discoveryCall.entities.UserEntity;
import com.consultadd.discoveryCall.entities.enums.RoleType;
import com.consultadd.discoveryCall.repositories.UserRepository;
import com.mongodb.DuplicateKeyException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.index.Index;
import org.springframework.data.mongodb.core.index.IndexInfo;
import org.springframework.data.mongodb.core.index.IndexOperations;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final MongoTemplate mongoTemplate;

    @Value("${app.init.admin.email}")
    private String adminEmail;
    @Value("${app.init.admin.password}")
    private String adminPassword;
    @Value("${app.init.admin.name}")
    private String adminName;

    @Override
    public void run(String... args) {
        IndexOperations ops = mongoTemplate.indexOps(UserEntity.class);
        // list existing indexes
        List<IndexInfo> indexInfo = ops.getIndexInfo();
        boolean emailIndexExists = indexInfo.stream()
                .anyMatch(info -> info.getIndexFields().stream()
                        .anyMatch(f -> f.getKey().equals("email")));
        boolean empIndexExists = indexInfo.stream()
                .anyMatch(info -> info.getIndexFields().stream()
                        .anyMatch(f -> f.getKey().equals("employeeId")));

        // If indexes don't exist, create them safely
        if (!emailIndexExists) {
            try {
                ops.createIndex(new Index().on("email", Sort.Direction.ASC).unique().named("email_unique"));
            } catch (DataIntegrityViolationException ex) {
                log.warn("Could not create email unique index: {}", ex.getMessage());
            }
        }
        if (!empIndexExists) {
            try {
                ops.createIndex(new Index().on("employeeId", Sort.Direction.ASC).unique().named("employeeId_unique"));
            } catch (DataIntegrityViolationException ex) {
                log.warn("Could not create employeeId unique index: {}", ex.getMessage());
            }
        }

        // create admin only if no ADMIN exists
        boolean anyAdmin = userRepository.findAll().stream()
                .anyMatch(u -> u.getRole() == RoleType.ROLE_ADMIN);
        if (!anyAdmin) {
            UserEntity admin = new UserEntity();
            admin.setEmail(adminEmail);
            admin.setPassword(passwordEncoder.encode(adminPassword));
            admin.setRole(RoleType.ROLE_ADMIN);
            admin.setName(adminName);
            admin.setEmployeeId(0);
            admin.setOnboardedBy("SYSTEM");
            try {
                userRepository.save(admin);
                log.info("Admin created: {}", adminEmail);
            } catch (DuplicateKeyException ex) {
                log.warn("Admin not created due to duplicate key: {}", ex.getMessage());
            }
        }
    }
}
