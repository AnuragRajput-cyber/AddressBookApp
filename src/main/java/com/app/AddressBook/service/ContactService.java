package com.app.AddressBook.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.app.AddressBook.controller.ContactController;
import com.app.AddressBook.model.Contact;
import com.app.AddressBook.repository.ContactRepository;

@Service
public class ContactService {
	@Autowired
	private ContactRepository repository;
	
	public Contact addContact(Contact contact) {
		Optional<Contact>existing=repository.findByPhoneNumber(contact.getPhoneNumber());
		if(existing.isPresent()) {
			throw new RuntimeException("Contact already Present");
		}else {
			return repository.save(contact);
		}
	}
	public List<Contact> getAllContacts(){
		return repository.findAll();
	}
	//update By id
	public Contact updateById(Long id,Contact updatedContact) {
		Contact existing=repository.findById(id).orElseThrow(()->new RuntimeException("Contact Not found!"));
		existing.setFirstName(updatedContact.getFirstName());
	    existing.setLastName(updatedContact.getLastName());
	    existing.setAddress(updatedContact.getAddress());
	    existing.setCity(updatedContact.getCity());
	    existing.setState(updatedContact.getState());
	    existing.setZip(updatedContact.getZip());
	    existing.setPhoneNumber(updatedContact.getPhoneNumber());
	    existing.setEmail(updatedContact.getEmail());
	    return repository.save(existing);
	}
	
	public void deleteById(Long id) {
		Contact existing=repository.findById(id).orElseThrow(()->new RuntimeException("Contact Not Found!"));
		repository.delete(existing);
	}
}
