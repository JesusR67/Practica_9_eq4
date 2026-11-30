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
import modelo.Investigador;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import modelo.Avance;
import modelo.Financiamiento;
import modelo.Proyecto;

/**
 *
 * @author Kille
 */
public class ProyectoJpaController implements Serializable {

    public ProyectoJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Proyecto proyecto) {
        if (proyecto.getInvestigadorCollection() == null) {
            proyecto.setInvestigadorCollection(new ArrayList<Investigador>());
        }
        if (proyecto.getAvanceCollection() == null) {
            proyecto.setAvanceCollection(new ArrayList<Avance>());
        }
        if (proyecto.getFinanciamientoCollection() == null) {
            proyecto.setFinanciamientoCollection(new ArrayList<Financiamiento>());
        }
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Investigador idInvestigador = proyecto.getIdInvestigador();
            if (idInvestigador != null) {
                idInvestigador = em.getReference(idInvestigador.getClass(), idInvestigador.getIdInvestigador());
                proyecto.setIdInvestigador(idInvestigador);
            }
            Collection<Investigador> attachedInvestigadorCollection = new ArrayList<Investigador>();
            for (Investigador investigadorCollectionInvestigadorToAttach : proyecto.getInvestigadorCollection()) {
                investigadorCollectionInvestigadorToAttach = em.getReference(investigadorCollectionInvestigadorToAttach.getClass(), investigadorCollectionInvestigadorToAttach.getIdInvestigador());
                attachedInvestigadorCollection.add(investigadorCollectionInvestigadorToAttach);
            }
            proyecto.setInvestigadorCollection(attachedInvestigadorCollection);
            Collection<Avance> attachedAvanceCollection = new ArrayList<Avance>();
            for (Avance avanceCollectionAvanceToAttach : proyecto.getAvanceCollection()) {
                avanceCollectionAvanceToAttach = em.getReference(avanceCollectionAvanceToAttach.getClass(), avanceCollectionAvanceToAttach.getIdAvance());
                attachedAvanceCollection.add(avanceCollectionAvanceToAttach);
            }
            proyecto.setAvanceCollection(attachedAvanceCollection);
            Collection<Financiamiento> attachedFinanciamientoCollection = new ArrayList<Financiamiento>();
            for (Financiamiento financiamientoCollectionFinanciamientoToAttach : proyecto.getFinanciamientoCollection()) {
                financiamientoCollectionFinanciamientoToAttach = em.getReference(financiamientoCollectionFinanciamientoToAttach.getClass(), financiamientoCollectionFinanciamientoToAttach.getIdFinanciamiento());
                attachedFinanciamientoCollection.add(financiamientoCollectionFinanciamientoToAttach);
            }
            proyecto.setFinanciamientoCollection(attachedFinanciamientoCollection);
            em.persist(proyecto);
            if (idInvestigador != null) {
                // idInvestigador.getProyectoCollection().add(proyecto);
                // idInvestigador = em.merge(idInvestigador);
            }
            for (Investigador investigadorCollectionInvestigador : proyecto.getInvestigadorCollection()) {
                investigadorCollectionInvestigador.getProyectoCollection().add(proyecto);
                investigadorCollectionInvestigador = em.merge(investigadorCollectionInvestigador);
            }
            for (Avance avanceCollectionAvance : proyecto.getAvanceCollection()) {
                Proyecto oldIdProyectoOfAvanceCollectionAvance = avanceCollectionAvance.getIdProyecto();
                avanceCollectionAvance.setIdProyecto(proyecto);
                avanceCollectionAvance = em.merge(avanceCollectionAvance);
                if (oldIdProyectoOfAvanceCollectionAvance != null) {
                    oldIdProyectoOfAvanceCollectionAvance.getAvanceCollection().remove(avanceCollectionAvance);
                    oldIdProyectoOfAvanceCollectionAvance = em.merge(oldIdProyectoOfAvanceCollectionAvance);
                }
            }
            for (Financiamiento financiamientoCollectionFinanciamiento : proyecto.getFinanciamientoCollection()) {
                Proyecto oldIdProyectoOfFinanciamientoCollectionFinanciamiento = financiamientoCollectionFinanciamiento.getIdProyecto();
                financiamientoCollectionFinanciamiento.setIdProyecto(proyecto);
                financiamientoCollectionFinanciamiento = em.merge(financiamientoCollectionFinanciamiento);
                if (oldIdProyectoOfFinanciamientoCollectionFinanciamiento != null) {
                    oldIdProyectoOfFinanciamientoCollectionFinanciamiento.getFinanciamientoCollection().remove(financiamientoCollectionFinanciamiento);
                    oldIdProyectoOfFinanciamientoCollectionFinanciamiento = em.merge(oldIdProyectoOfFinanciamientoCollectionFinanciamiento);
                }
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Proyecto proyecto) throws IllegalOrphanException, NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Proyecto persistentProyecto = em.find(Proyecto.class, proyecto.getIdProyecto());
            Investigador idInvestigadorOld = persistentProyecto.getIdInvestigador();
            Investigador idInvestigadorNew = proyecto.getIdInvestigador();
            Collection<Investigador> investigadorCollectionOld = persistentProyecto.getInvestigadorCollection();
            Collection<Investigador> investigadorCollectionNew = proyecto.getInvestigadorCollection();
            Collection<Avance> avanceCollectionOld = persistentProyecto.getAvanceCollection();
            Collection<Avance> avanceCollectionNew = proyecto.getAvanceCollection();
            Collection<Financiamiento> financiamientoCollectionOld = persistentProyecto.getFinanciamientoCollection();
            Collection<Financiamiento> financiamientoCollectionNew = proyecto.getFinanciamientoCollection();
            List<String> illegalOrphanMessages = null;
            for (Avance avanceCollectionOldAvance : avanceCollectionOld) {
                if (!avanceCollectionNew.contains(avanceCollectionOldAvance)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Avance " + avanceCollectionOldAvance + " since its idProyecto field is not nullable.");
                }
            }
            for (Financiamiento financiamientoCollectionOldFinanciamiento : financiamientoCollectionOld) {
                if (!financiamientoCollectionNew.contains(financiamientoCollectionOldFinanciamiento)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Financiamiento " + financiamientoCollectionOldFinanciamiento + " since its idProyecto field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            if (idInvestigadorNew != null) {
                idInvestigadorNew = em.getReference(idInvestigadorNew.getClass(), idInvestigadorNew.getIdInvestigador());
                proyecto.setIdInvestigador(idInvestigadorNew);
            }
            Collection<Investigador> attachedInvestigadorCollectionNew = new ArrayList<Investigador>();
            for (Investigador investigadorCollectionNewInvestigadorToAttach : investigadorCollectionNew) {
                investigadorCollectionNewInvestigadorToAttach = em.getReference(investigadorCollectionNewInvestigadorToAttach.getClass(), investigadorCollectionNewInvestigadorToAttach.getIdInvestigador());
                attachedInvestigadorCollectionNew.add(investigadorCollectionNewInvestigadorToAttach);
            }
            investigadorCollectionNew = attachedInvestigadorCollectionNew;
            proyecto.setInvestigadorCollection(investigadorCollectionNew);
            Collection<Avance> attachedAvanceCollectionNew = new ArrayList<Avance>();
            for (Avance avanceCollectionNewAvanceToAttach : avanceCollectionNew) {
                avanceCollectionNewAvanceToAttach = em.getReference(avanceCollectionNewAvanceToAttach.getClass(), avanceCollectionNewAvanceToAttach.getIdAvance());
                attachedAvanceCollectionNew.add(avanceCollectionNewAvanceToAttach);
            }
            avanceCollectionNew = attachedAvanceCollectionNew;
            proyecto.setAvanceCollection(avanceCollectionNew);
            Collection<Financiamiento> attachedFinanciamientoCollectionNew = new ArrayList<Financiamiento>();
            for (Financiamiento financiamientoCollectionNewFinanciamientoToAttach : financiamientoCollectionNew) {
                financiamientoCollectionNewFinanciamientoToAttach = em.getReference(financiamientoCollectionNewFinanciamientoToAttach.getClass(), financiamientoCollectionNewFinanciamientoToAttach.getIdFinanciamiento());
                attachedFinanciamientoCollectionNew.add(financiamientoCollectionNewFinanciamientoToAttach);
            }
            financiamientoCollectionNew = attachedFinanciamientoCollectionNew;
            proyecto.setFinanciamientoCollection(financiamientoCollectionNew);
            proyecto = em.merge(proyecto);
            if (idInvestigadorOld != null && !idInvestigadorOld.equals(idInvestigadorNew)) {
                //idInvestigadorOld.getProyectoCollection().remove(proyecto);
                //idInvestigadorOld = em.merge(idInvestigadorOld);
            }
            if (idInvestigadorNew != null && !idInvestigadorNew.equals(idInvestigadorOld)) {
                //idInvestigadorNew.getProyectoCollection().add(proyecto);
                //idInvestigadorNew = em.merge(idInvestigadorNew);
            }
            for (Investigador investigadorCollectionOldInvestigador : investigadorCollectionOld) {
                if (!investigadorCollectionNew.contains(investigadorCollectionOldInvestigador)) {
                    investigadorCollectionOldInvestigador.getProyectoCollection().remove(proyecto);
                    investigadorCollectionOldInvestigador = em.merge(investigadorCollectionOldInvestigador);
                }
            }
            for (Investigador investigadorCollectionNewInvestigador : investigadorCollectionNew) {
                if (!investigadorCollectionOld.contains(investigadorCollectionNewInvestigador)) {
                    investigadorCollectionNewInvestigador.getProyectoCollection().add(proyecto);
                    investigadorCollectionNewInvestigador = em.merge(investigadorCollectionNewInvestigador);
                }
            }
            for (Avance avanceCollectionNewAvance : avanceCollectionNew) {
                if (!avanceCollectionOld.contains(avanceCollectionNewAvance)) {
                    Proyecto oldIdProyectoOfAvanceCollectionNewAvance = avanceCollectionNewAvance.getIdProyecto();
                    avanceCollectionNewAvance.setIdProyecto(proyecto);
                    avanceCollectionNewAvance = em.merge(avanceCollectionNewAvance);
                    if (oldIdProyectoOfAvanceCollectionNewAvance != null && !oldIdProyectoOfAvanceCollectionNewAvance.equals(proyecto)) {
                        oldIdProyectoOfAvanceCollectionNewAvance.getAvanceCollection().remove(avanceCollectionNewAvance);
                        oldIdProyectoOfAvanceCollectionNewAvance = em.merge(oldIdProyectoOfAvanceCollectionNewAvance);
                    }
                }
            }
            for (Financiamiento financiamientoCollectionNewFinanciamiento : financiamientoCollectionNew) {
                if (!financiamientoCollectionOld.contains(financiamientoCollectionNewFinanciamiento)) {
                    Proyecto oldIdProyectoOfFinanciamientoCollectionNewFinanciamiento = financiamientoCollectionNewFinanciamiento.getIdProyecto();
                    financiamientoCollectionNewFinanciamiento.setIdProyecto(proyecto);
                    financiamientoCollectionNewFinanciamiento = em.merge(financiamientoCollectionNewFinanciamiento);
                    if (oldIdProyectoOfFinanciamientoCollectionNewFinanciamiento != null && !oldIdProyectoOfFinanciamientoCollectionNewFinanciamiento.equals(proyecto)) {
                        oldIdProyectoOfFinanciamientoCollectionNewFinanciamiento.getFinanciamientoCollection().remove(financiamientoCollectionNewFinanciamiento);
                        oldIdProyectoOfFinanciamientoCollectionNewFinanciamiento = em.merge(oldIdProyectoOfFinanciamientoCollectionNewFinanciamiento);
                    }
                }
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Integer id = proyecto.getIdProyecto();
                if (findProyecto(id) == null) {
                    throw new NonexistentEntityException("The proyecto with id " + id + " no longer exists.");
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
            Proyecto proyecto;
            try {
                proyecto = em.getReference(Proyecto.class, id);
                proyecto.getIdProyecto();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The proyecto with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<Avance> avanceCollectionOrphanCheck = proyecto.getAvanceCollection();
            for (Avance avanceCollectionOrphanCheckAvance : avanceCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Proyecto (" + proyecto + ") cannot be destroyed since the Avance " + avanceCollectionOrphanCheckAvance + " in its avanceCollection field has a non-nullable idProyecto field.");
            }
            Collection<Financiamiento> financiamientoCollectionOrphanCheck = proyecto.getFinanciamientoCollection();
            for (Financiamiento financiamientoCollectionOrphanCheckFinanciamiento : financiamientoCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Proyecto (" + proyecto + ") cannot be destroyed since the Financiamiento " + financiamientoCollectionOrphanCheckFinanciamiento + " in its financiamientoCollection field has a non-nullable idProyecto field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            Investigador idInvestigador = proyecto.getIdInvestigador();
            if (idInvestigador != null) {
                //idInvestigador.getProyectoCollection().remove(proyecto);
                //idInvestigador = em.merge(idInvestigador);
            }
            Collection<Investigador> investigadorCollection = proyecto.getInvestigadorCollection();
            for (Investigador investigadorCollectionInvestigador : investigadorCollection) {
                investigadorCollectionInvestigador.getProyectoCollection().remove(proyecto);
                investigadorCollectionInvestigador = em.merge(investigadorCollectionInvestigador);
            }
            em.remove(proyecto);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Proyecto> findProyectoEntities() {
        return findProyectoEntities(true, -1, -1);
    }

    public List<Proyecto> findProyectoEntities(int maxResults, int firstResult) {
        return findProyectoEntities(false, maxResults, firstResult);
    }

    private List<Proyecto> findProyectoEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Proyecto.class));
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

    public Proyecto findProyecto(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Proyecto.class, id);
        } finally {
            em.close();
        }
    }

    public int getProyectoCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Proyecto> rt = cq.from(Proyecto.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
