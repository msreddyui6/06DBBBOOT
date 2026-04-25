package com.capmtrainings.dbboot.service;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.capmtrainings.dbboot.entities.*;

@Component
public class VendorService {
   @Autowired
    IVendorPersistence vendorDB;  

    

    //get All Vendors- return a internal table of all the vendors
    public  List< Vendor> getAllVendors() {
       // fires select * from vendors and return the result as list of vendor objects
        return vendorDB.findAll();
    }

    // read single vendor by KEY - read table itab with key and return the value

    public Optional<Vendor> readVendorByID(String vendorId) {
       
        return vendorDB.findById(vendorId);
    }

    // Add new record to vendors - Append wa to itab

    public Vendor createVendor(Vendor newVendor) {
     
        
        return vendorDB.save(newVendor);
    }

    public Vendor updateVendorByID(String vendorId, Vendor vendorData) {
        // read the id
        Optional<Vendor> vendorFound = vendorDB.findById(vendorId);   
        if (vendorFound.isPresent()) {
            Vendor vendor = vendorFound.get();
            vendor.setCompanyName(vendorData.getCompanyName());
            return vendorDB.save(vendor);
        } else {
            return null;
        }
    }

    public String deleteVendorByID(String vendorId) {
        vendorDB.deleteById(vendorId);
        return "Deleted vendor with ID: " + vendorId;
    }

    public List<Vendor> getVendorByCompanyName(String companyName) {
        return vendorDB.findByCompanyName(companyName);
    }

    public List<Vendor> getVendorByEmail(String email) {
        return vendorDB.findByEmail(email);
    }

}

