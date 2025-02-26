package com.centremedical.dao;

import com.centremedical.model.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

public class UserDAO {
    private final SessionFactory sessionFactory;

    public UserDAO(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    // Méthode d'authentification
    public User authenticate(String email, String password) {
        Session session = sessionFactory.openSession();
        try {
            Query<User> query = session.createQuery(
                "FROM User WHERE email = :email AND password = :password", User.class);
            query.setParameter("email", email);
            query.setParameter("password", password); // Dans un cas réel, utilisez le hachage du mot de passe

            User user = query.uniqueResult();
            if (user != null) {
                // Mise à jour de la dernière connexion
                Transaction tx = session.beginTransaction();
                user.setDerniereConnexion(new Date());
                session.update(user);
                tx.commit();
            }
            return user;
        } finally {
            session.close();
        }
    }

    // Méthode d'enregistrement
    public boolean register(User user) {
        Session session = sessionFactory.openSession();
        Transaction tx = null;
        try {
            // Vérifier si l'email existe déjà
            Query<Long> query = session.createQuery(
                "SELECT COUNT(u) FROM User u WHERE u.email = :email", Long.class);
            query.setParameter("email", user.getEmail());
            if (query.uniqueResult() > 0) {
                return false; // Email déjà utilisé
            }

            tx = session.beginTransaction();
            session.save(user);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        } finally {
            session.close();
        }
    }

    // Obtenir un utilisateur par ID
    public User getUserById(Long id) {
        Session session = sessionFactory.openSession();
        try {
            return session.get(User.class, id);
        } finally {
            session.close();
        }
    }

    // Obtenir un utilisateur par email
    public User getUserByEmail(String email) {
        Session session = sessionFactory.openSession();
        try {
            Query<User> query = session.createQuery(
                "FROM User WHERE email = :email", User.class);
            query.setParameter("email", email);
            return query.uniqueResult();
        } finally {
            session.close();
        }
    }

    // Obtenir tous les utilisateurs
    public List<User> getAllUsers() {
        Session session = sessionFactory.openSession();
        try {
            return session.createQuery("FROM User", User.class).list();
        } finally {
            session.close();
        }
    }

    // Mettre à jour un utilisateur
    public boolean updateUser(User user) {
        Session session = sessionFactory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.update(user);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        } finally {
            session.close();
        }
    }

    // Supprimer un utilisateur
    public boolean deleteUser(User user) {
        Session session = sessionFactory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.delete(user);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        } finally {
            session.close();
        }
    }

    // Changer le mot de passe
    public boolean changePassword(Long userId, String oldPassword, String newPassword) {
        Session session = sessionFactory.openSession();
        Transaction tx = null;
        try {
            User user = session.get(User.class, userId);
            if (user != null && user.getPassword().equals(oldPassword)) { // Dans un cas réel, utilisez le hachage
                tx = session.beginTransaction();
                user.setPassword(newPassword); // Dans un cas réel, hachez le nouveau mot de passe
                session.update(user);
                tx.commit();
                return true;
            }
            return false;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        } finally {
            session.close();
        }
    }

    // Rechercher des utilisateurs
    public List<User> searchUsers(String searchTerm) {
        Session session = sessionFactory.openSession();
        try {
            Query<User> query = session.createQuery(
                "FROM User WHERE nom LIKE :search OR prenom LIKE :search OR email LIKE :search", 
                User.class);
            query.setParameter("search", "%" + searchTerm + "%");
            return query.list();
        } finally {
            session.close();
        }
    }
}