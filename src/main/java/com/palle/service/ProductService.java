package com.palle.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.palle.entity.Product;
import com.palle.repository.ProductRepository;

@Service
public class ProductService {
	@Autowired
	private ProductRepository repository;
	
	//Insert product data

	public Product insertData(Product p) {
		
		return repository.save(p);
	}
	public List<Product> readAllProduct(){
		return repository.findAll();
	}
		public Optional<Product> readOneProduct(int id){
			Optional<Product> byId=repository.findById(id);
			return byId;
		}
		
		//updating
		public Product updateProduct(int id,Product newProduct) {
			Optional<Product> opt=repository.findById(id);
			Product existingProduct = null;
			if(opt.isPresent()) {
				existingProduct=opt.get();
				String productName=newProduct.getProductName();
				existingProduct.setProductName(productName);
				existingProduct.setProductQuality(newProduct.getProductQuality());
				existingProduct.setProductPrice(newProduct.getProductPrice());
				repository.save(existingProduct);
				
			}
			return existingProduct;
		}
		
		public String deleteProduct(int id) {
			Optional<Product> opt=repository.findById(id);
			if(opt.isPresent()) {
				Product product=opt.get();
				repository.delete(product);
				return "Product with id:"+id + " is deld";
			}
			return "Product with id: " +id + " doesnt exist";
			
		}
	}


