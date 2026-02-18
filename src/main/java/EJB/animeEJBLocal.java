/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB30/SessionLocal.java to edit this template
 */
package EJB;

import entity.*;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author jeshanpatel1510
 */
@Local
public interface animeEJBLocal {
    
    public void Register(Role role);
    public User Login(String username, String password);
    List<User> getUsers();
    
    List<Category> getAllCategories();
    void addCategory(Category cat);
    void editCategory(Category cat);
    void removeCategory(int catid);
    Category getCategory(int id);
    
    List<Anime> getAllAnimes();
    void addAnime(Anime anime);
    void editAnime(Anime anime);
    void removeAnime(int aid);
    Anime getAnimeById(int id);
    List<Anime> getAnime(Anime anime);
    
    List<AnimeCast> getAnimeCasts(int animeid);
    void editAnimeCast(List<AnimeCast> cast);
    void removeAnimeCast(int cid);
    
    List<Cast> getAllCasts();
    void addCast(Cast cast);
    void editCast(Cast cast);
    void removeCast(int castid);
    Cast getCast(int id);
    
    List<Review> getReviews();
    List<Review> getAnimeReviews(int animeid);
    void giveReview(Review review);
}
