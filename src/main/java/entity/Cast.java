/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import java.io.Serializable;
import java.util.List;
import javax.json.bind.annotation.JsonbTransient;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 *
 * @author jeshanpatel1510
 */
@Entity
@Table(name = "cast", catalog = "project", schema = "")
@NamedQueries({
    @NamedQuery(name = "Cast.findAll", query = "SELECT c FROM Cast c"),
    @NamedQuery(name = "Cast.findByCastId", query = "SELECT c FROM Cast c WHERE c.castId = :castId"),
    @NamedQuery(name = "Cast.findByCastname", query = "SELECT c FROM Cast c WHERE c.castname = :castname")})
public class Cast implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "cast_id")
    private Integer castId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "castname")
    private String castname;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "castid")
    @JsonbTransient()
    private List<AnimeCast> animeCastList;

    public Cast() {
    }

    public Cast(Integer castId) {
        this.castId = castId;
    }

    public Cast(Integer castId, String castname) {
        this.castId = castId;
        this.castname = castname;
    }

    public Integer getCastId() {
        return castId;
    }

    public void setCastId(Integer castId) {
        this.castId = castId;
    }

    public String getCastname() {
        return castname;
    }

    public void setCastname(String castname) {
        this.castname = castname;
    }

    public List<AnimeCast> getAnimeCastList() {
        return animeCastList;
    }

    public void setAnimeCastList(List<AnimeCast> animeCastList) {
        this.animeCastList = animeCastList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (castId != null ? castId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Cast)) {
            return false;
        }
        Cast other = (Cast) object;
        if ((this.castId == null && other.castId != null) || (this.castId != null && !this.castId.equals(other.castId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entity.Cast[ castId=" + castId + " ]";
    }
    
}
