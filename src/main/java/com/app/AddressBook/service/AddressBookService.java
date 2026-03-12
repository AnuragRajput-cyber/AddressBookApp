package com.app.AddressBook.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.AddressBook.model.AddressBook;
import com.app.AddressBook.model.Contact;
import com.app.AddressBook.repository.AddressBookRepository;
import com.app.AddressBook.repository.ContactRepository;

@Service
public class AddressBookService {

	@Autowired
	AddressBookRepository addressBookRepository;
	
	@Autowired
	ContactRepository contactRepository;
	public AddressBook addAddressBook(AddressBook addressBook) {
		return addressBookRepository.save(addressBook);
	}
	
	public Contact addContactToAddressBook(Long id,Contact contact) {
		AddressBook addressBook=addressBookRepository.findById(id).orElseThrow(()->new RuntimeException("AddressBook Not found!"));
		contact.setAddressBook(addressBook);
		return contactRepository.save(contact);
	}
}
