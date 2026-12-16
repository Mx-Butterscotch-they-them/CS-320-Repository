/*
 * Author: Alex Lancaster (Anything but she/her, he/him, it/its, and just solely my name)
 * Date Last Updated: 11/12/2026
 * Purpose: To add, update, and delete contacts in an in-memory 
 * data structure to support storing contacts client-side.
 */

package contactService;

import java.util.HashMap;
import java.util.Map;

import contact.Contact;

public class ContactService {

	// Needed to make sure each id is unique
	//@FIXME Make sure to check if an id is truly unique before adding it to the ADS, otherwise it replaces an existing class
	private Map<String, Contact> contacts = new HashMap<>();
	
	//Setting up ADS of type HashMap
	//Constructors
	public ContactService() {
		contacts = new HashMap<>();
		/*
		contacts.put("120f31a95", new Contact("120f31a95", "FakeName1", "FakeName2", "555555555", "555 s 555 s1"));
		contacts.put("120f31a94", new Contact("120f31a94", "FakeName2", "FakeName3", "555555556", "555 s 555 s1"));
		contacts.put("120f31a93", new Contact("120f31a93", "FakeName3", "FakeName4", "555555557", "555 s 555 s4"));
		contacts.put("120f31a92", new Contact("120f31a92", "FakeName4", "FakeName5", "555555558", "555 s 555 s2"));
		contacts.put("120f31a91", new Contact("120f31a91", "FakeName5", "FakeName6", "555555559", "555 s 555 s3"));
		*/
	}
	
	public ContactService(Contact contact) {
		String id = contact.getId();
		
		// Needed to ensure contact id is unique
		if(contacts.containsKey(id)) {
			throw new IllegalArgumentException("Contact ID already exists: " + id);
		}
		
		this.contacts.put(id, contact);
	}
	
	//Needed to meet contact service requirements in adding, deleting, and updating contacts
	public void addContact(Contact contact) {
		String id = contact.getId();
		
		// Needed to ensure contact id is unique
		if(this.contacts.containsKey(id)) {
			throw new IllegalArgumentException("Contact ID already exists: " + id);
		}
		
		this.contacts.put(id, contact);
	}
	
	public void deleteContact(String id) {
		if(contacts.remove(id) == null) {
			throw new IllegalArgumentException("Contact not found: " + id);
		}
	}
	
	public void updateContact(Contact contact) {
		Contact existingContact = findContact(contact.getId());
		
		existingContact.setFirstName(contact.getFirstName());
		existingContact.setLastName(contact.getLastName());
		existingContact.setPhone(contact.getPhone());
		existingContact.setAddress(contact.getAddress());
	}
	
	public void updateContactFirstName(String id, String firstName) {
		findContact(id).setFirstName(firstName);
		
	}
	
	public void updateContactLastName(String id, String lastName) {
		findContact(id).setLastName(lastName);
	
	}
	
	public void updateContactPhone(String id, String phone) {
		findContact(id).setPhone(phone);
		
	}
	
	public void updateContactAddress(String id, String address) {
		findContact(id).setAddress(address);
		
	}
	
	//Needed to display all contacts for testing purposes; remove in final product
	public void displayContacts() {
		System.out.println("======================================");
		System.out.println("         Current Contact Info          ");
		System.out.println("======================================");
		
		for(Contact contact : contacts.values()) {
			System.out.println(contact.getId() + ": "
					+ contact.getFirstName() + " "
					+ contact.getLastName() + " "
					+ contact.getPhone() + " "
					+ contact.getAddress() + " ");
		}
	}
	
	public Contact getContact(String id) {
		return findContact(id);
	}
	
	//Needed to make it easier to find a contract via id in other methods in a secure way
	private Contact findContact(String id) {
		Contact contact = contacts.get(id);
		if(contact == null) {
			throw new IllegalArgumentException("Contact ID is null");
		}
		
		if (contact.getId().isBlank()) {
			throw new IllegalArgumentException("Contact ID is blank");
		}
		
		if(contact.getId().length() > 10) {
			throw new IllegalArgumentException("Contact ID is too long:" + id);
		}
		
		return contact;
	}
	
}
