-- Court
CREATE TABLE court (
    court_id INTEGER PRIMARY KEY,
    court_name VARCHAR(100) NOT NULL,
    address VARCHAR(200) NOT NULL,
    city VARCHAR(100) NOT NULL,
    court_type VARCHAR(50) NOT NULL
);

-- Court room
CREATE TABLE court_room (
    court_id INTEGER NOT NULL,
    room_number INTEGER NOT NULL,
    capacity INTEGER NOT NULL,
    CONSTRAINT pk_court_room PRIMARY KEY (court_id, room_number),
    CONSTRAINT fk_court_room_court FOREIGN KEY (court_id)
        REFERENCES Court (court_id) ON DELETE CASCADE,
    CONSTRAINT chk_capacity CHECK (capacity > 0)
);

-- Department
CREATE TABLE department (
    court_id INTEGER NOT NULL,
    department_number INTEGER NOT NULL,
    department_name VARCHAR(100) NOT NULL,
    CONSTRAINT pk_department PRIMARY KEY (court_id, department_number),
    CONSTRAINT uq_department_name UNIQUE (court_id, department_name),
    CONSTRAINT fk_department_court FOREIGN KEY (court_id)
        REFERENCES Court (court_id) ON DELETE CASCADE
);

-- Employee
CREATE TABLE employee (
    ssn VARCHAR(20) PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    second_name VARCHAR(100) NOT NULL,
    bdate DATE NOT NULL,
    sex VARCHAR(10),
    address VARCHAR(200),
    position VARCHAR(100) NOT NULL,
    salary NUMERIC(12, 2) NOT NULL,
    hire_date DATE NOT NULL,
    court_id INTEGER NOT NULL,
    department_number INTEGER NOT NULL,
    CONSTRAINT fk_employee_court FOREIGN KEY (court_id)
        REFERENCES Court (court_id) ON DELETE CASCADE,
    CONSTRAINT fk_employee_department FOREIGN KEY (court_id, department_number)
        REFERENCES Department (court_id, department_number) ON DELETE CASCADE,
    CONSTRAINT chk_employee_salary CHECK (salary >= 0),
    CONSTRAINT chk_employee_sex CHECK (sex IN ('Male', 'Female') OR sex IS NULL)
);

-- Case
CREATE TABLE court_case (
    case_number INTEGER PRIMARY KEY,
    case_type VARCHAR(100) NOT NULL,
    filing_date DATE NOT NULL,
    case_status VARCHAR(50) NOT NULL,
    court_id INTEGER NOT NULL,
    CONSTRAINT fk_case_court FOREIGN KEY (court_id)
        REFERENCES Court (court_id) ON DELETE CASCADE,
    CONSTRAINT chk_case_status CHECK (
        case_status IN ('Pending', 'Ongoing', 'Closed', 'Appealed')
    )
);

-- Hearing
CREATE TABLE hearing (
    hearing_id INTEGER PRIMARY KEY,
    hearing_date DATE NOT NULL,
    hearing_time TIME NOT NULL,
    status VARCHAR(50) NOT NULL,
    case_number INTEGER NOT NULL,
    court_id INTEGER NOT NULL,
    room_number INTEGER NOT NULL,
    CONSTRAINT fk_hearing_case FOREIGN KEY (case_number)
        REFERENCES Court_Case (case_number) ON DELETE CASCADE,
    CONSTRAINT fk_hearing_room FOREIGN KEY (court_id, room_number)
        REFERENCES Court_Room (court_id, room_number) ON DELETE CASCADE,
    CONSTRAINT uq_hearing_room_schedule
        UNIQUE (court_id, room_number, hearing_date, hearing_time)
);

-- Verdict: one verdict per case
CREATE TABLE verdict (
    verdict_id INTEGER PRIMARY KEY,
    verdict_date DATE NOT NULL,
    decision TEXT NOT NULL,
    case_number INTEGER NOT NULL,
    CONSTRAINT uq_verdict_case UNIQUE (case_number),
    CONSTRAINT fk_verdict_case FOREIGN KEY (case_number)
        REFERENCES Court_Case (case_number) ON DELETE CASCADE
);

