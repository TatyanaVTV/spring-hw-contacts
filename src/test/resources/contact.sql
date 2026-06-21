DELETE FROM contact;

INSERT INTO contact (id, first_name, last_name, email, phone, deleted, created_date, updated_date)
VALUES
    ('11111111-1111-1111-1111-111111111111', 'Ivan', 'Ivanov', 'iivanov@gmail.com', '1234567', false, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('22222222-2222-2222-2222-222222222222', 'Maria', 'Ivanova', 'mivanova@gmail.com', '7654321', false, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);