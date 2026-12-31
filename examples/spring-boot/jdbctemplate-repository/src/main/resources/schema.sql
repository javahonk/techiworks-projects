CREATE TABLE person (
  id         BIGINT AUTO_INCREMENT PRIMARY KEY,
  first_name VARCHAR(50) NOT NULL,
  last_name  VARCHAR(50) NOT NULL,
  city       VARCHAR(50),
  INDEX person_city (city)
);
