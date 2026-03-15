CREATE TABLE employee (
                          employee_code INT PRIMARY KEY,
                          email VARCHAR(255),
                          password VARCHAR(255),
                          first_name VARCHAR(255),
                          last_name VARCHAR(255),
                          store_id INT,
                          position_id BIGINT,

                          CONSTRAINT fk_employee_store
                              FOREIGN KEY (store_id)
                                  REFERENCES store (id)
                                  ON DELETE SET NULL,

                          CONSTRAINT fk_employee_position
                              FOREIGN KEY (position_id)
                                  REFERENCES position (id)
                                  ON DELETE SET NULL
);

CREATE INDEX idx_employee_store_id
    ON employee (store_id);

CREATE INDEX idx_employee_position_id
    ON employee (position_id);