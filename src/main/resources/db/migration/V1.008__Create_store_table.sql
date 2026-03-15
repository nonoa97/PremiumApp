CREATE SEQUENCE store_seq
    START WITH 1
    INCREMENT BY 1;

CREATE TABLE store (
                       id INT PRIMARY KEY DEFAULT nextval('store_seq'),
                       address VARCHAR(255)
);