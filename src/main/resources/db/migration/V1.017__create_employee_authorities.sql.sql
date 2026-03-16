CREATE TABLE employee_authorities (
                                      employee_code INTEGER NOT NULL,
                                      authority VARCHAR(50) NOT NULL,

                                      CONSTRAINT pk_employee_authorities
                                          PRIMARY KEY (employee_code, authority),

                                      CONSTRAINT fk_employee_authorities_employee
                                          FOREIGN KEY (employee_code)
                                              REFERENCES employee(employee_code)
                                              ON DELETE CASCADE
);