package com.centremedical.model;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "visiter")
public class Visiter {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "codemed")
    private Medecin medecin;

    @ManyToOne
    @JoinColumn(name = "codepat")
    private Patient patient;

    @Column(name = "date")
    @Temporal(TemporalType.DATE)
    private Date date;

    // Constructors, getters, and setters
    public Visiter() {}

    public Visiter(Medecin medecin, Patient patient, Date date) {
        this.medecin = medecin;
        this.patient = patient;
        this.date = date;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Medecin getMedecin() { return medecin; }
    public void setMedecin(Medecin medecin) { this.medecin = medecin; }
    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }
    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }
}