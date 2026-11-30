/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 *
 * @author Kille
 */
@Entity
@Table(name = "avance")
@NamedQueries({
    @NamedQuery(name = "Avance.findAll", query = "SELECT a FROM Avance a"),
    @NamedQuery(name = "Avance.findByIdAvance", query = "SELECT a FROM Avance a WHERE a.idAvance = :idAvance"),
    @NamedQuery(name = "Avance.findByFechaEntrega", query = "SELECT a FROM Avance a WHERE a.fechaEntrega = :fechaEntrega"),
    @NamedQuery(name = "Avance.findByObservaciones", query = "SELECT a FROM Avance a WHERE a.observaciones = :observaciones"),
    @NamedQuery(name = "Avance.findByPorcentaje", query = "SELECT a FROM Avance a WHERE a.porcentaje = :porcentaje")})
public class Avance implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_avance")
    private Integer idAvance;
    @Basic(optional = false)
    @Column(name = "fecha_entrega")
    @Temporal(TemporalType.DATE)
    private Date fechaEntrega;
    @Column(name = "observaciones")
    private String observaciones;
    @Basic(optional = false)
    @Column(name = "porcentaje")
    private int porcentaje;
    @JoinColumn(name = "id_proyecto", referencedColumnName = "id_proyecto")
    @ManyToOne(optional = false)
    private Proyecto idProyecto;

    public Avance() {
    }

    public Avance(Integer idAvance) {
        this.idAvance = idAvance;
    }

    public Avance(Integer idAvance, Date fechaEntrega, int porcentaje) {
        this.idAvance = idAvance;
        this.fechaEntrega = fechaEntrega;
        this.porcentaje = porcentaje;
    }

    public Integer getIdAvance() {
        return idAvance;
    }

    public void setIdAvance(Integer idAvance) {
        this.idAvance = idAvance;
    }

    public Date getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(Date fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public int getPorcentaje() {
        return porcentaje;
    }

    public void setPorcentaje(int porcentaje) {
        this.porcentaje = porcentaje;
    }

    public Proyecto getIdProyecto() {
        return idProyecto;
    }

    public void setIdProyecto(Proyecto idProyecto) {
        this.idProyecto = idProyecto;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idAvance != null ? idAvance.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Avance)) {
            return false;
        }
        Avance other = (Avance) object;
        if ((this.idAvance == null && other.idAvance != null) || (this.idAvance != null && !this.idAvance.equals(other.idAvance))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "modelo.Avance[ idAvance=" + idAvance + " ]";
    }
    
}
