package ru.vtv.spring.contacts.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.vtv.spring.contacts.domain.Contact;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ContactRepository extends JpaRepository<Contact, UUID> {
    List<Contact> findAllByDeletedFalse();
    Optional<Contact> findByIdAndDeletedFalse(UUID id);
    boolean existsByEmailAndDeletedFalse(String email);
    boolean existsByPhoneAndDeletedFalse(String phone);
    boolean existsByEmailAndIdNotAndDeletedFalse(String email, UUID id);
    boolean existsByPhoneAndIdNotAndDeletedFalse(String phone, UUID id);
}
