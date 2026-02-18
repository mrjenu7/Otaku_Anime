/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB30/StatelessEjbClass.java to edit this template
 */
package EJB;

import entity.Anime;
import entity.AnimeCast;
import entity.Cast;
import entity.Category;
import entity.Review;
import entity.Role;
import entity.User;
import java.util.List;
import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

/**
 *
 * @author jeshanpatel1510
 */
@Stateless
public class animeEJB implements animeEJBLocal {
    @PersistenceContext(unitName = "my_persistence_unit")
    EntityManager em;

    @Override
    public List<Category> getAllCategories() {
        return em.createNamedQuery("Category.findAll").getResultList();
    }

    @Override
    public void addCategory(Category cat) {
        em.persist(cat);
    }

    @Override
    public void editCategory(Category cat) {
        System.out.println("Category id : "+cat.getCatid());
        System.out.println("Category : "+cat.getCatname());
        em.merge(cat);
    }

    @Override
    public void removeCategory(int catid) {
        Category cat = em.find(Category.class, catid);
        em.remove(cat);
    }

    @Override
    public List<Anime> getAllAnimes() {
        return em.createNamedQuery("Anime.findAll").getResultList();
    }

    @Override
    public void addAnime(Anime anime) {
        Category cat = em.find(Category.class, anime.getCatid().getCatid());
        cat.getAnimeList().add(anime);
        
        em.merge(cat);
        em.persist(anime);
       
//        for(AnimeCast cast: anime.getAnimeCastList()){
//            em.persist(cast);
//        }
    }

    @Override
    public void editAnime(Anime anime) {
        Category cat = em.find(Category.class, anime.getCatid().getCatid());
        cat.getAnimeList().remove(anime);
        cat.getAnimeList().add(anime);
        
        em.merge(anime);
        em.merge(cat);
    }

    @Override
    public void removeAnime(int aid) {
        Anime anime = em.find(Anime.class, aid);
        Category cat = em.find(Category.class, anime.getCatid().getCatid());
        cat.getAnimeList().remove(anime);
        em.merge(cat);
        em.remove(anime);
    }

    @Override
    public List<Anime> getAnime(Anime anime) {
        return em.createQuery("SELECT a FROM Anime a WHERE a.title LIKE '%:title%' OR a.keywords 'LIKE %:key%'", Anime.class)
                .setParameter("title", anime.getTitle())
                .setParameter("key", anime.getKeywords()).getResultList();
    }

    @Override
    public List<AnimeCast> getAnimeCasts(int animeid) {
        return em.createQuery("SELECT c FROM AnimeCast c WHERE c.animeid.animeid = :aid", AnimeCast.class)
                .setParameter("aid", animeid).getResultList();
    }

    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method")

    @Override
    public void Register(Role role) {
        em.persist(role.getUserid());
        
        User user = (User) em.createNamedQuery("User.findByUsername").setParameter("usernme", role.getUserid().getUsername());
        
        role.setUserid(user);
        role.setRole("User");
        user.getRoleList().add(role);
        
        em.merge(user);
        em.persist(role);
    }

    @Override
    public User Login(String username, String password) {
        return em.createQuery("SELECT u FROM User u WHERE u.username = :username AND u.password = :password", User.class)
                .setParameter("username", username)
                .setParameter("password", password).getSingleResult();
    }

    @Override
    public void editAnimeCast(List<AnimeCast> cast) {
        Anime anime = (Anime) em.find(Anime.class, cast.get(0).getAnimeid().getAnimeid());
        Cast cst = (Cast) em.find(Cast.class, cast.get(0).getCastid().getCastId());
        
        anime.getAnimeCastList().removeAll(anime.getAnimeCastList());
        anime.getAnimeCastList().addAll(cast);
        
        cst.getAnimeCastList().removeAll(cst.getAnimeCastList());
        cst.getAnimeCastList().addAll(cast);
        
        em.merge(anime);
        em.merge(cst);
        for(AnimeCast ac: cast){
            em.merge(ac);
        }
    }

    @Override
    public void removeAnimeCast(int cid) {
        AnimeCast cast = (AnimeCast) em.find(AnimeCast.class, cid);
        
        Anime anime = (Anime) em.find(Anime.class, cast.getAnimeid().getAnimeid());
        anime.getAnimeCastList().removeAll(anime.getAnimeCastList());
        
        Cast cst = (Cast) em.find(Cast.class, cast.getCastid().getCastId());        
        cst.getAnimeCastList().removeAll(cst.getAnimeCastList());
        
        em.merge(cst);
        em.merge(anime);        
        em.remove(cast);
    }

    @Override
    public List<Cast> getAllCasts() {
        return em.createNamedQuery("Cast.findAll").getResultList();
    }

    @Override
    public void addCast(Cast cast) {
        em.persist(cast);
    }

    @Override
    public void editCast(Cast cast) {
        System.out.println("id : "+cast.getCastId());
        em.merge(cast);
    }

    @Override
    public void removeCast(int castid) {
        Cast cast = em.find(Cast.class, castid);
        em.remove(cast);
    }

    @Override
    public List<Review> getAnimeReviews(int animeid) {
        return em.createQuery("SELECT r FROM Review r WHERE r.animeid.animeid = :aid").setParameter("aid", animeid).getResultList();
    }

    @Override
    public void giveReview(Review review) {
        User user = (User) em.createNamedQuery("User.findByUsername").setParameter("username", review.getUserid().getUsername()).getSingleResult();
        review.setUserid(user);
        Anime anime = review.getAnimeid();
        anime.getReviewList().add(review);
        
        em.merge(anime);
        em.persist(review);
    }

    @Override
    public Category getCategory(int id) {
        return (Category) em.find(Category.class, id);
    }

    @Override
    public Anime getAnimeById(int id) {
        return (Anime) em.find(Anime.class, id);
    }

    @Override
    public Cast getCast(int id) {
        return (Cast) em.find(Cast.class, id);
    }

    @Override
    public List<User> getUsers() {
        return em.createNamedQuery("User.findAll").getResultList();
    }

    @Override
    public List<Review> getReviews() {
        return em.createNamedQuery("Review.findAll").getResultList();
    }
}
