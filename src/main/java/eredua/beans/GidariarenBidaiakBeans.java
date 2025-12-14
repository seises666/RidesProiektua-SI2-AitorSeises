package eredua.beans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import businessLogic.BLFacade;
import eredua.domain.Ride;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

@Named("GidariarenBidaiak")
@SessionScoped
public class GidariarenBidaiakBeans implements Serializable{
	private static final long serialVersionUID = 1L;

    private List<Ride> rides = new ArrayList<>();

	private String gidaria;
    private BLFacade facade = FacadeBean.getBusinessLogic();

    public List<String> getDrivers() {
        return facade.getDrivers();
    }
	
	public String getGidaria() {
		return this.gidaria;
	}
	
	public void setGidaria(String g) {
		this.gidaria = g;
	}
	
	public String bidaiakIkusi() {
        return "BidaiarenDatuak?faces-redirect=true";
    }
	
	public void searchRidesFromDrivers() {
        rides = facade.getDriversRides(gidaria);
        if (rides != null) {
            for (Ride r : rides) {
                System.out.println("Ride: from=" + r.getFromCity() + " to=" + r.getToCity() + " date=" + r.getDate() + " price=" + r.getPrice());
                System.out.println("  driver object = " + r.getDriver());
                if (r.getDriver()!=null) System.out.println("  driver name = " + r.getDriver().getName());
                System.out.println("  nPlaces = " + r.getnPlaces() + " price=" + r.getPrice());
            }
        }
    }
	
	public void updateDriversRides() {
		if (gidaria != null && !gidaria.isEmpty()) {
            rides = facade.getDriversRides(gidaria);
        } else {
            rides = new ArrayList<>();
        }
	}
}
