package com.Contact_managment.contact.service;

import com.Contact_managment.contact.entity.Contact;
import com.Contact_managment.contact.entity.User;
import com.Contact_managment.contact.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ContactService {
    @Autowired
    private ContactRepository contactRepository;

    public Contact addContact(Contact contact) {
        return contactRepository.save(contact);
    }

    public List<Contact> getContactsByUser(User user) {
        return contactRepository.findAllByUser(user);
    }

    public Optional<Contact> getContactById(Long id) {
        return contactRepository.findById(id);
    }

    public Contact updateContact(Contact contact) {
        return contactRepository.save(contact);
    }

    public void deleteContact(Long id) {
        contactRepository.deleteById(id);
    }

    public List<Contact> getAllContacts() {
        return contactRepository.findAll();
    }

    public List<Contact> searchContacts(String query, User user) {
        return contactRepository.findByUserAndQuery(user, query.toLowerCase());
    }
} 