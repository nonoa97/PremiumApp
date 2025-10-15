CREATE SEQUENCE price_range_seq
    START WITH 1
    INCREMENT BY 1;


CREATE TABLE price_range (
                             id BIGINT PRIMARY KEY DEFAULT nextval('price_range_seq'),

                             min_price INT NOT NULL,
                             max_price INT NOT NULL
);
