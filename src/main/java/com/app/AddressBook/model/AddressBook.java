package com.app.AddressBook.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.*;

@Entity
public class AddressBook {
	 
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	 private long id;
	 @Id    ///adding @Id annotation to make addressBook name unique and not null.
	 private String name;
	 
	 public long getId() {
		return id;
	}

	 public void setId(long id) {
		 this.id = id;
	 }

	 public List<Contact> getContacts() {
		 return contacts;
	 }

	 public void setContacts(List<Contact> contacts) {
		 this.contacts = contacts;
	 }

	 public String getName() {
		return name;
	}

	 public void setName(String name) {
		 this.name = name;
	 }

	 @JsonManagedReference
	 @OneToMany(mappedBy="addressBook",cascade=CascadeType.ALL)
	 private List<Contact>contacts;
	
}
