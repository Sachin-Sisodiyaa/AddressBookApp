package com.addressbookapp.service;

import com.addressbookapp.model.Contact;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AddressBookServiceTest {

    private AddressBookService addressBookService;

    @BeforeEach
    void setUp() {
        addressBookService = new AddressBookService();
    }

    // ---------------- UC1 ----------------

    @Test
    void testCreateContact() {

        Contact contact = new Contact(
                "Sachin",
                "Sisodiya",
                "xyz Street",
                "Bhopal",
                "MP",
                "462022",
                "9999999999",
                "sachin@gmail.com"
        );

        assertEquals("Sachin", contact.getFirstName());
        assertEquals("Bhopal", contact.getCity());
        assertEquals("MP", contact.getState());
    }
    
 // ---------------- UC2 ----------------
    
    @Test
    void testAddContact() {

        Contact contact = new Contact(
                "Aman",
                "Verma",
                "XYZ Street",
                "Bhopal",
                "MP",
                "462001",
                "8888888888",
                "aman@gmail.com"
        );

        addressBookService.addContact(contact);

        assertEquals(1, addressBookService.getAllContacts().size());
        assertEquals("Aman", addressBookService.getAllContacts().get(0).getFirstName());
    }

}