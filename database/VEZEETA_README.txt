    VEZEETA PROJECT
    DBMS PHASE 2
_________________________________________________________________________________________________



    VIEW :-
====================================


CREATE OR REPLACE VIEW vw_doctor_details AS

SELECT
    d.doctorid,
    d.firstname,
    d.middlename,
    d.lastname,
    s.specializationname,
    c.clinicname,
    d.consultationfee

FROM doctor d

JOIN specialization s
ON d.specializationid = s.specializationid

JOIN clinic c
ON d.clinicid = c.clinicid;



 /*
Test View 

SELECT *
FROM vw_doctor_details; 
 */

_________________________________________________________________________________________________________________________________

    MATERIALIZED VIEW :-
==================================================

CREATE MATERIALIZED VIEW mv_doctor_appointments AS

SELECT
    d.doctorid,
    d.firstname,
    d.lastname,
    COUNT(a.appointmentid) AS total_appointments

FROM doctor d

LEFT JOIN appointment a
ON d.doctorid = a.doctorid

GROUP BY
    d.doctorid,
    d.firstname,
    d.lastname;



 /*
Test Materialized View

SELECT *
FROM mv_doctor_appointments;



 Refresh Materialized View 

REFRESH MATERIALIZED VIEW mv_doctor_appointments; 
 */

_____________________________________________________________________________________________________________

    FUNCTION :-
===================================

CREATE OR REPLACE FUNCTION
fn_total_appointments(p_doctor_id INT)

RETURNS INT

LANGUAGE plpgsql

AS $$

DECLARE

    total_count INT;

BEGIN

    SELECT COUNT(*)
    INTO total_count

    FROM appointment

    WHERE doctorid = p_doctor_id;

    RETURN total_count;

END;

$$;



 /*
Test Function 

SELECT fn_total_appointments(1); 
 */



____________________________________________________________________________________________________________________________

    STORED PROCEDURE :-
==============================================

CREATE OR REPLACE PROCEDURE
update_consultation_fee
(
    p_doctor_id INT,
    p_new_fee NUMERIC
)

LANGUAGE plpgsql

AS $$

BEGIN

    UPDATE doctor

    SET consultationfee = p_new_fee

    WHERE doctorid = p_doctor_id;

END;

$$;



 /*
Test Procedure

SELECT
    doctorid,
    firstname,
    consultationfee
FROM doctor
WHERE doctorid = 1;



CALL update_consultation_fee(1,600);



SELECT
    doctorid,
    firstname,
    consultationfee
FROM doctor
WHERE doctorid = 1;
 */



_________________________________________________________________________________________________________

    INDEXES :-
====================================

CREATE INDEX idx_patient_email
ON patient(email);



CREATE INDEX idx_appointment_doctor
ON appointment(doctorid);



CREATE INDEX idx_appointment_patient
ON appointment(patientid);



/* 
View Existing Indexes

SELECT indexname
FROM pg_indexes
WHERE schemaname = 'public';
 */