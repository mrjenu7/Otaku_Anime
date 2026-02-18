/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSF/JSFManagedBean.java to edit this template
 */
package CDI;

import Client.AnimeClient;
import entity.Anime;
import entity.Category;
import entity.Review;
import entity.User;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Named;
import javax.enterprise.context.RequestScoped;
import javax.faces.context.FacesContext;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.core.GenericType;
import javax.ws.rs.core.Response;
import record.keepRecord;

/**
 *
 * @author jeshanpatel1510
 */
@Named(value = "animeCDI")
@RequestScoped
public class AnimeCDI {
    AnimeClient client;
    Response rs;
    
    List<Anime> animes;
    GenericType<List<Anime>> ganimes;
    
    Anime anime;
    User user;
    String catid, review;   
    List<Category> categories;
    GenericType<List<Category>> gcategories;
        
    /**
     * Creates a new instance of AnimeCDI
     */
    public AnimeCDI() {
        client = new AnimeClient();
        animes = new ArrayList<>();
        ganimes = new GenericType<List<Anime>>(){};
        categories = new ArrayList<>();
        gcategories = new GenericType<List<Category>>(){};
        anime = new Anime();
        user = new User();
    }

    public List<Anime> getAnimes() {
        rs = client.getAllAnimes(Response.class);
        animes = rs.readEntity(ganimes);
        System.out.println(animes);
        return animes;
    }

    public void setAnimes(List<Anime> animes) {
        this.animes = animes;
    }

    public Anime getAnime() {
        return anime;
    }

    public void setAnime(Anime anime) {
        this.anime = anime;
    }

    public List<Category> getCategories() {
        return categories;
    }

    public void setCategories(List<Category> categories) {
        this.categories = categories;
    }

    public String getCatid() {
        return catid;
    }

    public void setCatid(String catid) {
        this.catid = catid;
    }

    public String getReview() {
        return review;
    }

    public void setReview(String review) {
        this.review = review;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
    
    public String addAnime(){
        System.out.println("Anime : "+anime.getTitle());
        System.out.println("Poster : "+anime.getPoster());
        rs = client.getCategory(Response.class, catid);
        Category c = rs.readEntity(Category.class);
        anime.setCatid(c);
        client.addAnime(anime);
        return "displayAnimes.jsf?faces-redirect=true";
    }
    
    public String removeAnime(String aid){
        System.out.println("Anime Id : "+aid);
        client.removeAnime(aid);
        return "displayAnimes.jsf?faces-redirect=true";
    }
    
    public String redirectEdit(String aid){
        rs = client.getAnime(Response.class, aid);
        anime = rs.readEntity(Anime.class);
        return "editAnime.jsf";
    }
    
    public String editAnime(){
        System.out.println("Anime : "+anime.getTitle());
        client.editAnime(anime);
        return "displayAnimes.jsf?faces-redirect=true";
    }

    public String redirectList(){
        return "displayAnimes.jsf";
    }  
        
    public String redirectAdd(){
        return "addAnime.jsf";
    }    
    
    public void setPoster(String poster){
        anime.setPoster(poster);
    }
    
    public String redirectDetails(String aid){
        rs = client.getAnime(Response.class, aid);
        anime = rs.readEntity(Anime.class);
        return "detailsAnime.jsf";
    }     
    
    public void postReview(String aid){
        HttpServletRequest req = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
        Cookie c[] = req.getCookies();
        String username = new String();
        for(Cookie coki: c){
            if(coki.getName().equals("username")){
                System.out.println("user : "+coki.getValue());
                username = coki.getValue();
            }
        }
        Review r = new Review();
        
        rs = client.getAnime(Response.class, aid);
        anime = rs.readEntity(Anime.class);
        
        r.setAnimeid(anime);
        r.setComment(review);
        user.setUsername(username);
        r.setUserid(user);
        client.giveReview(r);
    }    
}
