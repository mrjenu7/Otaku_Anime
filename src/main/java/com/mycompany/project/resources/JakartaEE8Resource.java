package com.mycompany.project.resources;

import entity.*;
import java.util.List;
import javax.ejb.EJB;
import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Response;
import EJB.animeEJBLocal;
import entity.User;

/**
 *
 * @author 
 */
@Path("rest")
public class JakartaEE8Resource {
    @EJB animeEJBLocal u;

    @GET
    @Path("/user/login/{username}/{password}")
    @Produces("application/json")
    public User Login(@PathParam("username") String username, @PathParam("password") String password){
        return u.Login(username, password);
    } 
    
    @POST
    @Path("/user/register")
    @Consumes("application/json")
    public void registerUser(Role role){
        u.Register(role);
    } 
    
    @GET
    @Path("/user")
    @Produces("application/json")
    public List<User> getAllUsers(){
        return u.getUsers();
    }    
    
    @GET
    @Path("/category")
    @Produces("application/json")
    public List<Category> getAllCategories(){
        return u.getAllCategories();
    }    
    
    @POST
    @Path("/category/add")
    @Consumes("application/json")
    public void addCategory(Category cat){
        u.addCategory(cat);
    }
    
    @PUT
    @Path("/category/edit")
    @Consumes("application/json")
    public void editCategory(Category cat){
        u.editCategory(cat);
    }    
    
    @DELETE
    @Path("/category/remove/{cid}")    
    public void removeCategory(@PathParam("cid") int cid){
        u.removeCategory(cid);
    }    
    
    @GET
    @Path("/category/{cid}")
    @Produces("application/json")
    public Category getCategory(@PathParam("cid") int cid){
        return u.getCategory(cid);
    }
    
    @GET
    @Path("/anime")
    @Produces("application/json")
    public List<Anime> getAllAnimes(){
        return u.getAllAnimes();
    }
    
    @POST
    @Path("/anime/add")
    @Consumes("application/json")
    public void addAnime(Anime anime){
        u.addAnime(anime);
    }
    
    @PUT
    @Path("/anime/edit")
    @Consumes("application/json")
    public void editAnime(Anime anime){
        u.editAnime(anime);
    }    
    
    @DELETE
    @Path("/anime/remove/{aid}")    
    public void removeAnime(@PathParam("aid") int aid){
        u.removeAnime(aid);
    }
    
    @GET
    @Path("/anime/{aid}")
    @Produces("application/json")
    public Anime getAnime(@PathParam("aid") int aid){
        return u.getAnimeById(aid);
    }
    
    @GET
    @Path("/anime/search")
    @Produces("application/json")
    public List<Anime> searchAnime(Anime anime){
        return u.getAnime(anime);
    }
    
    @GET
    @Path("/animecast/get/{aid}")
    @Produces("application/json")
    public List<AnimeCast> getAnimeCast(@PathParam("aid") int aid){
        return u.getAnimeCasts(aid);
    }    
    
    @PUT
    @Path("/animecast/edit")
    @Consumes("application/json")
    public void editAnimeCast(List<AnimeCast> cast){
        u.editAnimeCast(cast);
    }  
    
    @DELETE
    @Path("/animecast/remove/cid}")    
    public void removeAnimeCast(@PathParam("cid") int cid){
        u.removeAnimeCast(cid);
    }  
    
    @GET
    @Path("/cast")
    @Produces("application/json")
    public List<Cast> getAllCasts(){
        return u.getAllCasts();
    }    
    
    @POST
    @Path("/cast/add")
    @Consumes("application/json")
    public void addCast(Cast cast){
        u.addCast(cast);
    }
    
    @PUT
    @Path("/cast/edit")
    @Consumes("application/json")
    public void editCast(Cast cast){
        u.editCast(cast);
    }    
    
    @DELETE
    @Path("/cast/remove/{cid}")    
    public void removeCast(@PathParam("cid") int cid){
        u.removeCast(cid);
    } 
    
    @GET
    @Path("/cast/{cid}")
    @Produces("application/json")
    public Cast getCast(@PathParam("cid") int cid){
        return u.getCast(cid);
    }    
    
    @GET
    @Path("/anime_review/{aid}")
    @Produces("application/json")
    public List<Review> getAllAnimeReviews(@PathParam("aid") int aid){
        return u.getAnimeReviews(aid);
    }    
    
    @POST
    @Path("/anime_review/add")
    @Consumes("application/json")
    public void giveReview(Review review){
        u.giveReview(review);
    }     
    
    @GET
    @Path("/review")
    @Produces("application/json")
    public List<Review> getAllReviews(){
        return u.getReviews();
    }        
}
