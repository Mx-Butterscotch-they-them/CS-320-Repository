/*
 * Author: Alex Lancaster (Anything but she/her, he/him, it/its, and just solely my name)
 * Date Last Updated: 11/12/2026
 * Purpose: To test the ContactService class to ensure values are correct (non-null, non-blank, correct length),
 * adds contacts with a unique ID correctly, update contacts per unique ID correctly, 
 * and the correct fields are updated per unique ID correctly.
 */

package contactServiceTest;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;
import contactService.ContactService;
import contact.Contact;

public class TestContactService {

	
	//@FIXME Add appropriate unit tests here
	
	//Test class declaration
	@Test
	void testContactClass() {
		ContactService service = new ContactService();
		assertNotNull(service);
	}
	
	//Test add contact methods
	@Test
	void testAddContactCorrectly() {
		ContactService service = new ContactService();
		Contact contact = new Contact("120f31a95", "FakeName1", "FakeName2", "555555555", "555 s 555 s1");
		service.addContact(contact);
		
		assertSame(contact, service.getContact("120f31a95"));
	}
	
	@Test
	void testContactDuplicateId(){
		ContactService service = new ContactService();
		
		service.addContact(
				new Contact("120f31a95", "FakeName1", "FakeName2", "555555555", "555 s 555 s1"));
		
		Contact duplicate = new Contact("120f31a95", "FakeName1", "FakeName2", "555555555", "555 s 555 s1");
		
		assertThrows(IllegalArgumentException.class, () -> service.addContact(duplicate));
	}
	
	//Test delete contact method
	@Test
	void testDeleteContactByIdCorrectly() {
		ContactService service = new ContactService();
		
		service.addContact(
				new Contact("120f31a95", "FakeName1", "FakeName2", "555555555", "555 s 555 s1"));
		service.deleteContact("120f31a95");
		
		assertThrows(IllegalArgumentException.class, () -> service.getContact("120f31a95"));
	}
	
	@Test
	void testDeleteNonexistentContact() {
		ContactService service = new ContactService();
		assertThrows(IllegalArgumentException.class, () -> service.deleteContact("NoId123"));
	}
	
	//Test update contact methods
	@Test
	void testUpdateContactCorrectly() {
		ContactService service = new ContactService();
		service.addContact(
				new Contact("120f31a95", "FakeName1", "FakeName2", "555555555", "555 s 555 s1"));
		
		Contact updated = new Contact("120f31a95", "FakeNameN", "FakeName2N", "6666666666", "666 s 555 s1");
		
		service.updateContact(updated);
		
		Contact stored = service.getContact("120f31a95");
		
		assertEquals("120f31a95", stored.getId());
		assertEquals("FakeNameN", stored.getFirstName());
		assertEquals("FakeName2N", stored.getLastName());
		assertEquals("6666666666", stored.getPhone());
		assertEquals("666 s 555 s1", stored.getAddress());
	}
	
	@Test
	void testUpdateNonexistentContact() {
		ContactService service = new ContactService();
		Contact missing = new Contact("120f31a95", "FakeName1", "FakeName2", "555555555", "555 s 555 s1");
		
		assertThrows(IllegalArgumentException.class, () -> service.updateContact(missing));
	}
	
	
	@Test
	void testUpdateFirstNameCorrectly() {
		ContactService service = new ContactService();
		service.addContact(
				new Contact("120f31a95", "FakeName1", "FakeName2", "555555555", "555 s 555 s1"));
		
		
		service.updateContactFirstName("120f31a95", "NotReal");;
		
		Contact updated = service.getContact("120f31a95");
		
		assertEquals("120f31a95", updated.getId());
		assertEquals("NotReal", updated.getFirstName());
		assertEquals("FakeName2", updated.getLastName());
		assertEquals("555555555", updated.getPhone());
		assertEquals("555 s 555 s1", updated.getAddress());
	}
	
	
	@Test
	void testUpdateLastNameCorrectly() {
		ContactService service = new ContactService();
		service.addContact(
				new Contact("120f31a95", "FakeName1", "FakeName2", "555555555", "555 s 555 s1"));
		
		
		service.updateContactLastName("120f31a95", "NotReal");;
		
		Contact updated = service.getContact("120f31a95");
		
		assertEquals("120f31a95", updated.getId());
		assertEquals("FakeName1", updated.getFirstName());
		assertEquals("NotReal", updated.getLastName());
		assertEquals("555555555", updated.getPhone());
		assertEquals("555 s 555 s1", updated.getAddress());
	}
	
	@Test
	void testUpdatePhoneCorrectly() {
		ContactService service = new ContactService();
		service.addContact(
				new Contact("120f31a95", "FakeName1", "FakeName2", "555555555", "555 s 555 s1"));
		
		service.updateContactPhone("120f31a95", "NotReal");;
		
		Contact updated = service.getContact("120f31a95");
		
		assertEquals("120f31a95", updated.getId());
		assertEquals("FakeName1", updated.getFirstName());
		assertEquals("FakeName2", updated.getLastName());
		assertEquals("NotReal", updated.getPhone());
		assertEquals("555 s 555 s1", updated.getAddress());
	}
	
	@Test
	void testUpdateAddressCorrectly() {
		ContactService service = new ContactService();
		service.addContact(
				new Contact("120f31a95", "FakeName1", "FakeName2", "555555555", "555 s 555 s1"));
		
		service.updateContactAddress("120f31a95", "NotReal");;
		
		Contact updated = service.getContact("120f31a95");
		
		assertEquals("120f31a95", updated.getId());
		assertEquals("FakeName1", updated.getFirstName());
		assertEquals("FakeName2", updated.getLastName());
		assertEquals("555555555", updated.getPhone());
		assertEquals("NotReal", updated.getAddress());
	}
	
	
}
