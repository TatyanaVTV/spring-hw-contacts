package ru.vtv.spring.contacts.controller;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContactRequest {
    private String firstName;
    private String lastName;
    private String phone;
    private String email;
}
