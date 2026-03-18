CREATE SEQUENCE warranty_sale_seq
    START WITH 1
    INCREMENT BY 1;

CREATE TABLE warranty_sale (
                             id BIGINT PRIMARY KEY DEFAULT nextval('warranty_sale_seq'),
                             employee_code INT,
                             warranty_id BIGINT,
                             store_id INT,
                             date DATE,
                             commission_amount INT NOT NULL,

                             CONSTRAINT fk_warranty_sale_employee
                                 FOREIGN KEY (employee_code)
                                     REFERENCES employee (employee_code)
                                     ON DELETE SET NULL,

                             CONSTRAINT fk_warranty_sale_warranty
                                 FOREIGN KEY (warranty_id)
                                     REFERENCES warranty (id)
                                     ON DELETE SET NULL,

                             CONSTRAINT fk_warranty_sale_store
                                 FOREIGN KEY (store_id)
                                     REFERENCES store (id)
                                     ON DELETE SET NULL
);

CREATE INDEX idx_warranty_sale_employee_code
    ON warranty_sale (employee_code);

CREATE INDEX idx_warranty_sale_warranty_id
    ON warranty_sale (warranty_id);

CREATE INDEX idx_warranty_sale_store_id
    ON warranty_sale (store_id);
