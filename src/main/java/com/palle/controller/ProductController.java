package com.palle.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.palle.entity.Product;
import com.palle.service.ProductService;

@RestController
@RequestMapping("/myapp")
public class ProductController {

	@Autowired
	private ProductService service;
	
	//REST API -Insert
	
	@PostMapping("/insert")
	public Product insertData(@RequestBody Product p) {
	    return service.insertData(p);
	}
	//rest api to read all data
	@GetMapping("/readall")
	public List<Product> readAll(){
		return service.readAllProduct();
	}
	
	//rest api to read one product
	@GetMapping("/readone/{id}")
	public Optional<Product> readOne(@PathVariable int id){
		Optional<Product> oneProduct=service.readOneProduct(id);
		return oneProduct;
	}
	@PutMapping("/update/{id}")
	public Product updateProduct(@PathVariable int id, @RequestBody Product newProduct) {
		Product updateproduct=service.updateProduct(id, newProduct);
		return updateproduct;
	}
	
	//for deleting product
	
	@DeleteMapping("/delete/{id}")
	public String deleteProduct(@PathVariable int id) {
		return service.deleteProduct(id);
	}
}
