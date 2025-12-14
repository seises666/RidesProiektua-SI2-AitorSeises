package eredua.beans;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.primefaces.event.SelectEvent;

import businessLogic.BLFacade;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named("CreateRide")
@SessionScoped
public class CreateRideBean implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	@Inject
    private LoginBean loginBean;

    private String fromCity;
    private String toCity;
    private Date date;
    private int seats;
    private float price;

    @Inject
    private BLFacade facade;
    
    public void onDateSelect(SelectEvent<Date> event) {
        this.date = event.getObject();
    }


    public String createRide() {
        try {
        	String driverEmail = loginBean.getCurrentUser().getEmail();
            facade.createRide(fromCity, toCity, date, seats, price, driverEmail);
            return "SelectOption"; 
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String getFromCity() { return fromCity; }
    public void setFromCity(String fromCity) { this.fromCity = fromCity; }

    public String getToCity() { return toCity; }
    public void setToCity(String toCity) { this.toCity = toCity; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public int getSeats() { return seats; }
    public void setSeats(int seats) { this.seats = seats; }

    public float getPrice() { return price; }
    public void setPrice(float price) { this.price = price; }
   
    public String close() {
        return "SelectOption?faces-redirect=true";
    }
}
