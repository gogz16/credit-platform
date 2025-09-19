CREATE TABLE IF NOT EXISTS credit_applications (
                                                   id BIGSERIAL PRIMARY KEY,
                                                   amount NUMERIC(15,2) NOT NULL,
                                                   term_months INT NOT NULL,
                                                   income NUMERIC(15,2) NOT NULL,
                                                   current_debt NUMERIC(15,2) NOT NULL,
                                                   credit_score INT NOT NULL,
                                                   status VARCHAR(32) NOT NULL,
                                                   created_at TIMESTAMP NOT NULL DEFAULT NOW()
);
