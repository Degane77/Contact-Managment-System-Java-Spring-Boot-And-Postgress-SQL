package com.Contact_managment.contact.repository;

import com.Contact_managment.contact.entity.Contact;
import com.Contact_managment.contact.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ContactRepository extends JpaRepository<Contact, Long> {
    List<Contact> findAllByUser(User user);
    @org.springframework.data.jpa.repository.Query("SELECT c FROM Contact c WHERE c.user = :user AND (LOWER(c.name) LIKE %:query% OR LOWER(c.email) LIKE %:query% OR LOWER(c.phone) LIKE %:query%)")
    java.util.List<Contact> findByUserAndQuery(@org.springframework.data.repository.query.Param("user") com.Contact_managment.contact.entity.User user, @org.springframework.data.repository.query.Param("query") String query);
} 