package ru.vtv.spring.contacts.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.vtv.spring.contacts.mapper.ContactMapper;
import ru.vtv.spring.contacts.service.ContactService;

import java.util.List;
import java.util.UUID;

import static org.springframework.http.HttpStatus.CREATED;
import static org.springframework.http.HttpStatus.NO_CONTENT;

@RestController
@RequiredArgsConstructor
public class ContactController {
    private final ContactService contactService;
    private final ContactMapper contactMapper;

    @GetMapping("/contacts")
    public List<ContactResponse> getAllContacts() {
        var contacts = contactService.findAll();
        return contactMapper.toResponseList(contacts);
    }

    @GetMapping("/contact/{contactId}")
    public ContactResponse getContactById(@PathVariable UUID contactId) {
        var contact = contactService.getById(contactId);
        return contactMapper.toResponse(contact);
    }

    @PostMapping("/contacts")
    @ResponseStatus(CREATED)
    public ContactResponse addContact(@RequestBody ContactRequest request) {
        var contact = contactService.addContact(request);
        return contactMapper.toResponse(contact);
    }

    @PutMapping("/contacts/{contactId}")
    public ContactResponse updateContact(@PathVariable UUID contactId, @RequestBody ContactRequest request) {
        var contact = contactService.update(contactId, request);
        return contactMapper.toResponse(contact);
    }

    @PatchMapping("/contacts/{contactId}/phone")
    public ContactResponse updatePhone(@PathVariable UUID contactId, @RequestBody PhoneUpdateRequest request) {
        var contact = contactService.updatePhone(contactId, request.getPhone());
        return contactMapper.toResponse(contact);
    }

    @PatchMapping("/contacts/{contactId}/email")
    public ContactResponse updateEmail(@PathVariable UUID contactId, @RequestBody EmailUpdateRequest request) {
        var contact = contactService.updateEmail(contactId, request.getEmail());
        return contactMapper.toResponse(contact);
    }

    @DeleteMapping("/contacts/{contactId}")
    @ResponseStatus(NO_CONTENT)
    public void deleteContact(@PathVariable UUID contactId) {
        contactService.delete(contactId);
    }
}
