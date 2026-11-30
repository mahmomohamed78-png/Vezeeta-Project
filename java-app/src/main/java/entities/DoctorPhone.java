package entities;

import jakarta.persistence.*;

@Entity
@Table(name = "doctor_phone")
public class DoctorPhone {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String phone;

    @ManyToOne
    @JoinColumn(name = "doctorId")
    private Doctor doctor;

    public DoctorPhone() {
    }

    public DoctorPhone(String phone, Doctor doctor) {
        this.phone = phone;
        this.doctor = doctor;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }
}