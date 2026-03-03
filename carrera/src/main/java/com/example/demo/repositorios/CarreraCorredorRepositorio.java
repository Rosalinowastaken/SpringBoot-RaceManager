package com.example.demo.repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.dtos.CorredorDTO;
import com.example.demo.modelos.Carrera;
import com.example.demo.modelos.CarreraCorredor;
import com.example.demo.modelos.Corredor;

@Repository
public interface CarreraCorredorRepositorio extends CrudRepository<CarreraCorredor, Long>{
	 
	@Query("SELECT cc.corredor FROM CarreraCorredor cc WHERE cc.carrera.nombre = ?1 ORDER BY cc.tiempo ASC")
	 List<Corredor> findByCarreraNombreAsc(String nombreCarrera);

	long countByCarrera(Carrera carrera);

	boolean existsByCarreraAndCorredor(Carrera carrera, Corredor corredor);

}
