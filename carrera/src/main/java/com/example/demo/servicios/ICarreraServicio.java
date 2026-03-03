package com.example.demo.servicios;

import java.util.List;
import java.util.Optional;

import com.example.demo.dtos.CarreraConPCDTO;
import com.example.demo.dtos.CarreraDTO;
import com.example.demo.dtos.CorredorDTO;
import com.example.demo.modelos.Carrera;
import com.example.demo.modelos.Corredor;

public interface ICarreraServicio {
	

	//“El sistema solicita el nombre de la carrera y a continuación solicita el tiempo...”
	//“En el caso de no existir el nombre de la carrera se mostrará un mensaje de error.”
	Optional<CarreraDTO> findRaceByNombre(String name);
	
	
	//“Listar por orden de llegada los corredores de la carrera más antigua... primero el que menor tiempo haya realizado.”
	CarreraDTO carreraMasAntigua();
	List<CorredorDTO> listarCorredoresPorTIempo();
	
	
	
	List<CarreraDTO> findAllDTO ();


	List<CarreraDTO> carrerasDisponiblesPorCorredor(String dni);


	boolean insertar(CarreraConPCDTO ca1);


	Iterable<Carrera> findAll();

	

}
