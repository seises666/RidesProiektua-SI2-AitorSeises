package eredua.beans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import businessLogic.BLFacade;
import eredua.domain.Driver;
import eredua.domain.Ride;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named("BidaiarenDatuak")
@SessionScoped
public class BidaiarenDatuakBeans implements Serializable{

	@Inject
    private GidariarenBidaiakBeans gidariaBean;
	
	private static final long serialVersionUID = 1L;

    private List<Ride> rides = new ArrayList<>();
    private List<Driver> drivers = new ArrayList<>();

	private String gidaria;
	private String date;
	private String fromCity;
	private String toCity;
	private double price;
    private BLFacade facade = FacadeBean.getBusinessLogic();

    public List<String> getDrivers() {
        return facade.getDrivers();
    }
    
    public void setDrivers(List<Driver> drivers) {
    	this.drivers=drivers;
    }
    
    public List<Ride> getRides() {
    	String gidaria = gidariaBean.getGidaria();
    	if(gidaria == null) {
    		return null;
    	}
    	
    	return facade.getDriversRides(gidaria);
    }
    
    public int getKopurua() {
        List<Ride> lista = getRides();
        if (lista == null) {
        	return 0;
        }
        return lista.size();
    }
    
    public String getGidariarenIzena() {
    	return gidariaBean.getGidaria();
    }
    
    public void setRides(List<Ride> r) {
    	this.rides=r;
    }
	
	public String getDate() {
		return this.date;
	}
	
	public void setDate(String d) {
		this.gidaria = d;
	}
	
	public String getGidaria() {
		return this.gidaria;
	}
	
	public void setGidaria(String g) {
		this.gidaria = g;
	}
	
	public String getFromCity() {
		return this.fromCity;
	}
	
	public void setFromCity(String fc) {
		this.fromCity = fc;
	}
	
	public String getToCity() {
		return this.toCity;
	}
	
	public void setToCity(String tc) {
		this.toCity = tc;
	}
    
}
