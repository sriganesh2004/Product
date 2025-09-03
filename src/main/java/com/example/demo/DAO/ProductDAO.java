package com.example.demo.DAO;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.demo.Entity.ProductEntity;
import com.example.demo.Repository.ProductRepository;

@Repository
public class ProductDAO {
	@Autowired
	private ProductRepository repository;

	public String getproductname(List<ProductEntity> a) {
		repository.saveAll(a);
		return "Saved Successfully";
	}

	

	public List<ProductEntity> getproductprice() {
		return repository.findAll();
	}



	

}
