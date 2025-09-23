package com.ty.SpringBootPostman.dao;

import org.springframework.data.repository.CrudRepository;

import com.ty.SpringBootPostman.Controller.Car;

public interface Cardao extends CrudRepository<Car, Integer>{

}
