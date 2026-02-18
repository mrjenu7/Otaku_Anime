/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSF/JSFManagedBean.java to edit this template
 */
package CDI;

import Client.AnimeClient;
import entity.Anime;
import entity.Review;
import entity.User;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Named;
import javax.enterprise.context.RequestScoped;
import javax.ws.rs.core.GenericType;
import javax.ws.rs.core.Response;
import record.keepRecord;

/**
 *
 * @author jeshanpatel1510
 */
@Named(value = "reviewCDI")
@RequestScoped
public class ReviewCDI {
    
    AnimeClient client;
    Response rs;
    
    List<Review> reviews;
    GenericType<List<Review>> greviews;
    String review;
    Anime anime;
    User user;
    
    /**
     * Creates a new instance of ReviewCDI
     */
    public ReviewCDI() {
        client = new AnimeClient();
        reviews = new ArrayList<>();
        greviews = new GenericType<List<Review>>(){};
        anime = new Anime();
        user = new User();
    }    

    public List<Review> getReviews() {
        rs = client.getAllReviews(Response.class);
        reviews = rs.readEntity(greviews);
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    public String getReview() {
        return review;
    }

    public void setReview(String review) {
        this.review = review;
    }

    public Anime getAnime() {
        return anime;
    }

    public void setAnime(Anime anime) {
        this.anime = anime;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
    
    
    
    public void postReview(String aid){
        rs = client.getAnime(Response.class, aid);
        anime = rs.readEntity(Anime.class);

        rs = client.Login(Response.class, keepRecord.getUsername(), keepRecord.getPassword());
        user = rs.readEntity(User.class);

        System.out.println("user : "+user.getUsername());
        Review r = new Review();
        
        r.setAnimeid(anime);
        r.setComment(review);
        r.setUserid(user);
        client.giveReview(r);
    }
}
