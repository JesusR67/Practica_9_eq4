/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.io.Serializable;
import java.util.Collection;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;

/**
 *
 * @author Kille
 */
@Entity
@Table(name = "investigador")
@NamedQueries({
    @NamedQuery(name = "Investigador.findAll", query = "SELECT i FROM Investigador i"),
    @NamedQuery(name = "Investigador.findByIdInvestigador", query = "SELECT i FROM Investigador i WHERE i.idInvestigador = :idInvestigador"),
    @NamedQuery(name = "Investigador.findByNombre", query = "SELECT i FROM Investigador i WHERE i.nombre = :nombre"),
    @NamedQuery(name = "Investigador.findByApellidos", query = "SELECT i FROM Investigador i WHERE i.apellidos = :apellidos"),
    @NamedQuery(name = "Investigador.findByCedula", query = "SELECT i FROM Investigador i WHERE i.cedula = :cedula"),
    @NamedQuery(name = "Investigador.findByGradoEstudio", query = "SELECT i FROM Investigador i WHERE i.gradoEstudio = :gradoEstudio"),
    @NamedQuery(name = "Investigador.findByAreaEstudio", query = "SELECT i FROM Investigador i WHERE i.areaEstudio = :areaEstudio"),
    @NamedQuery(name = "Investigador.findByLineaInvestigacion", query = "SELECT i FROM Investigador i WHERE i.lineaInvestigacion = :lineaInvestigacion"),
    @NamedQuery(name = "Investigador.findByRfc", query = "SELECT i FROM Investigador i WHERE i.rfc = :rfc"),
    @NamedQuery(name = "Investigador.findByTelefono", query = "SELECT i FROM Investigador i WHERE i.telefono = :telefono"),
    @NamedQuery(name = "Investigador.findByDireccion", query = "SELECT i FROM Investigador i WHERE i.direccion = :direccion")})
public class Investigador implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_investigador")
    private Integer idInvestigador;
    @Basic(optional = false)
    @Column(name = "nombre")
    private String nombre;
    @Basic(optional = false)
    @Column(name = "apellidos")
    private String apellidos;
    @Basic(optional = false)
    @Column(name = "cedula")
    private String cedula;
    @Column(name = "grado_estudio")
    private String gradoEstudio;
    @Column(name = "area_estudio")
    private String areaEstudio;
    @Column(name = "linea_investigacion")
    private String lineaInvestigacion;
    @Basic(optional = false)
    @Column(name = "rfc")
    private String rfc;
    @Basic(optional = false)
    @Column(name = "telefono")
    private String telefono;
    @Column(name = "direccion")
    private String direccion;
    @JoinTable(name = "proyecto_auxiliar", joinColumns = {
        @JoinColumn(name = "id_investigador", referencedColumnName = "id_investigador")}, inverseJoinColumns = {
        @JoinColumn(name = "id_proyecto", referencedColumnName = "id_proyecto")})
    @ManyToMany
    private Collection<Proyecto> proyectoCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idInvestigador")
    private Collection<Proyecto> proyectoCollection1;

    public Investigador() {
    }

    public Investigador(Integer idInvestigador) {
        this.idInvestigador = idInvestigador;
    }

    public Investigador(Integer idInvestigador, String nombre, String apellidos, String cedula, String rfc, String telefono) {
        this.idInvestigador = idInvestigador;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.cedula = cedula;
        this.rfc = rfc;
        this.telefono = telefono;
    }

    public Integer getIdInvestigador() {
        return idInvestigador;
    }

    public void setIdInvestigador(Integer idInvestigador) {
        this.idInvestigador = idInvestigador;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getGradoEstudio() {
        return gradoEstudio;
    }

    public void setGradoEstudio(String gradoEstudio) {
        this.gradoEstudio = gradoEstudio;
    }

    public String getAreaEstudio() {
        return areaEstudio;
    }

    public void setAreaEstudio(String areaEstudio) {
        this.areaEstudio = areaEstudio;
    }

    public String getLineaInvestigacion() {
        return lineaInvestigacion;
    }

    public void setLineaInvestigacion(String lineaInvestigacion) {
        this.lineaInvestigacion = lineaInvestigacion;
    }

    public String getRfc() {
        return rfc;
    }

    public void setRfc(String rfc) {
        this.rfc = rfc;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Collection<Proyecto> getProyectoCollection() {
        return proyectoCollection;
    }

    public void setProyectoCollection(Collection<Proyecto> proyectoCollection) {
        this.proyectoCollection = proyectoCollection;
    }

    public Collection<Proyecto> getProyectoCollection1() {
        return proyectoCollection1;
    }

    public void setProyectoCollection1(Collection<Proyecto> proyectoCollection1) {
        this.proyectoCollection1 = proyectoCollection1;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idInvestigador != null ? idInvestigador.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Investigador)) {
            return false;
        }
        Investigador other = (Investigador) object;
        if ((this.idInvestigador == null && other.idInvestigador != null) || (this.idInvestigador != null && !this.idInvestigador.equals(other.idInvestigador))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "modelo.Investigador[ idInvestigador=" + idInvestigador + " ]";
    }
    
}
