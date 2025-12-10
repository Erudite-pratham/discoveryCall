package com.consultadd.discoveryCall.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "industry_types")
public class IndustryEntity {

    @Id
    private String id;

    private String industryCode;

    private String name;
}
