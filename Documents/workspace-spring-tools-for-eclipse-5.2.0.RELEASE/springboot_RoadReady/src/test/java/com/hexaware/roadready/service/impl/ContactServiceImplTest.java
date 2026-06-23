package com.hexaware.roadready.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.hexaware.roadready.dto.ContactDTO;
import com.hexaware.roadready.service.ContactService;

@SpringBootTest
class ContactServiceImplTest {

    @Autowired
    private ContactService contactService;

    @Test
    void testAddContact() {

        ContactDTO dto = new ContactDTO();

        dto.setSubject("Need Help");
        dto.setMessage("Booking Issue");
        dto.setUserId(1L);   // Make sure user_id = 1 exists

        ContactDTO savedContact = contactService.addContact(dto);

        assertNotNull(savedContact);
        assertEquals("Need Help", savedContact.getSubject());
        assertEquals("Booking Issue", savedContact.getMessage());
        assertEquals(1L, savedContact.getUserId());
    }
}