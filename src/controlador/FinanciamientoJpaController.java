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
import modelo.Financiamiento;
import modelo.Proyecto;

/**
 *
 * @author Kille
 */
public class FinanciamientoJpaController implements Serializable {

    public FinanciamientoJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Financiamiento financiamiento) {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Proyecto idProyecto = financiamiento.getIdProyecto();
            if (idProyecto != null) {
                idProyecto = em.getReference(idProyecto.getClass(), idProyecto.getIdProyecto());
                financiamiento.setIdProyecto(idProyecto);
            }
            em.persist(financiamiento);
            if (idProyecto != null) {
                idProyecto.getFinanciamientoCollection().add(financiamiento);
                idProyecto = em.merge(idProyecto);
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Financiamiento financiamiento) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Financiamiento persistentFinanciamiento = em.find(Financiamiento.class, financiamiento.getIdFinanciamiento());
            Proyecto idProyectoOld = persistentFinanciamiento.getIdProyecto();
            Proyecto idProyectoNew = financiamiento.getIdProyecto();
            if (idProyectoNew != null) {
                idProyectoNew = em.getReference(idProyectoNew.getClass(), idProyectoNew.getIdProyecto());
                financiamiento.setIdProyecto(idProyectoNew);
            }
            financiamiento = em.merge(financiamiento);
            if (idProyectoOld != null && !idProyectoOld.equals(idProyectoNew)) {
                idProyectoOld.getFinanciamientoCollection().remove(financiamiento);
                idProyectoOld = em.merge(idProyectoOld);
            }
            if (idProyectoNew != null && !idProyectoNew.equals(idProyectoOld)) {
                idProyectoNew.getFinanciamientoCollection().add(financiamiento);
                idProyectoNew = em.merge(idProyectoNew);
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Integer id = financiamiento.getIdFinanciamiento();
                if (findFinanciamiento(id) == null) {
                    throw new NonexistentEntityException("The financiamiento with id " + id + " no longer exists.");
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
            Financiamiento financiamiento;
            try {
                financiamiento = em.getReference(Financiamiento.class, id);
                financiamiento.getIdFinanciamiento();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The financiamiento with id " + id + " no longer exists.", enfe);
            }
            Proyecto idProyecto = financiamiento.getIdProyecto();
            if (idProyecto != null) {
                idProyecto.getFinanciamientoCollection().remove(financiamiento);
                idProyecto = em.merge(idProyecto);
            }
            em.remove(financiamiento);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Financiamiento> findFinanciamientoEntities() {
        return findFinanciamientoEntities(true, -1, -1);
    }

    public List<Financiamiento> findFinanciamientoEntities(int maxResults, int firstResult) {
        return findFinanciamientoEntities(false, maxResults, firstResult);
    }

    private List<Financiamiento> findFinanciamientoEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Financiamiento.class));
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

    public Financiamiento findFinanciamiento(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Financiamiento.class, id);
        } finally {
            em.close();
        }
    }

    public int getFinanciamientoCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Financiamiento> rt = cq.from(Financiamiento.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
