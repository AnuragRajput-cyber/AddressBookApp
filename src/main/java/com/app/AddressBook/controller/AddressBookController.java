package com.app.AddressBook.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.AddressBook.model.AddressBook;
import com.app.AddressBook.model.Contact;
import com.app.AddressBook.service.AddressBookService;

@RestController
@RequestMapping("/addressbooks")
public class AddressBookController {
	@Autowired
	AddressBookService service;
	@PostMapping
	public AddressBook addAddressBook(@RequestBody AddressBook addressBook) {
		return service.addAddressBook(addressBook);
	}
	
	@PostMapping("/{addressBookId}/contacts")
	public Contact addContactToAddressBook(@PathVariable long addressBookId,@RequestBody Contact contact) {
		return service.addContactToAddressBook(addressBookId, contact);
	}
}
