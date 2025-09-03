package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.ProductEntity;
import com.example.demo.Service.ProductService;

@RestController
@RequestMapping(value="/cris")
public class ProductController {
	@Autowired
	private ProductService service;

	@PostMapping(value="/getproduct")
	public String getproductname(@RequestBody List<ProductEntity> a) {
		return service.getproductname(a);
	}
	
	@GetMapping(value="/getall")
	public List<ProductEntity>getproductprice(){
		return service.getproductprice();
	}

}
