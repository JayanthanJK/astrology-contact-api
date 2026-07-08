package com.example.contactapi.controller;

import com.example.contactapi.model.Contact;
import com.example.contactapi.repository.ContactRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
public class ContactController {

    private final ContactRepository repo;

    public ContactController(ContactRepository repo) {
        this.repo = repo;
    }

   @PostMapping("/contact")
public Contact save(@RequestBody Contact contact) {

    System.out.println("Received Contact:");
    System.out.println("Name: " + contact.getFname());
    System.out.println("Mobile: " + contact.getMobile());

    return repo.save(contact);
}

    @GetMapping("/contact")
    public List<Contact> getAllContacts() {
        return repo.findAll();
    }
    @DeleteMapping("/contact/{id}")
public String deleteContact(@PathVariable int id) {
    repo.deleteById(id);
    return "Contact deleted successfully";
}
}   