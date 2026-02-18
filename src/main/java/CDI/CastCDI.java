/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSF/JSFManagedBean.java to edit this template
 */
package CDI;

import Client.AnimeClient;
import entity.Cast;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Named;
import javax.enterprise.context.RequestScoped;
import javax.ws.rs.core.GenericType;
import javax.ws.rs.core.Response;

/**
 *
 * @author jeshanpatel1510
 */
@Named(value = "castCDI")
@RequestScoped
public class CastCDI {
    
    AnimeClient client;
    Response rs;
    
    List<Cast> casts;
    GenericType<List<Cast>> gcasts;
    Cast cast;
    /**
     * Creates a new instance of CastCDI
     */
    public CastCDI() {
        client = new AnimeClient();
        casts = new ArrayList<>();
        gcasts = new GenericType<List<Cast>>(){};
        cast = new Cast();
    }

    public List<Cast> getCasts() {
        rs = client.getAllCasts(Response.class);
        casts = rs.readEntity(gcasts);
        return casts;
    }

    public void setCasts(List<Cast> casts) {
        this.casts = casts;
    }

    public Cast getCast() {
        return cast;
    }

    public void setCast(Cast cast) {
        this.cast = cast;
    }
    
    public String addCast(){
        System.out.println("Cast Name : "+cast.getCastname());
        client.addCast(cast);
        return "displayCasts.jsf?faces-redirect=true";
    }
    

    public String editCast(){
        System.out.println("Cast Name : "+cast.getCastname());
        client.editCast(cast);
        return "displayCasts.jsf?faces-redirect=true";
    }

    public String removeCast(String castid){
        System.out.println("Cast Id : "+castid);
        client.removeCast(castid);
        return "displayCasts.jsf?faces-redirect=true";
    }    

    public String redirectList(){
        return "displayCasts.jsf";
    }
    
    public String redirectAdd(){
        return "addCast.jsf";
    }

    public String redirectEdit(String cid){
        rs = client.getCast(Response.class, cid);
        cast = rs.readEntity(Cast.class);
        return "editCast.jsf";
    }    
}
