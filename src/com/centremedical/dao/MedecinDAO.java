package com.centremedical.dao;

import com.centremedical.model.Medecin;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class MedecinDAO {

    private SessionFactory sessionFactory;

    public MedecinDAO(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public void save(Medecin medecin) {
        Session session = sessionFactory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.save(medecin);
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

    public Medecin getById(Long id) {
        Session session = sessionFactory.openSession();
        Medecin medecin = session.get(Medecin.class, id);
        session.close();
        return medecin;
    }

    public List<Medecin> getAll() {
        Session session = sessionFactory.openSession();
        List<Medecin> medecins = session.createQuery("FROM Medecin", Medecin.class).list();
        session.close();
        return medecins;
    }

    public void update(Medecin medecin) {
        Session session = sessionFactory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.update(medecin);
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

    public void delete(Medecin medecin) {
        Session session = sessionFactory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.delete(medecin);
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

    public ResultSet getMedecinsAsResultSet() {
        ResultSet rs = null;
        try {
            Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/centre_medical", "postgres", "lionot"); // Adapter les identifiants
            Statement stmt = con.createStatement();
            rs = stmt.executeQuery("SELECT codemed AS \"CODE MEDECINS\", nom AS \"NOM\", prenom AS \"PRENOM\", grade AS \"GRADE\" FROM medecin"); // Adapter au nom de la table
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rs;
    }

    public List<Long> getAllMedecinIds() {
        Session session = sessionFactory.openSession();
        List<Long> medecinIds = session.createQuery("SELECT m.id FROM Medecin m", Long.class).list();
        session.close();
        return medecinIds;
    }
}
