package com.capmtrainings.dbboot.service;
import com.capmtrainings.dbboot.entities.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IVendorPersistence extends JpaRepository<Vendor, String> {

}
