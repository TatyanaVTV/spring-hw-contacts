package ru.vtv.spring.contacts.exception;

import java.util.UUID;

import static java.lang.String.format;

public class ContactException extends RuntimeException {
    private ContactException(String message) {
        super(message);
    }

    public static ContactException contactNotFound(UUID id) {
        return new ContactException(format("Контакт с id %s не найден", id));
    }

    public static ContactException notValidFormatForEmail(String email) {
        return new ContactException("Некорректный формат email: " + email);
    }

    public static ContactException emailAlreadyInUse(String email) {
        return new ContactException("Email " + email + " уже используется другим контактом");
    }

    public static ContactException notValidFormatForPhone(String phone) {
        return new ContactException("Некорректный формат телефона: " + phone);
    }

    public static ContactException phoneAlreadyInUse(String phone) {
        return new ContactException("Телефон " + phone + " уже используется другим контактом");
    }
}
