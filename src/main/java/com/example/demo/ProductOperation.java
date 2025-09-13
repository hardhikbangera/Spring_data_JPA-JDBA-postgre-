package com.example.demo;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class ProductOperation {
	List<Product> list = new ArrayList<>();

	@Autowired
	HomeRepository repo;

	public void addlist(Product p) {
		repo.save(p);
		
	}

	@GetMapping("/products")
	public List<Product> find() {
		return repo.findAll();
	}
	
	@GetMapping("/products/id/{added}")
	public Product find(@PathVariable(value = "added") int id) {
		Optional<Product> product= repo.findById(id);
		return product.orElse(null);
	}
	@GetMapping("/products/name/{here}")
	public Product find(@PathVariable(value = "here") String name) {
		return repo.findByName(name);
		
		
	}
}
