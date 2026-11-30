
<h1 align="center">
  <br>
  🏥 Vezeeta Clone — Medical Appointment System
  <br>
</h1>

<p align="center">
  <img src="https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=java&logoColor=white"/>
  <img src="https://img.shields.io/badge/Hibernate-6.6.4-59666C?style=for-the-badge&logo=hibernate&logoColor=white"/>
  <img src="https://img.shields.io/badge/PostgreSQL-18-316192?style=for-the-badge&logo=postgresql&logoColor=white"/>
  <img src="https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white"/>
  <img src="https://img.shields.io/badge/NetBeans-IDE-1B6AC6?style=for-the-badge&logo=apachenetbeanside&logoColor=white"/>
</p>

<p align="center">
  A <strong>Java-based medical appointment management system</strong> inspired by Vezeeta,
  built with <strong>Hibernate ORM</strong> and <strong>PostgreSQL</strong> as a DBMS course project.
  The system models the full lifecycle of a medical appointment — from patient registration to doctor assignment and scheduling.
</p>

---

## 📌 Table of Contents

- [About the Project](#-about-the-project)
- [Database Diagrams](#-database-diagrams)
- [Project Structure](#-project-structure)
- [Entities](#-entities)
- [Database Features](#-database-features)
- [Technologies Used](#-technologies-used)
- [Getting Started](#-getting-started)

---

## 🩺 About the Project

This project is a **Phase 2 DBMS project** that simulates a simplified version of the [Vezeeta](https://www.vezeeta.com) medical appointment platform.

The system allows:
- 👤 Registering **patients** with their personal details and phone numbers
- 🩺 Managing **doctors** with their specializations, clinics, and consultation fees
- 🏥 Organizing **clinics** and their locations
- 📅 Booking **appointments** between patients and doctors with status tracking
- 🔍 Querying data through **Views**, **Materialized Views**, **Functions**, and **Stored Procedures**

---

## 🗂️ Database Diagrams

### Relational Schema
![Relational Schema](database/diagrams/relational_schema.png)
📥 [Download PDF](database/diagrams/relational_schema.pdf)

### Conceptual ER Diagram (Chen Notation)
![Conceptual ER Diagram](database/diagrams/conceptual_ER_diagram.png)
📥 [Download PDF](database/diagrams/conceptual_ER_diagram.pdf)

---

## 📁 Project Structure

```
Vezeeta-Project/
│
├── java-app/                          # Java Maven Project (NetBeans)
│   ├── pom.xml                        # Maven dependencies
│   └── src/
│       └── main/
│           ├── java/
│           │   ├── entities/          # JPA Entity classes
│           │   │   ├── Patient.java
│           │   │   ├── PatientPhone.java
│           │   │   ├── Doctor.java
│           │   │   ├── DoctorPhone.java
│           │   │   ├── Clinic.java
│           │   │   ├── Specialization.java
│           │   │   └── Appointment.java
│           │   ├── util/
│           │   │   └── HibernateUtil.java   # Hibernate Session Factory
│           │   └── com/mycompany/sql/
│           │       ├── DataSeeder.java       # Inserts sample data
│           │       └── TestConnection.java   # Tests DB connection
│           └── resources/
│               └── hibernate.cfg.xml        # Hibernate + DB config
│
└── database/
    ├── vesetaDataBaseBackUp               # PostgreSQL database backup
    ├── VEZEETA_README.txt                 # SQL scripts (Views, Functions, Procedures)
    └── diagrams/
        ├── relational_schema.png          # Relational schema diagram
        └── conceptual_ER_diagram.png      # Conceptual ER diagram (Chen notation)
```

---

## 🧩 Entities

| Entity | Description | Key Fields |
|--------|-------------|------------|
| `Patient` | Registered patients | `patientId`, `firstName`, `email`, `dateOfBirth` |
| `PatientPhone` | Patient phone numbers (multi-valued) | `patientId`, `phone` |
| `Doctor` | Licensed doctors | `doctorId`, `licenseNo`, `consultationFee` |
| `DoctorPhone` | Doctor phone numbers (multi-valued) | `doctorId`, `phone` |
| `Clinic` | Medical clinics | `clinicId`, `clinicName`, `address`, `phone` |
| `Specialization` | Doctor specializations | `specializationId`, `specializationName`, `description` |
| `Appointment` | Booked appointments | `appointmentId`, `date`, `time`, `status`, `consultationType` |

### Relationships

```
Patient      ──< Appointment >── Doctor
Doctor       >── Specialization
Doctor       >── Clinic
Patient      ──< PatientPhone
Doctor       ──< DoctorPhone
```

---

## 🛢️ Database Features

### ✅ Views
```sql
-- Returns full doctor info joined with specialization and clinic
CREATE OR REPLACE VIEW vw_doctor_details AS
SELECT d.doctorId, d.firstName, d.lastName,
       s.specializationName, c.clinicName, d.consultationFee
FROM doctor d
JOIN specialization s ON d.specializationId = s.specializationId
JOIN clinic c ON d.clinicId = c.clinicId;
```

### ✅ Materialized View
```sql
-- Counts total appointments per doctor
CREATE MATERIALIZED VIEW mv_doctor_appointments AS
SELECT d.doctorId, d.firstName, d.lastName,
       COUNT(a.appointmentId) AS total_appointments
FROM doctor d
LEFT JOIN appointment a ON d.doctorId = a.doctorId
GROUP BY d.doctorId, d.firstName, d.lastName;
```

### ✅ Function
```sql
-- Returns total appointments count for a given doctor
CREATE OR REPLACE FUNCTION fn_total_appointments(p_doctor_id INT)
RETURNS INT LANGUAGE plpgsql AS $$
DECLARE total_count INT;
BEGIN
  SELECT COUNT(*) INTO total_count FROM appointment WHERE doctorId = p_doctor_id;
  RETURN total_count;
END; $$;
```

### ✅ Stored Procedure
```sql
-- Updates consultation fee for a given doctor
CREATE OR REPLACE PROCEDURE update_consultation_fee(p_doctor_id INT, p_new_fee NUMERIC)
LANGUAGE plpgsql AS $$
BEGIN
  UPDATE doctor SET consultationFee = p_new_fee WHERE doctorId = p_doctor_id;
END; $$;
```

### ✅ Indexes
```sql
CREATE INDEX idx_patient_email     ON patient(email);
CREATE INDEX idx_appointment_doctor ON appointment(doctorId);
CREATE INDEX idx_appointment_patient ON appointment(patientId);
```

---

## 🛠️ Technologies Used

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 17 | Core programming language |
| Hibernate ORM | 6.6.4 | Object-Relational Mapping |
| PostgreSQL | 18 | Relational Database |
| Jakarta Persistence | 3.1.0 | JPA Annotations |
| Apache Maven | — | Dependency management & build |
| NetBeans IDE | — | Development environment |
| pgAdmin | — | Database administration |

---

## 🚀 Getting Started

### Prerequisites
- Java 17+
- PostgreSQL installed and running
- Maven
- NetBeans (or any Java IDE)

### Database Setup
1. Open **pgAdmin**
2. Create a new database named: `dmsJavaProject`
3. Right-click the database → **Restore**
4. Select the file: `database/vesetaDataBaseBackUp`
5. Click **Restore**

### Configure Connection
Edit `java-app/src/main/resources/hibernate.cfg.xml`:
```xml
<property name="hibernate.connection.url">
    jdbc:postgresql://localhost:5432/dmsJavaProject
</property>
<property name="hibernate.connection.username">postgres</property>
<property name="hibernate.connection.password">YOUR_PASSWORD</property>
```

### Run the Project
```bash
cd java-app
mvn compile
mvn exec:java -Dexec.mainClass="com.mycompany.sql.TestConnection"
```

---

<p align="center">
  Made with ❤️ as a DBMS Course Project
</p>
