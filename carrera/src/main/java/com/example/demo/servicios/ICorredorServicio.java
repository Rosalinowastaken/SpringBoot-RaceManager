package com.example.demo.servicios;

import java.util.List;
import java.util.Optional;

import com.example.demo.dtos.CarreraCorredorCompletoDTO;
import com.example.demo.dtos.CarreraDTO;
import com.example.demo.dtos.CorredorDTO;
import com.example.demo.modelos.Carrera;
import com.example.demo.modelos.Corredor;

public interface ICorredorServicio {

	//El sistema debe pedir el dni del corredor, si éste no se encuentra en
	//la BBDD deberá de pedir el resto de los datos
	//saber si el corredor existe
	Optional<CorredorDTO> findById(String dni);
	
	//si noe xsite, crearlo
	boolean crearCorredor(Corredor corredor);
	
	//carreras en las que no esta isncrito un corredor y tieen plazas libres
	List<CarreraDTO> listarCarrerasDisponibles(String dni);
	
	//...el corredor será inscrito en la carrera y se le asignará un número de dorsal correlativo.”
	int registrarCorredor(CarreraCorredorCompletoDTO cccDTO);
	
	List<CorredorDTO> findAllDTO();

	Iterable<Corredor> findAll();
}
