package com.ty.SpringBootPostman.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.ty.SpringBootPostman.dao.Cardao;

@Controller
public class CarService {
	@Autowired
	private Cardao dao;
	
	public List<Car> getAllCar(){
		List<Car> car=(List<Car>)dao.findAll();
		return car;
	}
	
	public Car addCar(Car c) {
		Car result =dao.save(c);
		return result;
		
	}
	
	public void deleteCar(int id) {
		dao.deleteById(id);
		
	}

	
	public Car updateCar (Car car1,int cid) {
		car1.setId(cid);
		dao.save(car1);
		return car1;
	}
}
