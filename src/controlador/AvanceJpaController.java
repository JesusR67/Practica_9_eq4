/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import controlador.exceptions.NonexistentEntityException;
import java.io.Serializable;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Query;
import javax.persistence.EntityNotFoundException;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import modelo.Avance;
import modelo.Proyecto;

/**
 *
 * @author Kille
 */
public class AvanceJpaController implements Serializable {

    public AvanceJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Avance avance) {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Proyecto idProyecto = avance.getIdProyecto();
            if (idProyecto != null) {
                idProyecto = em.getReference(idProyecto.getClass(), idProyecto.getIdProyecto());
                avance.setIdProyecto(idProyecto);
            }
            em.persist(avance);
            if (idProyecto != null) {
                idProyecto.getAvanceCollection().add(avance);
                idProyecto = em.merge(idProyecto);
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Avance avance) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Avance persistentAvance = em.find(Avance.class, avance.getIdAvance());
            Proyecto idProyectoOld = persistentAvance.getIdProyecto();
            Proyecto idProyectoNew = avance.getIdProyecto();
            if (idProyectoNew != null) {
                idProyectoNew = em.getReference(idProyectoNew.getClass(), idProyectoNew.getIdProyecto());
                avance.setIdProyecto(idProyectoNew);
            }
            avance = em.merge(avance);
            if (idProyectoOld != null && !idProyectoOld.equals(idProyectoNew)) {
                idProyectoOld.getAvanceCollection().remove(avance);
                idProyectoOld = em.merge(idProyectoOld);
            }
            if (idProyectoNew != null && !idProyectoNew.equals(idProyectoOld)) {
                idProyectoNew.getAvanceCollection().add(avance);
                idProyectoNew = em.merge(idProyectoNew);
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Integer id = avance.getIdAvance();
                if (findAvance(id) == null) {
                    throw new NonexistentEntityException("The avance with id " + id + " no longer exists.");
                }
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void destroy(Integer id) throws NonexistentEntityException {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Avance avance;
            try {
                avance = em.getReference(Avance.class, id);
                avance.getIdAvance();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The avance with id " + id + " no longer exists.", enfe);
            }
            Proyecto idProyecto = avance.getIdProyecto();
            if (idProyecto != null) {
                idProyecto.getAvanceCollection().remove(avance);
                idProyecto = em.merge(idProyecto);
            }
            em.remove(avance);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Avance> findAvanceEntities() {
        return findAvanceEntities(true, -1, -1);
    }

    public List<Avance> findAvanceEntities(int maxResults, int firstResult) {
        return findAvanceEntities(false, maxResults, firstResult);
    }

    private List<Avance> findAvanceEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Avance.class));
            Query q = em.createQuery(cq);
            if (!all) {
                q.setMaxResults(maxResults);
                q.setFirstResult(firstResult);
            }
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public Avance findAvance(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Avance.class, id);
        } finally {
            em.close();
        }
    }

    public int getAvanceCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Avance> rt = cq.from(Avance.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
