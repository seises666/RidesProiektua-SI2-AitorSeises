package DataAccess;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

import configuration.UtilDate;
import eredua.domain.Driver;
import eredua.domain.Ride;
import eredua.domain.User;
import eredua.domain.Booking;
import eredua.JPAUtil;
import exceptions.RideAlreadyExistException;
import exceptions.RideMustBeLaterThanTodayException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class HibernateDataAccess {
	
	public HibernateDataAccess() {
		
	}
	
	@jakarta.annotation.PostConstruct
    public void init() {
        initializeDB();
    }
	
	private EntityManager getEntityManager() {
        return JPAUtil.getEntityManager();
    }
	
	public void initializeDB() {
        EntityManager em = getEntityManager();
        em.getTransaction().begin();
        
        try {

 		   Calendar today = Calendar.getInstance();
 		   
 		   int month=today.get(Calendar.MONTH);
 		   int year=today.get(Calendar.YEAR);
 		   if (month==12) { month=1; year+=1;}  
 	    
 		   
 		    //Create drivers 
 			Driver driver1=new Driver("driver1@gmail.com","Aitor Fernandez");
 			Driver driver2=new Driver("driver2@gmail.com","Ane Gaztañaga");
 			Driver driver3=new Driver("driver3@gmail.com","Test driver");

 			
 			//Create rides
 			driver1.addRide("Donostia", "Bilbo", UtilDate.newDate(year,month,15), 4, 7);
 			driver1.addRide("Donostia", "Gazteiz", UtilDate.newDate(year,month,6), 4, 8);
 			driver1.addRide("Bilbo", "Donostia", UtilDate.newDate(year,month,25), 4, 4);

 			driver1.addRide("Donostia", "Iruña", UtilDate.newDate(year,month,7), 4, 8);
 			
 			driver2.addRide("Donostia", "Bilbo", UtilDate.newDate(year,month,15), 3, 3);
 			driver2.addRide("Bilbo", "Donostia", UtilDate.newDate(year,month,25), 2, 5);
 			driver2.addRide("Eibar", "Gasteiz", UtilDate.newDate(year,month,6), 2, 5);

 			driver3.addRide("Bilbo", "Donostia", UtilDate.newDate(year,month,14), 1, 3);

 			
 						
 			em.persist(driver1);
 			em.persist(driver2);
 			em.persist(driver3);

 	
 			em.getTransaction().commit();
 			System.out.println("Db initialized");
 		}
 		catch (Exception e){
 			em.getTransaction().rollback();
 			e.printStackTrace();
 		}finally {
 			em.close();
 		}
 			
 	}
	
	public List<String> getDepartCities() {
        EntityManager em = getEntityManager();
        TypedQuery<String> query = em.createQuery("SELECT DISTINCT r.fromCity FROM Ride r ORDER BY r.fromCity",String.class);
        List<String> cities = query.getResultList();
        em.close();
        return cities;
    }
	
	public List<String> getArrivalCities(String from){
		EntityManager em = getEntityManager();
		TypedQuery<String> query = em.createQuery("SELECT DISTINCT r.toCity FROM Ride r WHERE r.fromCity=?1 ORDER BY r.toCity",String.class);
		query.setParameter(1, from);
		List<String> arrivingCities = query.getResultList(); 
		em.close();
		return arrivingCities;
		
	}
	
	public Ride createRide(String from, String to, Date date, int nPlaces, float price, String driverEmail) throws  RideAlreadyExistException, RideMustBeLaterThanTodayException {
		EntityManager em = getEntityManager();
		System.out.println(">> DataAccess: createRide=> from= "+from+" to= "+to+" driver="+driverEmail+" date "+date);
		try {
			if(new Date().compareTo(date)>0) {
				throw new RideMustBeLaterThanTodayException(ResourceBundle.getBundle("Etiquetas").getString("CreateRideGUI.ErrorRideMustBeLaterThanToday"));
			}
			em.getTransaction().begin();
			
			Driver driver = em.find(Driver.class, driverEmail);
			if (driver.doesRideExists(from, to, date)) {
				em.getTransaction().rollback();
				throw new RideAlreadyExistException(ResourceBundle.getBundle("Etiquetas").getString("DataAccess.RideAlreadyExist"));
			}
			System.out.println("crea addRide");
			Ride ride = driver.addRide(from, to, date, nPlaces, price);
			//next instruction can be obviated
			em.persist(driver); 
			em.getTransaction().commit();

			return ride;
		} catch (NullPointerException e) {
			// TODO Auto-generated catch block
			em.getTransaction().rollback();
			return null;
		}finally {
			em.close();
		}
		
	}
	
	
	public List<Ride> getRides(String from, String to, Date date) {
		EntityManager em = getEntityManager();
		System.out.println(">> HibernateDataAccess: getRides=> from= "+from+" to= "+to+" date "+date);

		List<Ride> res = new ArrayList<Ride>();	
		TypedQuery<Ride> query = em.createQuery("SELECT r FROM Ride r WHERE r.fromCity=?1 AND r.toCity=?2 AND r.date=?3",Ride.class);   
		query.setParameter(1, from);
		query.setParameter(2, to);
		query.setParameter(3, date);
		List<Ride> rides = query.getResultList();
	 	 for (Ride ride:rides){
		   res.add(ride);
		  }
		em.close();
	 	return res;
	 	
	}
	
	public List<Date> getThisMonthDatesWithRides(String from, String to, Date date) {
		EntityManager em = getEntityManager();
		System.out.println(">> DataAccess: getEventsMonth");
		List<Date> res = new ArrayList<Date>();	
		
		Date firstDayMonthDate= UtilDate.firstDayMonth(date);
		Date lastDayMonthDate= UtilDate.lastDayMonth(date);
				
		
		TypedQuery<Date> query = em.createQuery("SELECT DISTINCT r.date FROM Ride r WHERE r.fromCity=?1 AND r.toCity=?2 AND r.date BETWEEN ?3 and ?4",Date.class);   
		
		query.setParameter(1, from);
		query.setParameter(2, to);
		query.setParameter(3, firstDayMonthDate);
		query.setParameter(4, lastDayMonthDate);
		List<Date> dates = query.getResultList();
	 	 for (Date d:dates){
		   res.add(d);
		  }
		em.close();
	 	return res;
	}
	
	public void register(String username, String password, String email, String type) throws Exception {
        EntityManager em = getEntityManager();
        em.getTransaction().begin();
        
        try {
            User existingUser = em.find(User.class, username);
            if (existingUser != null) {
                throw new Exception("Izen hau duen erabiltzailea existitzen da.");
            }
            
            TypedQuery<User> query = em.createQuery("SELECT u FROM User u WHERE u.email = :email", User.class);
            query.setParameter("email", email);
            if (!query.getResultList().isEmpty()) {
                throw new Exception("Email honekin kontu bat dago");
            }

            User newUser = new User(username, password, email, type);
            em.persist(newUser);

            if ("DRIVER".equals(type)) {
                Driver existingDriver = em.find(Driver.class, email);
                if (existingDriver == null) {
                    Driver newDriver = new Driver(email, username); 
                    em.persist(newDriver);
                }
            }

            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e; 
        } finally {
            em.close();
        }
    }
	
	public User login(String username, String password) {
        EntityManager em = getEntityManager();
        try {
            User user = em.find(User.class, username);
            if (user != null && user.getPassword().equals(password)) {
                return user;
            }
            return null;
        } finally {
            em.close();
        }
    }
	
	public List<String> getDrivers(){
		EntityManager em = getEntityManager();
        TypedQuery<String> query = em.createQuery("SELECT DISTINCT d.name FROM Driver d ORDER BY d.name",String.class);
        List<String> drivers = query.getResultList();
        em.close();
        return drivers;
	}
	
	public List<Ride> getDriversRides(String gidaria){
		EntityManager em = getEntityManager();
		
		List<Ride> res = new ArrayList<Ride>();	
		TypedQuery<Ride> query = em.createQuery("SELECT r FROM Ride r WHERE r.driver.name=?1 ",Ride.class);   
		query.setParameter(1, gidaria);
		List<Ride> rides = query.getResultList();
	 	 for (Ride ride:rides){
		   res.add(ride);
		  }
		em.close();
	 	return res;
	}
	
	public boolean bookRide(User traveler, Ride ride) {
	    EntityManager em = getEntityManager();
	    try {
	    	em.getTransaction().begin();
	    	Ride r = em.find(Ride.class, ride.getRideNumber());
	    	if (r.getnPlaces() > 0) {
	    		r.setnPlaces(r.getnPlaces() - 1);
	    		
	    		Booking b = new Booking(traveler, r);
	    		em.persist(b);
	    		em.getTransaction().commit();
	    		return true;
	    	}else {
	    		em.getTransaction().rollback();
	    		return false;
	    	}
	    }catch (Exception e){
	    	if(em.getTransaction().isActive()) {
	    		em.getTransaction().rollback();
	    	}
	        e.printStackTrace();
	        return false;
	    }finally {
	    	em.close();
	    }
	}
	
	public List<Booking> getTravelersRides(String user) {
		EntityManager em = getEntityManager();
		List<Booking> rides = new ArrayList<>();
		try {
			TypedQuery<Booking> query = em.createQuery("SELECT b FROM Booking b WHERE b.traveler.username = ?1", Booking.class);
			query.setParameter(1, user);
	        rides = query.getResultList();
		}catch (Exception e) {
			e.printStackTrace();
		}finally {
			em.close();
		}
		
		return rides;
	}
	
	public void cancelBooking(int bookingId) {
	    EntityManager em = getEntityManager();
	    try {
	        em.getTransaction().begin();
	       
	        Booking b = em.find(Booking.class, bookingId);
	        Ride r = b.getRide();
	        r.setnPlaces(r.getnPlaces() + 1);
	        em.remove(b);
	        
	        em.getTransaction().commit();
	        System.out.println("Hurrengo erreserba ezabatu da: " + bookingId);
	    } catch (Exception e) {
	        if (em.getTransaction().isActive()) em.getTransaction().rollback();
	        e.printStackTrace();
	    } finally {
	        em.close();
	    }
	}
}
