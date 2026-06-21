package ru.vtv.spring.contacts.mapper;

import org.mapstruct.Mapper;
import ru.vtv.spring.contacts.controller.ContactRequest;
import ru.vtv.spring.contacts.controller.ContactResponse;
import ru.vtv.spring.contacts.domain.Contact;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ContactMapper {
    Contact toEntity(ContactRequest request);
    ContactResponse toResponse(Contact contact);
    List<ContactResponse> toResponseList(List<Contact> contacts);
}
