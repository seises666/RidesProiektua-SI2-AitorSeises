package eredua.beans;

import java.io.Serializable;

import businessLogic.BLFacade;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named("registerBean")
@RequestScoped
public class RegisterBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Inject
    private LoginBean loginBean;
	
	private String username;
    private String pasahitza;
    private String email;
    private String type = "USER";
    
    public String register() {
        try {
            BLFacade facade = FacadeBean.getBusinessLogic();
            facade.register(username, pasahitza, email, type);
            
            loginBean.setUsername(this.username);
            loginBean.setPasahitza(this.pasahitza);
            
            return loginBean.login();
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, 
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Errorea", e.getMessage()));
            return null;
        }
    }
    
    public String getUsername() { 
    	return username;
    }
    
    public void setUsername(String username) {
    	this.username = username; 
    }
    
    public String getPasahitza() { 
    	return pasahitza; 
    }
    
    public void setPasahitza(String password) {
    	this.pasahitza = password; 
    }
    
    public String getEmail() {
    	return email; 
    }
    
    public void setEmail(String email) {
    	this.email = email; 
    }
    
    public String getType() { 
    	return type; 
    }
    
    public void setType(String type) {
    	this.type = type;
    }
}
