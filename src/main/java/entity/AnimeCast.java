/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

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
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 *
 * @author jeshanpatel1510
 */
@Entity
@Table(name = "anime_cast", catalog = "project", schema = "")
@NamedQueries({
    @NamedQuery(name = "AnimeCast.findAll", query = "SELECT a FROM AnimeCast a"),
    @NamedQuery(name = "AnimeCast.findByMasterid", query = "SELECT a FROM AnimeCast a WHERE a.masterid = :masterid"),
    @NamedQuery(name = "AnimeCast.findByRole", query = "SELECT a FROM AnimeCast a WHERE a.role = :role")})
public class AnimeCast implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "masterid")
    private Integer masterid;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "role")
    private String role;
    @JoinColumn(name = "castid", referencedColumnName = "cast_id")
    @ManyToOne(optional = false)
    private Cast castid;
    @JoinColumn(name = "animeid", referencedColumnName = "animeid")
    @ManyToOne(optional = false)
    private Anime animeid;

    public AnimeCast() {
    }

    public AnimeCast(Integer masterid) {
        this.masterid = masterid;
    }

    public AnimeCast(Integer masterid, String role) {
        this.masterid = masterid;
        this.role = role;
    }

    public Integer getMasterid() {
        return masterid;
    }

    public void setMasterid(Integer masterid) {
        this.masterid = masterid;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Cast getCastid() {
        return castid;
    }

    public void setCastid(Cast castid) {
        this.castid = castid;
    }

    public Anime getAnimeid() {
        return animeid;
    }

    public void setAnimeid(Anime animeid) {
        this.animeid = animeid;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (masterid != null ? masterid.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AnimeCast)) {
            return false;
        }
        AnimeCast other = (AnimeCast) object;
        if ((this.masterid == null && other.masterid != null) || (this.masterid != null && !this.masterid.equals(other.masterid))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entity.AnimeCast[ masterid=" + masterid + " ]";
    }
    
}