-- Witness
CREATE TABLE witness (
    ssn VARCHAR(20) PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    address VARCHAR(200),
    contact_info VARCHAR(200),
    criminal_record TEXT,
    financial_status TEXT,
    psychological_status TEXT,
    position VARCHAR(100)
);

-- Legal professional
CREATE TABLE legal_professional (
    legalprofessional_id INTEGER PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    second_name VARCHAR(100) NOT NULL,
    position VARCHAR(100),
    office_number VARCHAR(30)
);

-- Lawyer
CREATE TABLE lawyer (
    license_number VARCHAR(50) PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    contact_info VARCHAR(200),
    address VARCHAR(200),
    specialization VARCHAR(100)
);

-- Litigant
CREATE TABLE litigant (
    litigant_id INTEGER PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    role VARCHAR(50),
    contact_info VARCHAR(200),
    address VARCHAR(200),
    age INTEGER,
    ssn VARCHAR(20) UNIQUE,
    criminal_record TEXT,
    financial_status TEXT,
    psychological_status TEXT,
    position VARCHAR(100),
    CONSTRAINT chk_litigant_age CHECK (age IS NULL OR age >= 0)
);


-- all relations
CREATE TABLE case_lawyer (
    case_number INTEGER NOT NULL,
    license_number VARCHAR(50) NOT NULL,
    CONSTRAINT pk_case_lawyer PRIMARY KEY (case_number, license_number),
    CONSTRAINT fk_case_lawyer_case FOREIGN KEY (case_number)
        REFERENCES Court_Case (case_number) ON DELETE CASCADE,
    CONSTRAINT fk_case_lawyer_lawyer FOREIGN KEY (license_number)
        REFERENCES Lawyer (license_number) ON DELETE CASCADE
);

CREATE TABLE case_witness (
    case_number INTEGER NOT NULL,
    witness_ssn VARCHAR(20) NOT NULL,
    relationship_to_case VARCHAR(100),
    CONSTRAINT pk_case_witness PRIMARY KEY (case_number, witness_ssn),
    CONSTRAINT fk_case_witness_case FOREIGN KEY (case_number)
        REFERENCES Court_Case (case_number) ON DELETE CASCADE,
    CONSTRAINT fk_case_witness_witness FOREIGN KEY (witness_ssn)
        REFERENCES Witness (ssn) ON DELETE CASCADE
);

CREATE TABLE legal_professional_case (
    legalprofessional_id INTEGER NOT NULL,
    case_number INTEGER NOT NULL,
    CONSTRAINT pk_legal_professional_case
        PRIMARY KEY (legalprofessional_id, case_number),
    CONSTRAINT fk_lpc_legal FOREIGN KEY (legalprofessional_id)
        REFERENCES Legal_Professional (legalprofessional_id) ON DELETE CASCADE,
    CONSTRAINT fk_lpc_case FOREIGN KEY (case_number)
        REFERENCES Court_Case (case_number) ON DELETE CASCADE
);

CREATE TABLE lawyer_litigant (
    license_number VARCHAR(50) NOT NULL,
    litigant_id INTEGER NOT NULL,
    CONSTRAINT pk_lawyer_litigant PRIMARY KEY (license_number, litigant_id),
    CONSTRAINT fk_ll_lawyer FOREIGN KEY (license_number)
        REFERENCES Lawyer (license_number) ON DELETE CASCADE,
    CONSTRAINT fk_ll_litigant FOREIGN KEY (litigant_id)
        REFERENCES Litigant (litigant_id) ON DELETE CASCADE
);

