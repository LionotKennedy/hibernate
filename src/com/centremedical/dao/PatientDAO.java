package com.centremedical.dao;

import com.centremedical.model.Patient;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.PreparedStatement;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;

public class PatientDAO {

    private SessionFactory sessionFactory;

    public PatientDAO(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public void save(Patient patient) {
        Session session = sessionFactory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.save(patient);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    public Patient getById(Long id) {
        Session session = sessionFactory.openSession();
        Patient patient = session.get(Patient.class, id);
        session.close();
        return patient;
    }

    public List<Patient> getAll() {
        Session session = sessionFactory.openSession();
        List<Patient> patients = session.createQuery("FROM Patient", Patient.class).list();
        session.close();
        return patients;
    }

    public void update(Patient patient) {
        Session session = sessionFactory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.update(patient);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    public void delete(Patient patient) {
        Session session = sessionFactory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.delete(patient);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    public List<Patient> searchByCodeOrName(String search) {
        Session session = sessionFactory.openSession();
        List<Patient> patients = session.createQuery("FROM Patient WHERE codepat = :search OR nom LIKE :searchName", Patient.class)
                .setParameter("search", search)
                .setParameter("searchName", "%" + search + "%")
                .list();
        session.close();
        return patients;
    }

    public ResultSet getPatientsAsResultSet() {
        ResultSet rs = null;
        try {
            Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/centre_medical", "postgres", "lionot"); // Adapter les identifiants
            Statement stmt = con.createStatement();
            rs = stmt.executeQuery("SELECT codepat AS \"CODE  PATIENTS\", nom AS \"NOM\", prenom AS \"PRENOM\", sexe AS \"SEXE\", adresse AS \"ADRESSE\" FROM patient"); // Adapter au nom de la table
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rs;
    }

    public ResultSet searchPatientsAsResultSet(String search) {
        ResultSet rs = null;
        try {
            Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/centre_medical", "postgres", "lionot");
            PreparedStatement pstmt = con.prepareStatement("SELECT codepat AS \"CODE  PATIENTS\", nom AS \"NOM\", prenom AS \"PRENOM\", sexe AS \"SEXE\", adresse AS \"ADRESSE\" FROM patient WHERE CAST(codepat AS VARCHAR) LIKE ? OR nom LIKE ?");
            pstmt.setString(1, "%" + search + "%");
            pstmt.setString(2, "%" + search + "%");
            rs = pstmt.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rs;
    }

    public List<Long> getAllPatientIds() {
        Session session = sessionFactory.openSession();
        List<Long> patientIds = session.createQuery("SELECT p.id FROM Patient p", Long.class).list();
        session.close();
        return patientIds;
    }

}
