package com.Contact_managment.contact.controller;

import com.Contact_managment.contact.entity.Contact;
import com.Contact_managment.contact.entity.User;
import com.Contact_managment.contact.service.ContactService;
import com.Contact_managment.contact.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/contacts/search")
public class SearchController {
    @Autowired
    private ContactService contactService;
    @Autowired
    private UserService userService;

    @GetMapping
    public String searchContacts(@RequestParam("query") String query, @AuthenticationPrincipal UserDetails userDetails, Model model) {
        Optional<User> user = userService.findByEmail(userDetails.getUsername());
        List<Contact> results = user.map(u -> contactService.searchContacts(query, u)).orElse(List.of());
        model.addAttribute("results", results);
        return "search";
    }
} 