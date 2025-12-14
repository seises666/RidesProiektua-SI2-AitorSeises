package businessLogic;

import java.util.Date;
import java.util.List;

import DataAccess.HibernateDataAccess;
import DataAccess.HibernateDataAccess;
import eredua.domain.Ride;
import eredua.domain.User;
import eredua.domain.Booking;
import eredua.domain.Driver;
import exceptions.RideMustBeLaterThanTodayException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import exceptions.RideAlreadyExistException;

/**
 * It implements the business logic as a web service.
 */

@Named("blFacadeImplementation")
@ApplicationScoped
public class BLFacadeImplementation  implements BLFacade {
	@Inject
	private HibernateDataAccess hibernateDB;

	@Inject
	public BLFacadeImplementation(HibernateDataAccess hda) {
	    this.hibernateDB = hda;
	}
	
	public BLFacadeImplementation() {
	}
    
    
    /**
     * {@inheritDoc}
     */
    public List<String> getDepartCities(){		
		List<String> departLocations=hibernateDB.getDepartCities();		
		return departLocations;
    	
    }
    /**
     * {@inheritDoc}
     */
	public List<String> getDestinationCities(String from){		
		 List<String> targetCities=hibernateDB.getArrivalCities(from);				
		return targetCities;
	}

	/**
	 * {@inheritDoc}
	 */
   
   public Ride createRide( String from, String to, Date date, int nPlaces, float price, String driverEmail ) throws RideMustBeLaterThanTodayException, RideAlreadyExistException{
	   	Ride ride=hibernateDB.createRide(from, to, date, nPlaces, price, driverEmail);		
		return ride;
   };
	
   /**
    * {@inheritDoc}
    */
	 
	public List<Ride> getRides(String from, String to, Date date){
		List<Ride>  rides=hibernateDB.getRides(from, to, date);
		return rides;
	}

    
	/**
	 * {@inheritDoc}
	 */
	 
	public List<Date> getThisMonthDatesWithRides(String from, String to, Date date){
		List<Date>  dates=hibernateDB.getThisMonthDatesWithRides(from, to, date);
		return dates;
	}
	

	/**
	 * {@inheritDoc}
	 */
    	
	public void initializeBD(){
		hibernateDB.initializeDB();
	}
	 
	public void register(String username, String password, String email, String type) throws Exception {
		hibernateDB.register(username, password, email, type);
	}
	
	public User login(String username, String password) {
	    return hibernateDB.login(username, password);
	}
	
	public List<String> getDrivers(){
		List<String> drivers=hibernateDB.getDrivers();
		return drivers;
	}
	
	public List<Ride> getDriversRides(String gidaria){
		List<Ride>  rides=hibernateDB.getDriversRides(gidaria);
		return rides;
	}
	
	public boolean bookRide(User traveler, Ride ride) {
		return hibernateDB.bookRide(traveler, ride);
	}

	public List<Booking> getTravelersRides(String user){
		return hibernateDB.getTravelersRides(user);
	}
	
	public void cancelBooking(int bookingId) {
		hibernateDB.cancelBooking(bookingId);
	}
}

