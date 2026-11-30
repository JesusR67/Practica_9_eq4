/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.io.Serializable;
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

/**
 *
 * @author Kille
 */
@Entity
@Table(name = "financiamiento")
@NamedQueries({
    @NamedQuery(name = "Financiamiento.findAll", query = "SELECT f FROM Financiamiento f"),
    @NamedQuery(name = "Financiamiento.findByIdFinanciamiento", query = "SELECT f FROM Financiamiento f WHERE f.idFinanciamiento = :idFinanciamiento"),
    @NamedQuery(name = "Financiamiento.findByOrganismo", query = "SELECT f FROM Financiamiento f WHERE f.organismo = :organismo"),
    @NamedQuery(name = "Financiamiento.findByMonto", query = "SELECT f FROM Financiamiento f WHERE f.monto = :monto"),
    @NamedQuery(name = "Financiamiento.findByRazon", query = "SELECT f FROM Financiamiento f WHERE f.razon = :razon")})
public class Financiamiento implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_financiamiento")
    private Integer idFinanciamiento;
    @Basic(optional = false)
    @Column(name = "organismo")
    private String organismo;
    @Basic(optional = false)
    @Column(name = "monto")
    private double monto;
    @Column(name = "razon")
    private String razon;
    @JoinColumn(name = "id_proyecto", referencedColumnName = "id_proyecto")
    @ManyToOne(optional = false)
    private Proyecto idProyecto;

    public Financiamiento() {
    }

    public Financiamiento(Integer idFinanciamiento) {
        this.idFinanciamiento = idFinanciamiento;
    }

    public Financiamiento(Integer idFinanciamiento, String organismo, double monto) {
        this.idFinanciamiento = idFinanciamiento;
        this.organismo = organismo;
        this.monto = monto;
    }

    public Integer getIdFinanciamiento() {
        return idFinanciamiento;
    }

    public void setIdFinanciamiento(Integer idFinanciamiento) {
        this.idFinanciamiento = idFinanciamiento;
    }

    public String getOrganismo() {
        return organismo;
    }

    public void setOrganismo(String organismo) {
        this.organismo = organismo;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public String getRazon() {
        return razon;
    }

    public void setRazon(String razon) {
        this.razon = razon;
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
        hash += (idFinanciamiento != null ? idFinanciamiento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Financiamiento)) {
            return false;
        }
        Financiamiento other = (Financiamiento) object;
        if ((this.idFinanciamiento == null && other.idFinanciamiento != null) || (this.idFinanciamiento != null && !this.idFinanciamiento.equals(other.idFinanciamiento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "modelo.Financiamiento[ idFinanciamiento=" + idFinanciamiento + " ]";
    }
    
}
