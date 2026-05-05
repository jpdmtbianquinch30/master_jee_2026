package sn.isi.master2026.repository;

import jakarta.persistence.EntityManager;
import sn.isi.master2026.model.Assurance;
import sn.isi.master2026.utils.JpaUtil;
import java.util.List;

public class AssuranceRepository {

    public void add(Assurance assurance){
        EntityManager db = JpaUtil.getEntityManager();
        try {
            db.getTransaction().begin();
            db.persist(assurance);
            db.getTransaction().commit();
        } finally {
            db.close();
        }
    }

    public Assurance getById(int id){
        EntityManager db = JpaUtil.getEntityManager();
        try {
            return db.find(Assurance.class, id);
        } finally {
            db.close();
        }
    }

    public void update(Assurance assurance){
        EntityManager db = JpaUtil.getEntityManager();
        try {
            db.getTransaction().begin();
            db.merge(assurance);
            db.getTransaction().commit();
        } finally {
            db.close();
        }
    }

    public void delete(int id){
        EntityManager db = JpaUtil.getEntityManager();
        try {
            db.getTransaction().begin();
            Assurance a = db.find(Assurance.class, id);
            db.remove(a);
            db.getTransaction().commit();
        } finally {
            db.close();
        }
    }

    public List<Assurance> getAll(){
        EntityManager db = JpaUtil.getEntityManager();
        try {
            return db.createQuery("SELECT a FROM Assurance a", Assurance.class).getResultList();
        } finally {
            db.close();
        }
    }
}
