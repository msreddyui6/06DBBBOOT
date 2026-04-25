package com.capmtrainings.dbboot.service;

import org.springframework.data.jpa.repository.JpaRepository;

import com.capmtrainings.dbboot.entities.Address;

public interface IAddressPersistence extends JpaRepository<Address, String> {

}
