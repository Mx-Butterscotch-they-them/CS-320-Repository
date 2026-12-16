/*
 * Author: Alex Lancaster (Anything but she/her, he/him, it/its, and just solely my name)
 * Date Last Updated: 11/12/2026
 * Purpose: To create the structure of contact info, provide ways to interact with that data structure, 
 * and ensure all the data in secure and formatted correctly.
 */

package contact;

public class Contact {
	
	private final String id;
	private String firstName;
	private String lastName;
	private String phone;
	private String address;
	
	
	//constructors
	public Contact(String id, String firstName, String lastName, String phone, String address) {
		// Needed to ensure the id, first and last name, phone number, and address
		// remains non-null, non-blank, and/or within character length
		if(id == null) {
			throw new IllegalArgumentException("ID is required");
		}
		if(id.isBlank()) {
			throw new IllegalArgumentException("ID is required");
		}
		if(id.length() > 10) {
			throw new IllegalArgumentException("ID cannot be longer than 10 characters");
		}
		
		if(firstName == null) {
			throw new IllegalArgumentException("First name is required");
		}
		if(firstName.isBlank()) {
			throw new IllegalArgumentException("First name is required");
		}
		if(firstName.length() > 10) {
			throw new IllegalArgumentException("First name cannot be longer than 10 characters");
		}
		
		if(lastName == null) {
			throw new IllegalArgumentException("Last name is required");
		}
		if(lastName.isBlank()) {
			throw new IllegalArgumentException("Last name is required");
		}
		if(lastName.length() > 10) {
			throw new IllegalArgumentException("Last name cannot be longer than 10 characters");
		}
		
		if(phone == null) {
			throw new IllegalArgumentException("Phone is required");
		}
		if(phone.isBlank()) {
			throw new IllegalArgumentException("Phone is required");
		}
		if(phone.length() > 10) {
			throw new IllegalArgumentException("Phone cannot be longer than 10 characters");
		}
		
		if(address == null) {
			throw new IllegalArgumentException("Address is required");
		}
		if(address.isBlank()) {
			throw new IllegalArgumentException("Address is required");
		}
		if(address.length() > 30) {
			throw new IllegalArgumentException("Address cannot be longer than 30 characters");
		}
		
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.phone = phone;
		this.address = address;
	}
	
	
	//Setters and getters
	public String getId() {
		return id;
	}


	public String getFirstName() {
		return firstName;
	}


	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}


	public String getLastName() {
		return lastName;
	}


	public void setLastName(String lastName) {
		this.lastName = lastName;
	}


	public String getAddress() {
		return address;
	}


	public void setAddress(String address) {
		this.address = address;
	}


	public String getPhone() {
		return phone;
	}


	public void setPhone(String phone) {
		this.phone = phone;
	}
}
