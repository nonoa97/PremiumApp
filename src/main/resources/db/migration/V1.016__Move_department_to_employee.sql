DROP TABLE department;

CREATE TABLE department (
                            employee_code INT NOT NULL,
                            department_name VARCHAR(50) NOT NULL,

                            CONSTRAINT pk_department
                                PRIMARY KEY (employee_code, department_name),

                            CONSTRAINT fk_department_employee
                                FOREIGN KEY (employee_code)
                                    REFERENCES employee (employee_code)
                                    ON DELETE CASCADE
);