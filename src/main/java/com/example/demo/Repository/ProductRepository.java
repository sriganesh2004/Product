package com.example.demo.Repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.Entity.ProductEntity;



public interface ProductRepository extends JpaRepository<ProductEntity,Integer> {

	
//	@Query("Select e from product where productprice = ? ")
	//List<ProductEntity> findAll(int a);

	
	
	

}
