package com.app.AddressBook.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.app.AddressBook.model.Contact;
public interface ContactRepository extends JpaRepository<Contact,Long>{
	
}
