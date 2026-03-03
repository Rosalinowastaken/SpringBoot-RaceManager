package com.example.demo.repositorios;

import java.util.List;
import java.util.Optional;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.dtos.CorredorDTO;
import com.example.demo.modelos.Corredor;

@Repository
public interface CorredorRepositorio extends CrudRepository<Corredor, String> {
	
	Optional<Corredor> findByDni(String dni);
	

}
