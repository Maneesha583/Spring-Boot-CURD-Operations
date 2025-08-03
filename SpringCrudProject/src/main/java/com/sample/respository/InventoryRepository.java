package com.sample.respository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sample.entity.Product;

@Repository
public interface InventoryRepository extends JpaRepository<Product, Integer>{
	
	

}

