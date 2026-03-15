CREATE SEQUENCE commission_tier_seq
    START WITH 1
    INCREMENT BY 1;

CREATE TABLE commission_tier (
                                 id BIGINT PRIMARY KEY DEFAULT nextval('commission_tier_seq'),
                                 commission_scheme_id BIGINT,
                                 lower_bound INT,
                                 upper_bound INT,
                                 percentage INT,

                                 CONSTRAINT fk_commission_tier_commission_scheme
                                     FOREIGN KEY (commission_scheme_id)
                                         REFERENCES commission_scheme (id)
                                         ON DELETE SET NULL
);

CREATE INDEX idx_commission_tier_commission_scheme_id
    ON commission_tier (commission_scheme_id);