CREATE TABLE litigant_sues_litigant (
    plaintiff_id INTEGER NOT NULL,
    defendant_id INTEGER NOT NULL,
    case_number INTEGER NOT NULL,
    CONSTRAINT pk_litigant_sues
        PRIMARY KEY (plaintiff_id, defendant_id, case_number),
    CONSTRAINT fk_sues_plaintiff FOREIGN KEY (plaintiff_id)
        REFERENCES Litigant (litigant_id) ON DELETE CASCADE,
    CONSTRAINT fk_sues_defendant FOREIGN KEY (defendant_id)
        REFERENCES Litigant (litigant_id) ON DELETE CASCADE,
    CONSTRAINT fk_sues_case FOREIGN KEY (case_number)
        REFERENCES Court_Case (case_number) ON DELETE CASCADE,
    CONSTRAINT chk_no_self_suit CHECK (plaintiff_id <> defendant_id)
);



-- Insertion
-- Court
INSERT INTO court (court_id, court_name, address, city, court_type)
VALUES
    (1, 'Cairo Civil Court', '26 July Street', 'Cairo', 'Civil'),
    (2, 'Giza Criminal Court', 'Tahrir Street', 'Giza', 'Criminal');

-- Court room
INSERT INTO court_room (court_id, room_number, capacity)
VALUES
	(1, 101, 60),
	(2, 201, 100);

-- Department
INSERT INTO department (court_id, department_number, department_name)
VALUES
	(1, 10, 'Court Administration'),
	(1, 11, 'Case Filing and Records'),  
	(1, 12, 'Clerical and Courtroom Support'),
	(1, 13, 'Security'),
	(2, 10, 'Court Administration' ),
	(2, 11, 'Case Filing and Records'),
	(2, 12, 'Clerical and Courtroom Support'), 
	(2, 13, 'Security');

-- Employee
INSERT INTO employee (ssn, first_name, second_name, bdate, sex, address, position, salary, hire_date, court_id, department_number)
VALUES
	('2-700402-11-0377-8', 'Sherif', 'Omar', '1970-04-02', 'Male', '21 Ahmed Hosny St., Rabaa El-Addaweya', 'Court Administrator', 30000, '2018-03-12', 1, 10),
	('2-740528-29-6812-9', 'Gamal', 'Rashid','1974-05-28', 'Male', '102 El Hegaz St., HELIOPOLIS', 'Records Manager', 14000, '2020-09-01', 1, 11),
	('2-980724-24-7317-5', 'Gihan', 'Samir', '1998-07-24', 'Female', 'Ali EL Guindy St., Off Ahmed Fakhry St., Zone No.6', 'Judicial Assistant', 10000, '2022-06-20', 1, 12),
	('2-840626-16-7238-1', 'Silvia', 'Hadi', '1984-06-26', 'Female', '12 Teba St., From Gameat El Dewal St. Mohandeseen', 'Security Manager', 22000, '2019-11-04', 1, 13),
	('2-970112-19-2706-7', 'Vivienne', 'Ismail','1997-01-12', 'Female', 'El-Manashy Rd., Sevil', 'Finance Officer', 10000, '2023-02-15', 2, 10),
	('2-760318-18-2470-1', 'Doaa', 'Shaker', '1976-03-18', 'Female', '42 El Nasr St., Maadi, Cairo', 'Case Processing Officer', 8000, '2020-01-20', 2, 11),
	('2-921008-21-9364-9', 'Maged', 'Amin', '1992-10-08', 'Male', '28 El Sultan Hussein St., Sidi Gaber, Alexandria', 'Court Reporter', 10000, '2021-09-01', 2, 12),
	('2-820211-13-6042-7', 'Aya', 'Mahmoud', '1982-02-11', 'Female', '11 El Bahr St., Damietta', 'Bailiff', 15000, '2022-02-15', 2, 13);

-- Case
INSERT INTO court_case (case_number, case_type, filing_date, case_status, court_id)
VALUES
	(101, 'Civil', '2025-11-01', 'Closed', 1),
	(201, 'Criminal', '2025-11-03', 'Appealed', 2);

-- Hearing
INSERT INTO hearing (hearing_id, hearing_date, hearing_time, status, case_number, court_id, room_number)
VALUES
    (1, '2026-11-21', '09:00:00', 'Completed', 101, 1, 101),
	(2, '2026-11-27', '10:30:00', 'Completed', 201, 2, 201);

