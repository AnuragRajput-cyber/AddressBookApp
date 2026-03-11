package com.app.AddressBook.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.AddressBook.model.Contact;
import com.app.AddressBook.repository.ContactRepository;

@Service
public class ContactService {


	@Autowired
	private ContactRepository repository;
	
	public Contact addContact(Contact contact) {
		return repository.save(contact);
	}
	
	public List<Contact> getAllContacts(){
		return repository.findAll();
	}
	
}
