/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSF/JSFManagedBean.java to edit this template
 */
package CDI;

import Client.AnimeClient;
import entity.Category;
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
@Named(value = "categoryCDI")
@RequestScoped
public class CategoryCDI {
    
    AnimeClient client;
    Response rs;
    
    List<Category> categories;
    GenericType<List<Category>> gcategories;
    
    Category category;
    int categoryid;    
    /**
     * Creates a new instance of CategoryCDI
     */
    public CategoryCDI() {
        client = new AnimeClient();
        categories = new ArrayList<>();
        gcategories = new GenericType<List<Category>>(){};
        category = new Category();
    }

    public List<Category> getCategories() {
        rs = client.getAllCategories(Response.class);
        categories = rs.readEntity(gcategories);
        System.out.println(categories);
        return categories;
    }

    public void setCategories(List<Category> categories) {
        this.categories = categories;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public int getCategoryid() {
        return categoryid;
    }

    public void setCategoryid(int categoryid) {
        this.categoryid = categoryid;
    }
    
    public String addCategory(){
        System.out.println("Category : "+category.getCatname());
        client.addCategory(category);
        return "displayCategories.jsf?faces-redirect=true";
    }
    
    public String removeCategory(String catid){
        System.out.println("Category Id : "+catid);
        client.removeCategory(catid);
        return "displayCategories.jsf?faces-redirect=true";
    }
    
    public String redirectEdit(String catid){
        rs = client.getCategory(Response.class, catid);
        category = rs.readEntity(Category.class);
        return "editCategory.jsf";
    }
    
    public String editCategory(){
        System.out.println("Category : "+category.getCatname());
        client.editCategory(category);
        return "displayCategories.jsf?faces-redirect=true";
    }

    public String redirectList(){
        return "displayCategories.jsf";
    }
    
    public String redirectAdd(){
        return "addCategory.jsf";
    }
    
    public String categoryList(){
        return "displayCategories.jsf?faces-redirect=true";
    }
}
