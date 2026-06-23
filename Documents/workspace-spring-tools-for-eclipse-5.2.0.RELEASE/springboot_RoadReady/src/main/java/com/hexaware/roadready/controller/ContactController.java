package com.hexaware.roadready.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hexaware.roadready.dto.ContactDTO;
import com.hexaware.roadready.service.ContactService;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/contacts")
public class ContactController {

    @Autowired
    private ContactService contactService;

    @PostMapping("/add")
    public ContactDTO addContact(@RequestBody ContactDTO dto) {
        return contactService.addContact(dto);
    }

    @PutMapping("/update/{contactId}")
    public ContactDTO updateContact(@PathVariable Long contactId,
                                    @RequestBody ContactDTO dto) {
        return contactService.updateContact(contactId, dto);
    }

    @GetMapping("/{contactId}")
    public ContactDTO getContactById(@PathVariable Long contactId) {
        return contactService.getContactById(contactId);
    }

    @GetMapping("/all")
    public List<ContactDTO> getAllContacts() {
        return contactService.getAllContacts();
    }

    @DeleteMapping("/delete/{contactId}")
    public void deleteContact(@PathVariable Long contactId) {
        contactService.deleteContact(contactId);
    }
}