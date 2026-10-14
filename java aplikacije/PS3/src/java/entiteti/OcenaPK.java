/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entiteti;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Embeddable;
import javax.validation.constraints.NotNull;

/**
 *
 * @author milic
 */
@Embeddable
public class OcenaPK implements Serializable {

    @Basic(optional = false)
    @NotNull
    @Column(name = "idKor")
    private int idKor;
    @Basic(optional = false)
    @NotNull
    @Column(name = "idSni")
    private int idSni;

    public OcenaPK() {
    }

    public OcenaPK(int idKor, int idSni) {
        this.idKor = idKor;
        this.idSni = idSni;
    }

    public int getIdKor() {
        return idKor;
    }

    public void setIdKor(int idKor) {
        this.idKor = idKor;
    }

    public int getIdSni() {
        return idSni;
    }

    public void setIdSni(int idSni) {
        this.idSni = idSni;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) idKor;
        hash += (int) idSni;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof OcenaPK)) {
            return false;
        }
        OcenaPK other = (OcenaPK) object;
        if (this.idKor != other.idKor) {
            return false;
        }
        if (this.idSni != other.idSni) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entiteti.OcenaPK[ idKor=" + idKor + ", idSni=" + idSni + " ]";
    }
    
}
