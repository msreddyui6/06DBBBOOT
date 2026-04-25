package com.capmtrainings.dbboot.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.capmtrainings.dbboot.entities.Address;

@Component
public class AddressService {

    @Autowired
    IAddressPersistence addressDB;

    //get All Addresses- return a internal table of all the addresses

    public List<Address> getAllAddresses() {
        return addressDB.findAll();
    }

    public Optional<Address> readAddressByID(String id) {
        return addressDB.findById(id);
    }

    public Address createAddress(Address newAddress) {
        if ("USA".equalsIgnoreCase(newAddress.getCountry())) {
            throw new IllegalArgumentException("Country cannot be USA");
        }
        return addressDB.save(newAddress);
    }

}
