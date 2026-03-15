CREATE SEQUENCE schedule_seq
    START WITH 1
    INCREMENT BY 1;

CREATE TABLE schedule (
                          id BIGINT PRIMARY KEY DEFAULT nextval('schedule_seq'),
                          employee_code INT,
                          date DATE,
                          start_time TIME,
                          end_time TIME,
                          schedule_type VARCHAR(50),
                          note VARCHAR(255),

                          CONSTRAINT fk_schedule_employee
                              FOREIGN KEY (employee_code)
                                  REFERENCES employee (employee_code)
                                  ON DELETE SET NULL
);

CREATE INDEX idx_schedule_employee_code
    ON schedule (employee_code);