-- Verdict
INSERT INTO verdict (verdict_id, verdict_date, decision, case_number)
VALUES
    (1, '2026-11-28', 'Civil claim dismissed due to insufficient evidence', 101),
    (2, '2026-12-02', 'Appeal rejected; original judgment upheld', 201);

-- Witness
INSERT INTO witness (ssn, name, address, contact_info, criminal_record, financial_status, psychological_status, position)
VALUES
	('2-980101-12-3456-7', 'Layla Hassan', '15 Nasr Road, Cairo', '+20 101 112 2334', 'None', 'Moderate income', 'Stable', 'Accountant'),
	('2-950505-76-5432-1', 'Karim Mahmoud', '8 Dokki Street, Giza', '+20 112 233 4455', 'None', 'Moderate income',' Stable', 'Engineer');

-- Legal professional
INSERT INTO legal_professional (legalprofessional_id, first_name, second_name, position, office_number)
VALUES
	(4827, 'Bassem', 'Kamal', 'Judge', 'EG1-002-999'),
	(1639, 'Heba', 'Riad', 'Prosecutor', 'EG2-900-342'),
	(7054, 'Mona', 'Galal', 'Judge', 'EG1-033-951'),
	(2916, 'Sherif', 'Ezzat', 'Prosecutor', 'EG2-052-300');

-- Lawyer
INSERT INTO lawyer (license_number, first_name, last_name, contact_info, address, specialization)
VALUES
	('EG-LAW-814', 'Salma', 'Farouk', '+20 115 555 9737', '3 El Obour St., Luxor', 'Civil Litigation'),
	('EG-LAW-927', 'Tarek', 'Fawzy', '+20 125 557 5295', '22 El Galaa St., Ismailia', 'Criminal Law');

-- Litigant
INSERT INTO litigant (litigant_id, first_name, last_name, role, contact_info, address, age, ssn, criminal_record, financial_status, psychological_status, position)
VALUES
	(1, 'Yehia', 'Farouk', 'plaintiff', '+20 111 523 4709', '7 El Batal Ahmed Abdel Aziz St., Agouza, Giza', 38, '2-880415-19-6314-5', 'Reported', 'Low income', 'Not assessed', 'Importer'),
	(2, 'Rahma', 'Nabil', 'defendant', '+20 157 805 5893', '16 El Nozha St., El Nozha, Cairo', 36, '2-900712-11-4728-9', 'None', 'Moderate income', 'Stable', 'Contractor'),
	(3, 'Shady', 'Hassan', 'plaintiff', '+20 121 675 2857', '53 El Teraa El Bolakia St., Shubra, Cairo', 32, '2-931217-27-5402-3', 'Reported', 'Low income', 'Not assessed', 'Mechanic'),
	(4, 'Nasir', 'Raouf', 'defendant', '+20 159 754 6141', '8 El Khalifa El Maamoun St., Heliopolis, Cairo', 47, '2-790928-32-8051-7', 'None', 'Moderate income', 'Not assessed', 'Accountant');

-- all relations
INSERT INTO case_lawyer (case_number, license_number)
VALUES
	(101, 'EG-LAW-814'),
	(201, 'EG-LAW-927');

INSERT INTO case_witness (case_number, witness_ssn, relationship_to_case)
VALUES
    (101, '2-980101-12-3456-7', 'Eyewitness'),
    (201, '2-950505-76-5432-1', 'Expert Witness');

INSERT INTO legal_professional_case (legalprofessional_id, case_number)
VALUES
	(4827, 101),
	(1639, 101),
	(7054, 201),
	(2916, 201);

INSERT INTO lawyer_litigant (license_number, litigant_id)
VALUES
	('EG-LAW-814', 2),
	('EG-LAW-927', 4);

INSERT INTO litigant_sues_litigant (plaintiff_id, defendant_id, case_number)
VALUES
	(1, 2, 101),
	(3, 4, 201);
