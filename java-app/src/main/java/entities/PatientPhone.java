package entities;

import jakarta.persistence.*;

@Entity
@Table(name = "patient_phone")
public class PatientPhone {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String phone;

    @ManyToOne
    @JoinColumn(name = "patientId")
    private Patient patient;

    public PatientPhone() {
    }

    public PatientPhone(String phone, Patient patient) {
        this.phone = phone;
        this.patient = patient;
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

    public Patient getPatient() {
        return patient;
    }
    public void setPatient(Patient patient) {
        this.patient = patient;
    }
}