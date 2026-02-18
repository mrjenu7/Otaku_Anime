/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.json.bind.annotation.JsonbTransient;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 *
 * @author jeshanpatel1510
 */
@Entity
@Table(name = "anime", catalog = "project", schema = "")
@NamedQueries({
    @NamedQuery(name = "Anime.findAll", query = "SELECT a FROM Anime a"),
    @NamedQuery(name = "Anime.findByAnimeid", query = "SELECT a FROM Anime a WHERE a.animeid = :animeid"),
    @NamedQuery(name = "Anime.findByTitle", query = "SELECT a FROM Anime a WHERE a.title = :title"),
    @NamedQuery(name = "Anime.findByReleaseDate", query = "SELECT a FROM Anime a WHERE a.releaseDate = :releaseDate"),
    @NamedQuery(name = "Anime.findByEpisodes", query = "SELECT a FROM Anime a WHERE a.episodes = :episodes"),
    @NamedQuery(name = "Anime.findByPoster", query = "SELECT a FROM Anime a WHERE a.poster = :poster"),
    @NamedQuery(name = "Anime.findByTrailer", query = "SELECT a FROM Anime a WHERE a.trailer = :trailer")})
public class Anime implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "animeid")
    private Integer animeid;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "title")
    private String title;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Size(min = 1, max = 65535)
    @Column(name = "description")
    private String description;
    @Basic(optional = false)
    @NotNull
    @Column(name = "release_date")
    @Temporal(TemporalType.DATE)
    private Date releaseDate;
    @Basic(optional = false)
    @NotNull
    @Column(name = "episodes")
    private int episodes;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "poster")
    private String poster;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "trailer")
    private String trailer;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Size(min = 1, max = 65535)
    @Column(name = "keywords")
    private String keywords;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "animeid")
    @JsonbTransient()
    private List<Review> reviewList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "animeid")
    @JsonbTransient()
    private List<AnimeCast> animeCastList;
    @JoinColumn(name = "catid", referencedColumnName = "catid")
    @ManyToOne(optional = false)
    private Category catid;

    public Anime() {
    }

    public Anime(Integer animeid) {
        this.animeid = animeid;
    }

    public Anime(Integer animeid, String title, String description, Date releaseDate, int episodes, String poster, String trailer, String keywords) {
        this.animeid = animeid;
        this.title = title;
        this.description = description;
        this.releaseDate = releaseDate;
        this.episodes = episodes;
        this.poster = poster;
        this.trailer = trailer;
        this.keywords = keywords;
    }

    public Integer getAnimeid() {
        return animeid;
    }

    public void setAnimeid(Integer animeid) {
        this.animeid = animeid;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(Date releaseDate) {
        this.releaseDate = releaseDate;
    }

    public int getEpisodes() {
        return episodes;
    }

    public void setEpisodes(int episodes) {
        this.episodes = episodes;
    }

    public String getPoster() {
        return poster;
    }

    public void setPoster(String poster) {
        this.poster = poster;
    }

    public String getTrailer() {
        return trailer;
    }

    public void setTrailer(String trailer) {
        this.trailer = trailer;
    }

    public String getKeywords() {
        return keywords;
    }

    public void setKeywords(String keywords) {
        this.keywords = keywords;
    }

    public List<Review> getReviewList() {
        return reviewList;
    }

    public void setReviewList(List<Review> reviewList) {
        this.reviewList = reviewList;
    }

    public List<AnimeCast> getAnimeCastList() {
        return animeCastList;
    }

    public void setAnimeCastList(List<AnimeCast> animeCastList) {
        this.animeCastList = animeCastList;
    }

    public Category getCatid() {
        return catid;
    }

    public void setCatid(Category catid) {
        this.catid = catid;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (animeid != null ? animeid.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Anime)) {
            return false;
        }
        Anime other = (Anime) object;
        if ((this.animeid == null && other.animeid != null) || (this.animeid != null && !this.animeid.equals(other.animeid))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entity.Anime[ animeid=" + animeid + " ]";
    }
    
}
