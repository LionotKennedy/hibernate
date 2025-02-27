package com.centremedical.dao;

import com.centremedical.model.Visiter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Date;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;

public class VisiterDAO {

    private SessionFactory sessionFactory;

    public VisiterDAO(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public void save(Visiter visiter) {
        Session session = sessionFactory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.save(visiter);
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

    public Visiter getById(Long id) {
        Session session = sessionFactory.openSession();
        Visiter visiter = session.get(Visiter.class, id);
        session.close();
        return visiter;
    }

    public List<Visiter> getAll() {
        Session session = sessionFactory.openSession();
        List<Visiter> visiters = session.createQuery("FROM Visiter", Visiter.class).list();
        session.close();
        return visiters;
    }

    public void update(Visiter visiter) {
        Session session = sessionFactory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.update(visiter);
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

    public void delete(Visiter visiter) {
        Session session = sessionFactory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.delete(visiter);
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

    public ResultSet getVisiterAsResultSet() {
        ResultSet rs = null;
        try {
            Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/centre_medical", "postgres", "lionot"); // Adapter les identifiants
            Statement stmt = con.createStatement();
            rs = stmt.executeQuery("SELECT id AS \"CODE  VISITES\", codemed AS \"CODE  MEDECINS\", codepat AS \"CODE  PATIENTS\", date AS \"DATE\" FROM visiter"); // Adapter au nom de la table
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rs;
    }

    public boolean existsAppointment(Long medecinId, Long patientId, Date date) {
        Session session = sessionFactory.openSession();
        try {
            java.sql.Date sqlDate = new java.sql.Date(date.getTime());

            Long count = (Long) session.createQuery(
                    "SELECT COUNT(*) FROM Visiter v "
                    + "WHERE v.medecin.id = :medecinId "
                    + "AND v.patient.id = :patientId "
                    + "AND DATE(v.date) = :date") // Changed from v.dateVisite to v.date
                    .setParameter("medecinId", medecinId)
                    .setParameter("patientId", patientId)
                    .setParameter("date", sqlDate)
                    .uniqueResult();

            return count > 0;
        } finally {
            session.close();
        }
    }

    public boolean existsAppointment_2(Long medecinId, Long patientId, Date date, Long currentVisiterId) {
        Session session = sessionFactory.openSession();
        try {
            java.sql.Date sqlDate = new java.sql.Date(date.getTime());

            Long count = (Long) session.createQuery(
                    "SELECT COUNT(*) FROM Visiter v "
                    + "WHERE v.medecin.codemed = :medecinId " // Changed from id to codemed
                    + "AND v.patient.codepat = :patientId " // Changed from id to codepat
                    + "AND DATE(v.date) = :date "
                    + "AND v.id != :currentVisiterId") // Exclude current appointment
                    .setParameter("medecinId", medecinId)
                    .setParameter("patientId", patientId)
                    .setParameter("date", sqlDate)
                    .setParameter("currentVisiterId", currentVisiterId)
                    .uniqueResult();

            return count > 0;
        } finally {
            session.close();
        }
    }
}
