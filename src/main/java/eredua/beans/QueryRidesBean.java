package eredua.beans;


import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.primefaces.PrimeFaces;

import businessLogic.BLFacade;
import eredua.domain.Ride;
import eredua.domain.User;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named("QueryRides")
@ViewScoped
public class QueryRidesBean implements Serializable{

	private static final long serialVersionUID = 1L;
	
    private String fromCity;
    private String toCity;
    private Date date;

    private List<Ride> rides = new ArrayList<>();
    private List<String> arrivalCities = new ArrayList<>();
    //private List<String> departCities = new ArrayList<>();
    
    private BLFacade facade = FacadeBean.getBusinessLogic();
    
    @Inject
    private LoginBean loginBean;

    public List<String> getCities() {
        return facade.getDepartCities();
    }
    
    public List<String> getArrivalCities() {
        return arrivalCities;
    }
    
    public void updateArrivalCities() {
        if (fromCity != null && !fromCity.isEmpty()) {
            arrivalCities = facade.getDestinationCities(fromCity);
        } else {
            arrivalCities = new ArrayList<>();
        }
    }
    
    public void search() {
        rides = facade.getRides(fromCity, toCity, date);
        if (rides != null) {
            for (Ride r : rides) {
                System.out.println("Ride: from=" + r.getFromCity() + " to=" + r.getToCity() + " date=" + r.getDate());
                System.out.println("  driver object = " + r.getDriver());
                if (r.getDriver()!=null) System.out.println("  driver name = " + r.getDriver().getName());
                System.out.println("  nPlaces = " + r.getnPlaces() + " price=" + r.getPrice());
            }
        }
    }

    public List<Ride> getRides() {
        return rides;
    }
    
    public void bookSelectedRide(Ride r) {
    	User erabiltzailea = loginBean.getCurrentUser();
    	
    	if (erabiltzailea == null) {
    		FacesContext.getCurrentInstance().addMessage(null, 
    				new FacesMessage(FacesMessage.SEVERITY_ERROR, "Errorea", "Soilik bidaiariak erreserbatu dezakete bidai bat."));
    		return;
    	}
    	
    	boolean erreserbatuta = facade.bookRide(erabiltzailea, r);
    	if (erreserbatuta) {
    		this.rides = facade.getRides(fromCity, toCity, date);
    		PrimeFaces.current().executeScript("PF('successDialog').show();");
    	}else {
            FacesContext.getCurrentInstance().addMessage(null, 
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Errorea", "Erroreren bat gertat da erreserba egiterako momentuan."));
            }
    }
    

    // getters / setters…

    public String getFromCity() { return fromCity; }
    public void setFromCity(String fromCity) { this.fromCity = fromCity; }

    public String getToCity() { return toCity; }
    public void setToCity(String toCity) { this.toCity = toCity; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }
    
    public String close() {
        return "SelectOption?faces-redirect=true";
    }
}
