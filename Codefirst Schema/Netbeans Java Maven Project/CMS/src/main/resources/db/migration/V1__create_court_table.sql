CREATE TABLE court (
    court_id INTEGER PRIMARY KEY,
    court_name VARCHAR(100) NOT NULL,
    address VARCHAR(200) NOT NULL,
    city VARCHAR(100) NOT NULL,
    court_type VARCHAR(50) NOT NULL
);

INSERT INTO court (court_id, court_name, address, city, court_type)
VALUES
    (1, 'Cairo Civil Court', '26 July Street', 'Cairo', 'Civil'),
    (2, 'Giza Criminal Court', 'Tahrir Street', 'Giza', 'Criminal');
