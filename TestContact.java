/*
 * Author: Alex Lancaster (Anything but she/her, he/him, it/its, and just solely my name)
 * Date Last Updated: 11/12/2026
 * Purpose: To conduct static testing (JUnit 5) of the Contact class to ensure 
 * it meets all requirements: correct string length, non-null values only, and non-blank values only.
 */

package contactTest;

import static org.junit.jupiter.api.Assertions.*;
import contact.Contact;

import org.junit.jupiter.api.Test;

// Needed to test the Contact class components
class TestContact {

	// Needed as a way to quickly fill in parameters for assertion methods
	private final String VALID_1 = "a".repeat(10);
	private final String VALID_2 = "a".repeat(10);
	private final String VALID_3 = "a".repeat(10);
	private final String VALID_4 = "a".repeat(10);
	private final String VALID_5 = "a".repeat(30);
	
	@Test
	void testContactClass() {
		Contact contact = new Contact("19482avk2f", "Firstname1", 
				"Lastname12", "0123456789", "Street address exle5678");
		assertTrue(contact.getId().equals("19482avk2f"));
		assertTrue(contact.getFirstName().equals("Firstname1"));
		assertTrue(contact.getLastName().equals("Lastname12"));
		assertTrue(contact.getPhone().equals("0123456789"));
		assertTrue(contact.getAddress().equals("Street address exle5678"));
	}

	//String length tests
	@Test
	void testMaxLength() {
		assertDoesNotThrow(() -> {
			new Contact(VALID_1, VALID_2, VALID_3, VALID_4, VALID_5);
		});
	}
	
	@Test
	void testIdTooLong() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345678910", VALID_2, VALID_3, VALID_4, VALID_5);
		});
	}
	
	@Test
	void testFirstNameTooLong() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact(VALID_1, "12345678910", VALID_3, VALID_4, VALID_5);
		});
	}

	@Test
	void testLastNameTooLong() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact(VALID_1, VALID_2, "12345678910", VALID_4, VALID_5);
		});
	}
	
	@Test
	void testPhoneTooLong() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact(VALID_1, VALID_2, VALID_3, "12345678910", VALID_5);
		});
	}

	@Test
	void testAddressTooLong() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact(VALID_1, VALID_2, VALID_3, VALID_4, "Street address example 123 w 12312355");
		});
	}
	
	//Null tests
	@Test
	void testIdNull() {
		assertThrows(IllegalArgumentException.class, () ->{
			new Contact(null, VALID_2, VALID_3, VALID_4, VALID_5);
		});
	}
	
	@Test
	void testFirstNameNull() {
		assertThrows(IllegalArgumentException.class, () ->{
			new Contact(VALID_1, null, VALID_3, VALID_4, VALID_5);
		});
	}
	
	@Test
	void testLastNameNull() {
		assertThrows(IllegalArgumentException.class, () ->{
			new Contact(VALID_1, VALID_2, null, VALID_4, VALID_5);
		});
	}
	
	@Test
	void testPhoneNull() {
		assertThrows(IllegalArgumentException.class, () ->{
			new Contact(VALID_1, VALID_2, VALID_3, null, VALID_5);
		});
	}
	
	@Test
	void testAddressNull() {
		assertThrows(IllegalArgumentException.class, () ->{
			new Contact(VALID_1, VALID_2, VALID_3, VALID_4, null);
		});
	}
	
	//Blank tests
	@Test
	void testIdBlank() {
		assertThrows(IllegalArgumentException.class, () ->{
			new Contact("   ", VALID_2, VALID_3, VALID_4, VALID_5);
		});
	}
	
	@Test
	void testFirstNameBlank() {
		assertThrows(IllegalArgumentException.class, () ->{
			new Contact(VALID_1, "   ", VALID_3, VALID_4, VALID_5);
		});
	}
	
	@Test
	void testLastNameBlank() {
		assertThrows(IllegalArgumentException.class, () ->{
			new Contact(VALID_1, VALID_2, "   ", VALID_4, VALID_5);
		});
	}
	
	@Test
	void testPhoneBlank() {
		assertThrows(IllegalArgumentException.class, () ->{
			new Contact(VALID_1, VALID_2, VALID_3, "   ", VALID_5);
		});
	}
	
	@Test
	void testAddressBlank() {
		assertThrows(IllegalArgumentException.class, () ->{
			new Contact(VALID_1, VALID_2, VALID_3, VALID_4, "   ");
		});
	}
	
}
