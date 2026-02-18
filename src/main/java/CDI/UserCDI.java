/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSF/JSFManagedBean.java to edit this template
 */
package CDI;

import Client.AnimeClient;
import entity.User;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import javax.inject.Named;
import javax.enterprise.context.RequestScoped;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.security.enterprise.AuthenticationStatus;
import javax.security.enterprise.SecurityContext;
import static javax.security.enterprise.authentication.mechanism.http.AuthenticationParameters.withParams;
import javax.security.enterprise.credential.Credential;
import javax.security.enterprise.credential.Password;
import javax.security.enterprise.credential.UsernamePasswordCredential;
import javax.servlet.ServletException;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.ws.rs.core.GenericType;
import javax.ws.rs.core.Response;
import org.glassfish.soteria.identitystores.hash.Pbkdf2PasswordHashImpl;
import record.keepRecord;

/**
 *
 * @author jeshanpatel1510
 */
@Named(value = "userCDI")
@RequestScoped
public class UserCDI {
    @Inject
    SecurityContext ctx;
    private String username;
    private String password;
    private Set<String> roles;
    private String error;    
    Response rs;   
    List<User> users;
    GenericType<List<User>> gusers;
    
    private AuthenticationStatus status;
    Pbkdf2PasswordHashImpl pb; 
    AnimeClient ac;
    /**
     * Creates a new instance of UserCDI
     */
    public UserCDI() {
        ac = new AnimeClient();
        pb = new Pbkdf2PasswordHashImpl();
        users = new ArrayList<>();
        gusers = new GenericType<List<User>>(){};
    }

    public List<User> getUsers() {
        rs = ac.getAllUsers(Response.class);
        users = rs.readEntity(gusers);
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }
    
    

    public String login() {

        HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
        HttpServletResponse response = (HttpServletResponse) FacesContext.getCurrentInstance().getExternalContext().getResponse();

        Credential c = new UsernamePasswordCredential(username, new Password(password));
        AuthenticationStatus auth = ctx.authenticate(request, response, withParams().credential(c));

        if (auth.equals(auth.SUCCESS)) {
            keepRecord.setUsername(username);
            keepRecord.setPassword(password);
            System.out.println(ctx.getCallerPrincipal().getName());
            System.out.println(ctx.isCallerInRole("Admin"));
            System.out.println(ctx.isCallerInRole("User"));
            if (ctx.isCallerInRole("Admin")) {
                return "Admin/displayCategories.jsf?faces-redirect=true";
            } else if (ctx.isCallerInRole("User")) {
                return "index.jsf?faces-redirect=true";
            }
        } else {
            error = "Username or Password is incorrect.";
        }
        return null;
    }

    public String logout() throws ServletException {
        HttpServletRequest req = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
        HttpServletResponse res = (HttpServletResponse) FacesContext.getCurrentInstance().getExternalContext().getResponse();

        HttpSession session = req.getSession();
        session.invalidate();
        req.logout();
        keepRecord.reset();

        Cookie[] cookies = req.getCookies();
        for (Cookie cookie : cookies) {
            cookie.setMaxAge(0);
            res.addCookie(cookie);
        }
        return "../login.jsf?faces-redirect=true";
    }
    

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Set<String> getRoles() {
        return roles;
    }

    public void setRoles(Set<String> roles) {
        this.roles = roles;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public AuthenticationStatus getStatus() {
        return status;
    }

    public void setStatus(AuthenticationStatus status) {
        this.status = status;
    }
    
    public String redirectLogin(){
        return "/login.jsf?faces-redirect=true";
    }
    
    public String redirectRegister(){
        return "/register.jsf?faces-redirect=true";
    }    

    public String userName() {
        String username = keepRecord.getUsername();
        return username;
    }
    
}
