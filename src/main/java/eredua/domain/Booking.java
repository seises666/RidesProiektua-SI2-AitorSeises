package eredua.domain;

import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Booking implements Serializable{
	@Id
	@GeneratedValue
	private int id;
	
	@ManyToOne
	private User traveler;
	
	@ManyToOne
	private Ride ride;
	
	private Date bookingDate;
	
	public Booking(User traveler, Ride ride) {
        this.traveler = traveler;
        this.ride = ride;
        this.bookingDate = new Date();
    }
	
	public Booking() {}
	
	public int getId() {
		return this.id;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	public User getTraveler() {
		return this.traveler;
	}
	
	public void setTraveler(User t) {
		this.traveler = t;
	}
	
	public Date getBookingDate() {
		return this.bookingDate;
	}
	
	public void setBookingDate(Date bd) {
		this.bookingDate = bd;
	}
	
	public Ride getRide() {
		return this.ride;
	}
	
	public void setRide(Ride ride) {
		this.ride = ride; 
	}
}
