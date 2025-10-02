/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import Entity.SuperHeroe;
import jakarta.persistence.EntityManager;
import java.util.List;
import util.JpaUtil;

/**
 *
 * @author Sandra
 */
public class SuperHeroeDAO implements ISuperHeroeDAO{

    @Override
    public void insertar(SuperHeroe e) {
        EntityManager em = JpaUtil.getEntityManager();
        try{
            em.getTransaction().begin();
            em.persist(e);
            em.getTransaction().commit();
        }
        catch(Exception ex){
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback(); 
            }
            throw ex;
        } finally {
            em.close();
        }
    }

    @Override
    public void actualizar(SuperHeroe e) {
        EntityManager em = JpaUtil.getEntityManager();
        try{
            em.getTransaction().begin();
            em.merge(e);
            em.getTransaction().commit();
        }
        catch(Exception ex){
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback(); 
            }
            throw ex;
        } finally {
            em.close();
        }

    }

    @Override
    public void eliminar(Long id) {
        EntityManager

    }

    @Override
    public SuperHeroe buscar(Long id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<SuperHeroe> listar() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
    
}
