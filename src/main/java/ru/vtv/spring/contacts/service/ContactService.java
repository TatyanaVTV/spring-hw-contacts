package ru.vtv.spring.contacts.service;

import ru.vtv.spring.contacts.controller.ContactRequest;
import ru.vtv.spring.contacts.domain.Contact;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ContactService {
    List<Contact> findAll();
    Optional<Contact> findById(UUID id);
    Contact getById(UUID id);
    Contact addContact(ContactRequest request);
    Contact update(UUID id, ContactRequest request);
    Contact updatePhone(UUID id, String phone);
    Contact updateEmail(UUID id, String email);
    void delete(UUID id);
}
