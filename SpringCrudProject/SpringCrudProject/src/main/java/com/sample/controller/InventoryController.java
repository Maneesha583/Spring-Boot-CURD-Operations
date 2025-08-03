package com.sample.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sample.entity.Product;
import com.sample.service.InventoryService;

@RestController
@RequestMapping("/app")
public class InventoryController {
	
	//controller needs service dependency
	@Autowired
	private InventoryService service;
	
	//web services/rest API
	//1.web service for insert
	
	@PostMapping("/insert")
	public ResponseEntity<Product> saveData(@RequestBody Product p)
	{
		Product p1 = service.saveData(p);
		return ResponseEntity.ok(p1);
	}
	
	//2.web service for read all products
	@GetMapping("/readall")
     public List<Product> readAllProducts() {
		List<Product> allProducts = service.readAllProducts();
		return allProducts;
       }
	
	//ReadOne product
	@GetMapping("/readone/{pno}")
	public Optional<Product> readOne( @PathVariable int pno) {
		Optional<Product> one = service.readOne(pno);
		return one;
	}
	
	
	//3.web service for delete a product
	@DeleteMapping("/delete/{pno}")
	public void deleteOneProduct(@PathVariable int pno) {
		service.deleteproduct(pno);
	}
	
	//4.web service for delete a product
	@PutMapping("/update/{pno}")
	public Product updateProduct(@PathVariable int pno,@RequestBody Product np) {
		Product updateProduct = service.updateProduct(pno, np);
		return updateProduct;
	}
	
}
