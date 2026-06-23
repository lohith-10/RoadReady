package com.hexaware.roadready.service.impl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.roadready.dto.ContactDTO;
import com.hexaware.roadready.entity.Contact;
import com.hexaware.roadready.entity.User;
import com.hexaware.roadready.repository.ContactRepository;
import com.hexaware.roadready.repository.UserRepository;
import com.hexaware.roadready.service.ContactService;

@Service
public class ContactServiceImpl implements ContactService {

    @Autowired
    private ContactRepository contactRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public ContactDTO addContact(ContactDTO dto) {

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Contact contact = new Contact();

        contact.setSubject(dto.getSubject());
        contact.setMessage(dto.getMessage());
        contact.setContactDate(LocalDate.now());

        contact.setUser(user);

        Contact savedContact = contactRepository.save(contact);

        ContactDTO responseDto = new ContactDTO();

        responseDto.setSubject(savedContact.getSubject());
        responseDto.setMessage(savedContact.getMessage());
        responseDto.setUserId(savedContact.getUser().getUserId());

        return responseDto;
    }

    @Override
    public ContactDTO updateContact(Long contactId, ContactDTO dto) {

        Contact contact = contactRepository.findById(contactId)
                .orElseThrow(() -> new RuntimeException("Contact not found"));

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        contact.setSubject(dto.getSubject());
        contact.setMessage(dto.getMessage());
        contact.setContactDate(LocalDate.now());

        contact.setUser(user);

        Contact updatedContact = contactRepository.save(contact);

        ContactDTO responseDto = new ContactDTO();

        responseDto.setSubject(updatedContact.getSubject());
        responseDto.setMessage(updatedContact.getMessage());
        responseDto.setUserId(updatedContact.getUser().getUserId());

        return responseDto;
    }

    @Override
    public ContactDTO getContactById(Long contactId) {

        Contact contact = contactRepository.findById(contactId)
                .orElseThrow(() -> new RuntimeException("Contact not found"));

        ContactDTO dto = new ContactDTO();

        dto.setSubject(contact.getSubject());
        dto.setMessage(contact.getMessage());

        if (contact.getUser() != null) {
            dto.setUserId(contact.getUser().getUserId());
        }

        return dto;
    }

    @Override
    public List<ContactDTO> getAllContacts() {

        List<Contact> contacts = contactRepository.findAll();

        List<ContactDTO> dtoList = new ArrayList<>();

        for (Contact contact : contacts) {

            ContactDTO dto = new ContactDTO();

            dto.setSubject(contact.getSubject());
            dto.setMessage(contact.getMessage());

            if (contact.getUser() != null) {
                dto.setUserId(contact.getUser().getUserId());
            }

            dtoList.add(dto);
        }

        return dtoList;
    }

    @Override
    public void deleteContact(Long contactId) {

        contactRepository.deleteById(contactId);

    }
}