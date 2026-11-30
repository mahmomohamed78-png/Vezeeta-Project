package com.mycompany.sql;

import entities.*;
import java.time.LocalDate;
import java.time.LocalTime;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

public class DataSeeder {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // Clinics
        Clinic clinic1 = new Clinic("Cairo Medical Center","Nasr City","01011111111");
        Clinic clinic2 = new Clinic("Elite Clinic","Heliopolis","01022222222");
        session.persist(clinic1);
        session.persist(clinic2);

        // Specializations
        Specialization spec1 = new Specialization("Cardiology", "Heart Specialist");
        Specialization spec2 = new Specialization("Dermatology", "Skin Specialist");
        session.persist(spec1);
        session.persist(spec2);

        // Doctors
        Doctor doctor1 = new Doctor("Ahmed","Mohamed","Ali","DOC1001",500,clinic1,spec1);
        Doctor doctor2 = new Doctor("Sara","Hassan","Mahmoud","DOC1002",450,clinic2,spec2);
        session.persist(doctor1);
        session.persist(doctor2);

        // Patients
        Patient patient1 = new Patient("Omar","Ahmed","Ibrahim","omar@gmail.com",LocalDate.of(2003, 5, 10));
        Patient patient2 = new Patient("Mona","Adel","Kamal","mona@gmail.com",LocalDate.of(2002, 8, 15));
        session.persist(patient1);
        session.persist(patient2);

        // Doctor Phones
        session.persist(new DoctorPhone("01099999991", doctor1));

        session.persist(new DoctorPhone("01099999992", doctor2));

        // Patient Phones
        session.persist(new PatientPhone("01177777771", patient1));

        session.persist(new PatientPhone("01177777772", patient2));

        // Appointments
        Appointment appointment1 = new Appointment(LocalDate.now(),LocalTime.of(10, 0),"Confirmed","Offline",500,patient1,doctor1);
        Appointment appointment2 = new Appointment(LocalDate.now().plusDays(1),LocalTime.of(12, 30),"Pending","Online",450,patient2,doctor2);
        session.persist(appointment1);
        session.persist(appointment2);

        tx.commit();

        session.close();

        System.out.println("Data Inserted Successfully");
    }
}