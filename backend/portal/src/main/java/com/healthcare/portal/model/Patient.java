package com.healthcare.portal.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "patients")
public class Patient {

    @Id
    private String id;

    private String name;
    private int age;
    private String gender;
    private String email;
    private String phone;

    // You can add more fields as needed
}
