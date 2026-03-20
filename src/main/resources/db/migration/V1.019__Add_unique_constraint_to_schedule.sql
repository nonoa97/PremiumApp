ALTER TABLE schedule
    ADD CONSTRAINT uk_schedule_employee_code_date
        UNIQUE (employee_code, date);