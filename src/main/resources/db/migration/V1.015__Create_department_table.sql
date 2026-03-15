CREATE TABLE department (
                            position_id BIGINT NOT NULL,
                            department_name VARCHAR(50) NOT NULL,

                            CONSTRAINT pk_department
                                PRIMARY KEY (position_id, department_name),

                            CONSTRAINT fk_department_position
                                FOREIGN KEY (position_id)
                                    REFERENCES position (id)
                                    ON DELETE CASCADE
);