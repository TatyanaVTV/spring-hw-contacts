package ru.vtv.spring.contacts.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.vtv.spring.contacts.controller.ContactRequest;
import ru.vtv.spring.contacts.domain.Contact;
import ru.vtv.spring.contacts.exception.ContactException;
import ru.vtv.spring.contacts.mapper.ContactMapper;
import ru.vtv.spring.contacts.repository.ContactRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.regex.Pattern;

import static java.time.LocalDateTime.now;
import static java.util.Objects.isNull;
import static org.apache.logging.log4j.util.Strings.isBlank;
import static ru.vtv.spring.contacts.exception.ContactException.*;

@Service
@RequiredArgsConstructor
public class ContactServiceImpl implements ContactService {
    private final ContactRepository repository;
    private final ContactMapper contactMapper;

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"
    );
    private static final Pattern PHONE_PATTERN = Pattern.compile(
            "^\\+?\\d{1,3}?[-.\\s]?\\(?\\d{1,4}?\\)?[-.\\s]?\\d{1,4}[-.\\s]?\\d{1,9}$"
    );

    @Override
    @Transactional
    public List<Contact> findAll() {
        return repository.findAllByDeletedFalse();
    }

    @Override
    @Transactional
    public Optional<Contact> findById(UUID id) {
        return repository.findByIdAndDeletedFalse(id);
    }

    @Override
    @Transactional
    public Contact getById(UUID id) {
        return findById(id).orElseThrow(() -> contactNotFound(id));
    }

    @Override
    @Transactional
    public Contact addContact(ContactRequest request) {
        checkEmail(request.getEmail(), null);
        checkPhone(request.getPhone(), null);

        var contact = contactMapper.toEntity(request);
        return repository.save(contact);
    }

    @Override
    @Transactional
    public Contact update(UUID id, ContactRequest request) {
        var existing = getById(id);

        existing.setFirstName(request.getFirstName());
        existing.setLastName(request.getLastName());

        var newEmail = request.getEmail();
        var emailChanged = !existing.getEmail().equals(newEmail);
        if (emailChanged) {
            checkEmail(newEmail, id);
            existing.setEmail(newEmail);
        }

        var newPhone = request.getPhone();
        var phoneChanged = !existing.getPhone().equals(newPhone);
        if (phoneChanged) {
            checkPhone(newPhone, id);
            existing.setPhone(newPhone);
        }

        return repository.save(existing);
    }

    @Override
    @Transactional
    public Contact updatePhone(UUID id, String phone) {
        var contact = getById(id);
        checkPhone(phone, id);
        contact.setPhone(phone);
        return repository.save(contact);
    }

    @Override
    @Transactional
    public Contact updateEmail(UUID id, String email) {
        var contact = getById(id);
        checkEmail(email, id);
        contact.setEmail(email);
        return repository.save(contact);
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        var contact = getById(id);
        contact.setDeleted(true);
        contact.setDeletedDate(now());
        repository.save(contact);
    }

    private void checkEmail(String email, UUID id) {
        if (isBlank(email)) return;
        validateFormat(email, EMAIL_PATTERN, ContactException::notValidFormatForEmail);
        ensureUnique(email, id,
                repository::existsByEmailAndDeletedFalse,
                repository::existsByEmailAndIdNotAndDeletedFalse,
                emailAlreadyInUse(email));
    }

    private void checkPhone(String phone, UUID id) {
        if (isBlank(phone)) return;
        validateFormat(phone, PHONE_PATTERN, ContactException::notValidFormatForPhone);
        ensureUnique(phone, id,
                repository::existsByPhoneAndDeletedFalse,
                repository::existsByPhoneAndIdNotAndDeletedFalse,
                phoneAlreadyInUse(phone));
    }

    private void ensureUnique(String value, UUID excludeId,
                              Predicate<String> existsWithoutExclude,
                              BiPredicate<String, UUID> existsWithExclude,
                              ContactException exception) {
        boolean exists = isNull(excludeId)
                ? existsWithoutExclude.test(value)
                : existsWithExclude.test(value, excludeId);
        if (exists) {
            throw exception;
        }
    }

    private void validateFormat(String value, Pattern pattern, Function<String, ContactException> exceptionSupplier) {
        if (!pattern.matcher(value).matches()) {
            throw exceptionSupplier.apply(value);
        }
    }
}
