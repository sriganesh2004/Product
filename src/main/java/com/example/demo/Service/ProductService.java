package com.example.demo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.DAO.ProductDAO;
import com.example.demo.Entity.ProductEntity;

@Service
public class ProductService {
	@Autowired
	private ProductDAO dao;

	public String getproductname(List<ProductEntity> a) {

		return dao.getproductname(a);
	}

	

	public List<ProductEntity> getproductprice() {
		return dao.getproductprice();
	}



}
