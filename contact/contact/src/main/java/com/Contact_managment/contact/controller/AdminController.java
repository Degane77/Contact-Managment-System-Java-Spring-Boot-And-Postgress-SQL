package com.Contact_managment.contact.controller;

import com.Contact_managment.contact.entity.Contact;
import com.Contact_managment.contact.entity.User;
import com.Contact_managment.contact.service.ContactService;
import com.Contact_managment.contact.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/admin/users")
public class AdminController {
    @Autowired
    private UserService userService;
    @Autowired
    private ContactService contactService;

    @GetMapping
    public String listUsers(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        return "admin-users";
    }

    @GetMapping("/contacts")
    public String listAllContacts(Model model) {
        model.addAttribute("contacts", contactService.getAllContacts());
        return "admin-contacts";
    }

    @GetMapping("/add")
    public String showAddUserForm(Model model) {
        model.addAttribute("user", new User());
        return "admin-user-form";
    }

    @PostMapping("/add")
    public String addUser(@ModelAttribute User user) {
        userService.registerUser(user);
        return "redirect:/admin/users";
    }

    @GetMapping("/edit/{id}")
    public String showEditUserForm(@PathVariable Long id, Model model) {
        User user = userService.getAllUsers().stream().filter(u -> u.getId().equals(id)).findFirst().orElse(null);
        model.addAttribute("user", user);
        return "admin-user-form";
    }

    @PostMapping("/edit/{id}")
    public String editUser(@PathVariable Long id, @ModelAttribute User user) {
        user.setId(id);
        userService.registerUser(user);
        return "redirect:/admin/users";
    }

    @PostMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.deleteUserById(id);
        return "redirect:/admin/users";
    }

    @GetMapping("/contacts/add")
    public String showAddContactForm(Model model) {
        model.addAttribute("contact", new Contact());
        return "admin-contact-form";
    }

    @PostMapping("/contacts/add")
    public String addContact(@ModelAttribute Contact contact) {
        contactService.addContact(contact);
        return "redirect:/admin/users/contacts";
    }

    @GetMapping("/contacts/edit/{id}")
    public String showEditContactForm(@PathVariable Long id, Model model) {
        Contact contact = contactService.getContactById(id).orElse(null);
        model.addAttribute("contact", contact);
        return "admin-contact-form";
    }

    @PostMapping("/contacts/edit/{id}")
    public String editContact(@PathVariable Long id, @ModelAttribute Contact contact) {
        contact.setId(id);
        contactService.updateContact(contact);
        return "redirect:/admin/users/contacts";
    }

    @PostMapping("/contacts/delete/{id}")
    public String deleteContact(@PathVariable Long id) {
        contactService.deleteContact(id);
        return "redirect:/admin/users/contacts";
    }
} 