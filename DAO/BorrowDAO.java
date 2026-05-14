/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;


import config.JPAUtil;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import models.Borrow;
/**
 *
 * @author aya
 */
public class BorrowDAO {

    public List<Borrow> findAll() {
    EntityManager em = null;
    try {
        em = JPAUtil.getEntityManager();
        if (em == null) {
            return new ArrayList<>(); 
        }
        return em.createQuery("select b from Borrow b", Borrow.class).getResultList();
    } catch (Exception e) {
        e.printStackTrace();
        return new ArrayList<>();
    } finally {
       
        if (em != null && em.isOpen()) {
            em.close();
        }
    }
}
    
    public boolean insertOne(Borrow b){// NEW
         EntityManager em = null;
         try{
             em = JPAUtil.getEntityManager();
             em.getTransaction().begin();
             em.persist(b);// NEW STATE -> MANAGED STATE
             em.getTransaction().commit();
             return true;
         }catch(Exception c){
             return false;
         }
         finally{
             em.close(); // MANAGED STATE -> DETACHED STATE
         }
    }
    
    
    public boolean updateOne(Borrow b){  // DETACHED
        
        EntityManager em = null;
         try{
             em = JPAUtil.getEntityManager();
             em.getTransaction().begin();
             em.merge(b);// DETACHED STATE -> MANAGED STATE
             em.getTransaction().commit();
             return true;
         }catch(Exception c){
             return false;
         }
         finally{
             em.close();// MANAGED STATE -> DETACHED STATE
         }
    }
    
    
    public boolean deleteOne(Borrow b){ // DETACHED
        
         EntityManager em = null;
         try{
             em = JPAUtil.getEntityManager();
             em.getTransaction().begin();
             Borrow managedBorrow = em.merge(b);
             em.remove(managedBorrow);
             em.getTransaction().commit();
             return true;
         }catch(Exception c){
             return false;
         }
         finally{
             em.close();
         }
    }
    public List<Borrow> findBorrowed() {
        EntityManager em = null;
        try {
            em = JPAUtil.getEntityManager();
           return em.createQuery(
                "SELECT b FROM Borrow b WHERE b.status = false", Borrow.class)
           .getResultList();
        } catch (Exception ex) {
            ex.printStackTrace();
            return new ArrayList<>();
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }

    
    public List<Borrow> searchByIds(Integer sId, Integer bId) {
        EntityManager em = null;
        try {
            em = JPAUtil.getEntityManager();
            
            TypedQuery<Borrow> query = em.createQuery(
                "SELECT b FROM Borrow b WHERE b.student.studentId = :sId AND b.book.bookId = :bId", 
                Borrow.class);
            
            query.setParameter("sId", sId);
            query.setParameter("bId", bId);
            
            return query.getResultList();
        } catch (Exception ex) {
              return new ArrayList<>();
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }
    
}