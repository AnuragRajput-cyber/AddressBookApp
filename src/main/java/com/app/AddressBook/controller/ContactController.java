package com.app.AddressBook.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.AddressBook.model.Contact;
import com.app.AddressBook.service.ContactService;



@RestController //controller
@RequestMapping("/contacts")
public class ContactController {
	@Autowired    //mark this as it will use dependency injection
	ContactService service;
	
	@PostMapping
	public Contact addContact(@RequestBody Contact contact){    //JSON -> java Object
	    return service.addContact(contact);
	}
	//update by id
	@PutMapping("/{id}")
	public Contact updateById(@PathVariable Long id,@RequestBody Contact updateContact) {
		return service.updateById(id, updateContact);
	}
	@DeleteMapping("/{id}")
	public String deleteById(@PathVariable Long id) {
		service.deleteById(id);
		return "Contact deleted Successfullly of id:"+id;
	}
	@GetMapping
	public List<Contact> getAllContacts() {
		return service.getAllContacts();
	}
}
