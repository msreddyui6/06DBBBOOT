package com.capmtrainings.dbboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.capmtrainings.dbboot.entities.Address;
import com.capmtrainings.dbboot.service.AddressService;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;




@RestController
public class AddressController {

    @Autowired
    AddressService AddressSrv;

    @RequestMapping("/address")
    public List<Address> getAllAddresses(@RequestParam String param) {
        return AddressSrv.getAllAddresses();
    }

    @RequestMapping("/address/{id}")
    public Address readAddresByIDA(@PathVariable String id) {
        return AddressSrv.readAddressByID(id).orElse(null);
    }
    

    @PostMapping("/address")
    public Address createAddresses(@RequestBody Address entity) {
        
        
        return AddressSrv.createAddress(entity);
    }
    
    

}
