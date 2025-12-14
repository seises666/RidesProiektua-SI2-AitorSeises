package eredua.beans;

import java.io.Serializable;
import java.util.List;

import businessLogic.BLFacade;
import eredua.domain.Booking;
import eredua.domain.Ride;
import eredua.domain.User;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named("Bidaiak")
@ViewScoped
public class BidaiakBeans implements Serializable{
	private static final long serialVersionUID = 1L;
	
	@Inject
    private LoginBean loginBean;
	
	private BLFacade facade = FacadeBean.getBusinessLogic();
	
	private List<Booking> myBookings = null;
	private List<Ride> myRides = null;
	
	public void datuakEguneratu() {
		User user = loginBean.getCurrentUser();
		if (user == null) return;
		if ("DRIVER".equals(user.getType())) {
	        this.myRides = facade.getDriversRides(user.getUsername());
	    } else {
	        this.myBookings = facade.getTravelersRides(user.getUsername());
	    }
	}
	
	public List<Booking> getMyBookings() { 
		if (myBookings == null) {
            User user = loginBean.getCurrentUser();
            if (user != null && "USER".equals(user.getType())) {
                this.myBookings = facade.getTravelersRides(user.getUsername());
            }
        }
        return myBookings;
	}
    public List<Ride> getMyRides() {
    	if (myRides == null) {
            User user = loginBean.getCurrentUser();
            if (user != null && "DRIVER".equals(user.getType())) {
                this.myRides = facade.getDriversRides(user.getUsername());
            }
        }
        return myRides;
    }
	
    
    public void cancelBooking(Booking b) {
    	try {
            facade.cancelBooking(b.getId());
            
            this.myBookings = facade.getTravelersRides(loginBean.getCurrentUser().getUsername());
            
            FacesContext.getCurrentInstance().addMessage(null, 
                new FacesMessage(FacesMessage.SEVERITY_INFO, "Ezeztatuta", "Erreserba ezeztatu da (Cancelada)."));
                
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, 
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Errorea", "Ezin izan da ezeztatu."));
        }
    }
	
}

