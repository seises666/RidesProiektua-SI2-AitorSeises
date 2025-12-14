package eredua.beans;

import java.io.Serializable;

import businessLogic.BLFacade;
import eredua.domain.User;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

@Named("loginBean")
@SessionScoped
public class LoginBean implements Serializable {
	private String pasahitza;
	private String username;
	private User currentUser;
	
	public String login() {
        BLFacade facade = FacadeBean.getBusinessLogic();
        User user = facade.login(username, pasahitza);
        
        if (user != null) {
            this.currentUser = user;
            return "SelectOption?faces-redirect=true";
        } else {
            FacesContext.getCurrentInstance().addMessage(null, 
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Errorea", "Erabiltzaile edo pasahitz desegokiak"));
            return null;
        }
    }
	
	public String logout() {
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        return "index?faces-redirect=true";
    }
    
    public boolean isDriver() {
        return currentUser != null && "DRIVER".equals(currentUser.getType());
    }
    
    public boolean isLoggedIn() {
        return currentUser != null;
    }
	
	
	public String getUsername() {
		return this.username;
	}
	
	public void setUsername(String user) {
		username = user;
	}
	
	public String getPasahitza() {
		return this.pasahitza;
	}
	
	public void setPasahitza(String pass) {
		pasahitza = pass;
	}
	
	public void setCurrentUser(User u) {
		currentUser = u;
	}
	
	public User getCurrentUser() {
		return this.currentUser;
	}
}
