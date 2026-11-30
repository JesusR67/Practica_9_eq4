/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import controlador.exceptions.IllegalOrphanException;
import controlador.exceptions.NonexistentEntityException;
import java.io.Serializable;
import javax.persistence.Query;
import javax.persistence.EntityNotFoundException;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import modelo.Proyecto;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import modelo.Investigador;

/**
 *
 * @author Kille
 */
public class InvestigadorJpaController implements Serializable {

    public InvestigadorJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Investigador investigador) {
        if (investigador.getProyectoCollection() == null) {
            investigador.setProyectoCollection(new ArrayList<Proyecto>());
        }
        if (investigador.getProyectoCollection1() == null) {
            investigador.setProyectoCollection1(new ArrayList<Proyecto>());
        }
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Collection<Proyecto> attachedProyectoCollection = new ArrayList<Proyecto>();
            for (Proyecto proyectoCollectionProyectoToAttach : investigador.getProyectoCollection()) {
                proyectoCollectionProyectoToAttach = em.getReference(proyectoCollectionProyectoToAttach.getClass(), proyectoCollectionProyectoToAttach.getIdProyecto());
                attachedProyectoCollection.add(proyectoCollectionProyectoToAttach);
            }
            investigador.setProyectoCollection(attachedProyectoCollection);
            Collection<Proyecto> attachedProyectoCollection1 = new ArrayList<Proyecto>();
            for (Proyecto proyectoCollection1ProyectoToAttach : investigador.getProyectoCollection1()) {
                proyectoCollection1ProyectoToAttach = em.getReference(proyectoCollection1ProyectoToAttach.getClass(), proyectoCollection1ProyectoToAttach.getIdProyecto());
                attachedProyectoCollection1.add(proyectoCollection1ProyectoToAttach);
            }
            investigador.setProyectoCollection1(attachedProyectoCollection1);
            em.persist(investigador);
            for (Proyecto proyectoCollectionProyecto : investigador.getProyectoCollection()) {
                proyectoCollectionProyecto.getInvestigadorCollection().add(investigador);
                proyectoCollectionProyecto = em.merge(proyectoCollectionProyecto);
            }
            for (Proyecto proyectoCollection1Proyecto : investigador.getProyectoCollection1()) {
                Investigador oldIdInvestigadorOfProyectoCollection1Proyecto = proyectoCollection1Proyecto.getIdInvestigador();
                proyectoCollection1Proyecto.setIdInvestigador(investigador);
                proyectoCollection1Proyecto = em.merge(proyectoCollection1Proyecto);
                if (oldIdInvestigadorOfProyectoCollection1Proyecto != null) {
                    oldIdInvestigadorOfProyectoCollection1Proyecto.getProyectoCollection1().remove(proyectoCollection1Proyecto);
                    oldIdInvestigadorOfProyectoCollection1Proyecto = em.merge(oldIdInvestigadorOfProyectoCollection1Proyecto);
                }
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Investigador investigador) throws IllegalOrphanException, NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Investigador persistentInvestigador = em.find(Investigador.class, investigador.getIdInvestigador());
            Collection<Proyecto> proyectoCollectionOld = persistentInvestigador.getProyectoCollection();
            Collection<Proyecto> proyectoCollectionNew = investigador.getProyectoCollection();
            Collection<Proyecto> proyectoCollection1Old = persistentInvestigador.getProyectoCollection1();
            Collection<Proyecto> proyectoCollection1New = investigador.getProyectoCollection1();
            List<String> illegalOrphanMessages = null;
            for (Proyecto proyectoCollection1OldProyecto : proyectoCollection1Old) {
                if (!proyectoCollection1New.contains(proyectoCollection1OldProyecto)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Proyecto " + proyectoCollection1OldProyecto + " since its idInvestigador field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            Collection<Proyecto> attachedProyectoCollectionNew = new ArrayList<Proyecto>();
            for (Proyecto proyectoCollectionNewProyectoToAttach : proyectoCollectionNew) {
                proyectoCollectionNewProyectoToAttach = em.getReference(proyectoCollectionNewProyectoToAttach.getClass(), proyectoCollectionNewProyectoToAttach.getIdProyecto());
                attachedProyectoCollectionNew.add(proyectoCollectionNewProyectoToAttach);
            }
            proyectoCollectionNew = attachedProyectoCollectionNew;
            investigador.setProyectoCollection(proyectoCollectionNew);
            Collection<Proyecto> attachedProyectoCollection1New = new ArrayList<Proyecto>();
            for (Proyecto proyectoCollection1NewProyectoToAttach : proyectoCollection1New) {
                proyectoCollection1NewProyectoToAttach = em.getReference(proyectoCollection1NewProyectoToAttach.getClass(), proyectoCollection1NewProyectoToAttach.getIdProyecto());
                attachedProyectoCollection1New.add(proyectoCollection1NewProyectoToAttach);
            }
            proyectoCollection1New = attachedProyectoCollection1New;
            investigador.setProyectoCollection1(proyectoCollection1New);
            investigador = em.merge(investigador);
            for (Proyecto proyectoCollectionOldProyecto : proyectoCollectionOld) {
                if (!proyectoCollectionNew.contains(proyectoCollectionOldProyecto)) {
                    proyectoCollectionOldProyecto.getInvestigadorCollection().remove(investigador);
                    proyectoCollectionOldProyecto = em.merge(proyectoCollectionOldProyecto);
                }
            }
            for (Proyecto proyectoCollectionNewProyecto : proyectoCollectionNew) {
                if (!proyectoCollectionOld.contains(proyectoCollectionNewProyecto)) {
                    proyectoCollectionNewProyecto.getInvestigadorCollection().add(investigador);
                    proyectoCollectionNewProyecto = em.merge(proyectoCollectionNewProyecto);
                }
            }
            for (Proyecto proyectoCollection1NewProyecto : proyectoCollection1New) {
                if (!proyectoCollection1Old.contains(proyectoCollection1NewProyecto)) {
                    Investigador oldIdInvestigadorOfProyectoCollection1NewProyecto = proyectoCollection1NewProyecto.getIdInvestigador();
                    proyectoCollection1NewProyecto.setIdInvestigador(investigador);
                    proyectoCollection1NewProyecto = em.merge(proyectoCollection1NewProyecto);
                    if (oldIdInvestigadorOfProyectoCollection1NewProyecto != null && !oldIdInvestigadorOfProyectoCollection1NewProyecto.equals(investigador)) {
                        oldIdInvestigadorOfProyectoCollection1NewProyecto.getProyectoCollection1().remove(proyectoCollection1NewProyecto);
                        oldIdInvestigadorOfProyectoCollection1NewProyecto = em.merge(oldIdInvestigadorOfProyectoCollection1NewProyecto);
                    }
                }
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Integer id = investigador.getIdInvestigador();
                if (findInvestigador(id) == null) {
                    throw new NonexistentEntityException("The investigador with id " + id + " no longer exists.");
                }
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void destroy(Integer id) throws IllegalOrphanException, NonexistentEntityException {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Investigador investigador;
            try {
                investigador = em.getReference(Investigador.class, id);
                investigador.getIdInvestigador();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The investigador with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<Proyecto> proyectoCollection1OrphanCheck = investigador.getProyectoCollection1();
            for (Proyecto proyectoCollection1OrphanCheckProyecto : proyectoCollection1OrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Investigador (" + investigador + ") cannot be destroyed since the Proyecto " + proyectoCollection1OrphanCheckProyecto + " in its proyectoCollection1 field has a non-nullable idInvestigador field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            Collection<Proyecto> proyectoCollection = investigador.getProyectoCollection();
            for (Proyecto proyectoCollectionProyecto : proyectoCollection) {
                proyectoCollectionProyecto.getInvestigadorCollection().remove(investigador);
                proyectoCollectionProyecto = em.merge(proyectoCollectionProyecto);
            }
            em.remove(investigador);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Investigador> findInvestigadorEntities() {
        return findInvestigadorEntities(true, -1, -1);
    }

    public List<Investigador> findInvestigadorEntities(int maxResults, int firstResult) {
        return findInvestigadorEntities(false, maxResults, firstResult);
    }

    private List<Investigador> findInvestigadorEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Investigador.class));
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

    public Investigador findInvestigador(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Investigador.class, id);
        } finally {
            em.close();
        }
    }

    public int getInvestigadorCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Investigador> rt = cq.from(Investigador.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
