package ru.vtv.spring.contacts.controller;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContactResponse {
    private UUID id;
    private String firstName;
    private String lastName;
    private String phone;
    private String email;
    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;
}
