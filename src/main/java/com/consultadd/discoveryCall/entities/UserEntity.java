package com.consultadd.discoveryCall.entities;


import com.consultadd.discoveryCall.entities.enums.RoleType;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "users")
//@CompoundIndexes({
//        @CompoundIndex(name = "unique_employeeId", def = "{'employeeId': 1}", unique = true),
//        @CompoundIndex(name = "unique_email", def = "{'email': 1}", unique = true)
//})
public class UserEntity {

    @Id
    private String id;

    private String name;

    @Indexed(unique = true)
    private Integer employeeId;

    @Indexed(unique = true)
    private String email;

    private String password;

    private String department;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private RoleType role;

    private String onboardedBy; // email of the admin who onboarded this user

    @CreatedDate
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;
}


