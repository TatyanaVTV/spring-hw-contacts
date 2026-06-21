package ru.vtv.spring.contacts;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import ru.vtv.spring.contacts.controller.ContactRequest;
import ru.vtv.spring.contacts.domain.Contact;
import ru.vtv.spring.contacts.exception.ContactException;
import ru.vtv.spring.contacts.mapper.ContactMapper;
import ru.vtv.spring.contacts.service.ContactService;

import java.util.List;
import java.util.UUID;

import static java.lang.String.format;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@ExtendWith(SpringExtension.class)
@SpringBootTest
@ActiveProfiles("test")
@Sql("classpath:contact.sql")
public class ContactServiceTests {

    @Autowired
    private ContactService contactService;
    @Autowired
    private ContactMapper contactMapper;

    private static final UUID IVAN_ID = UUID.fromString("11111111-1111-1111-1111-111111111111");
    private static final UUID MARIA_ID = UUID.fromString("22222222-2222-2222-2222-222222222222");

    private static final Contact IVAN = new Contact(
            IVAN_ID, "Ivan", "Ivanov", "1234567", "iivanov@gmail.com",
            false, null, null, null
    );
    private static final Contact MARIA = new Contact(
            MARIA_ID, "Maria", "Ivanova", "7654321", "mivanova@gmail.com",
            false, null, null, null
    );

    private static final List<Contact> PERSISTED_CONTACTS = List.of(IVAN, MARIA);

    @Test
    void addContact() {
        var contact = new ContactRequest("Jackie", "Chan", "1234567890", "jchan@gmail.com");
        var response = contactService.addContact(contact);
        var contactId = response.getId();

        var contactInDb = contactService.getById(contactId);
        contactInDb.setCreatedDate(null);
        contactInDb.setUpdatedDate(null);
        contactInDb.setDeleted(false);
        contactInDb.setDeletedDate(null);

        var expected = contactMapper.toEntity(contact);
        expected.setId(contactId);
        assertThat(contactInDb).isEqualTo(expected);
    }

    @Test
    void getContact() {
        var contact = contactService.getById(IVAN.getId());
        contact.setCreatedDate(null);
        contact.setUpdatedDate(null);
        contact.setDeletedDate(null);

        assertThat(contact).isEqualTo(IVAN);
    }

    @Test
    void getAllContacts() {
        var contacts = contactService.findAll();
        contacts.forEach(contact -> {
            contact.setCreatedDate(null);
            contact.setUpdatedDate(null);
        });

        assertThat(contacts).containsAll(PERSISTED_CONTACTS);
    }

    @Test
    void updatePhoneNumber() {
        var request = new ContactRequest("Jekyll", "Hide", "", "jhide@gmail.com");
        var created = contactService.addContact(request);
        var id = created.getId();

        var newPhone = "495-777-77-77";
        var updatedContact = contactService.updatePhone(id, newPhone);

        assertThat(updatedContact.getPhone()).isEqualTo(newPhone);
    }

    @Test
    void updateEmail() {
        var request = new ContactRequest("Captain", "America", "", "");
        var created = contactService.addContact(request);
        var id = created.getId();

        var newEmail = "cap@gmail.com";
        var updatedContact = contactService.updateEmail(id, newEmail);

        assertThat(updatedContact.getEmail()).isEqualTo(newEmail);
    }

    @Test
    void deleteContact() {
        var request = new ContactRequest("To be", "Deleted", "", "");
        var created = contactService.addContact(request);
        var id = created.getId();

        contactService.delete(id);

        assertThatThrownBy(() -> contactService.getById(id))
                .isInstanceOf(ContactException.class)
                .hasMessage(format("Контакт с id %s не найден", id));

    }
}
