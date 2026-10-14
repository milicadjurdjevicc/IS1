/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entiteti;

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
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author milic
 */
@Entity
@Table(name = "slusanje")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Slusanje.findAll", query = "SELECT s FROM Slusanje s"),
    @NamedQuery(name = "Slusanje.findById", query = "SELECT s FROM Slusanje s WHERE s.id = :id"),
    @NamedQuery(name = "Slusanje.findByDatumVremePocetka", query = "SELECT s FROM Slusanje s WHERE s.datumVremePocetka = :datumVremePocetka"),
    @NamedQuery(name = "Slusanje.findByPrviOdslusaniSekund", query = "SELECT s FROM Slusanje s WHERE s.prviOdslusaniSekund = :prviOdslusaniSekund"),
    @NamedQuery(name = "Slusanje.findByZadnjiOdslusaniSekund", query = "SELECT s FROM Slusanje s WHERE s.zadnjiOdslusaniSekund = :zadnjiOdslusaniSekund")})
public class Slusanje implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "datumVremePocetka")
    @Temporal(TemporalType.TIMESTAMP)
    private Date datumVremePocetka;
    @Basic(optional = false)
    @NotNull
    @Column(name = "prviOdslusaniSekund")
    private int prviOdslusaniSekund;
    @Basic(optional = false)
    @NotNull
    @Column(name = "zadnjiOdslusaniSekund")
    private int zadnjiOdslusaniSekund;
    @JoinColumn(name = "idSni", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Audiosnimak idSni;
    @JoinColumn(name = "idKor", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Korisnik idKor;

    public Slusanje() {
    }

    public Slusanje(Integer id) {
        this.id = id;
    }

    public Slusanje(Integer id, Date datumVremePocetka, int prviOdslusaniSekund, int zadnjiOdslusaniSekund) {
        this.id = id;
        this.datumVremePocetka = datumVremePocetka;
        this.prviOdslusaniSekund = prviOdslusaniSekund;
        this.zadnjiOdslusaniSekund = zadnjiOdslusaniSekund;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Date getDatumVremePocetka() {
        return datumVremePocetka;
    }

    public void setDatumVremePocetka(Date datumVremePocetka) {
        this.datumVremePocetka = datumVremePocetka;
    }

    public int getPrviOdslusaniSekund() {
        return prviOdslusaniSekund;
    }

    public void setPrviOdslusaniSekund(int prviOdslusaniSekund) {
        this.prviOdslusaniSekund = prviOdslusaniSekund;
    }

    public int getZadnjiOdslusaniSekund() {
        return zadnjiOdslusaniSekund;
    }

    public void setZadnjiOdslusaniSekund(int zadnjiOdslusaniSekund) {
        this.zadnjiOdslusaniSekund = zadnjiOdslusaniSekund;
    }

    public Audiosnimak getIdSni() {
        return idSni;
    }

    public void setIdSni(Audiosnimak idSni) {
        this.idSni = idSni;
    }

    public Korisnik getIdKor() {
        return idKor;
    }

    public void setIdKor(Korisnik idKor) {
        this.idKor = idKor;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Slusanje)) {
            return false;
        }
        Slusanje other = (Slusanje) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entiteti.Slusanje[ id=" + id + " ]";
    }
    
}
