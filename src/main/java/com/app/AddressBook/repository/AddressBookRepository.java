package com.app.AddressBook.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.AddressBook.model.AddressBook;

public interface AddressBookRepository extends JpaRepository<AddressBook, Long>{

}
