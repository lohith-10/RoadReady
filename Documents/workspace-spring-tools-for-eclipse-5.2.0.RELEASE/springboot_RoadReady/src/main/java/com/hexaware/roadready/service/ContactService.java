package com.hexaware.roadready.service;

import java.util.List;

import com.hexaware.roadready.dto.ContactDTO;

public interface ContactService {

    ContactDTO addContact(ContactDTO dto);

    ContactDTO updateContact(Long contactId, ContactDTO dto);

    ContactDTO getContactById(Long contactId);

    List<ContactDTO> getAllContacts();

    void deleteContact(Long contactId);

}