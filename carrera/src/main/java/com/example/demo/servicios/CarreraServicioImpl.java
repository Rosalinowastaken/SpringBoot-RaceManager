package com.example.demo.servicios;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dtos.CarreraConPCDTO;
import com.example.demo.dtos.CarreraDTO;
import com.example.demo.dtos.CorredorDTO;
import com.example.demo.modelos.Carrera;
import com.example.demo.modelos.CarreraCorredor;
import com.example.demo.modelos.Corredor;
import com.example.demo.repositorios.CarreraCorredorRepositorio;
import com.example.demo.repositorios.CarreraRepostorio;
import com.example.demo.utilidades.DtoConverter;

@Service
public class CarreraServicioImpl implements ICarreraServicio {
	
	@Autowired private DtoConverter dtoconverter;
	@Autowired private CarreraRepostorio carreraDAO;
	@Autowired private CarreraCorredorRepositorio carreracorredorDAO;

	@Override
	public Optional<CarreraDTO> findRaceByNombre(String name) {
		// TODO Auto-generated method stub
		return carreraDAO.findById(name)
				.map( c -> dtoconverter.map(c, CarreraDTO.class));
	}

	@Override
	public CarreraDTO carreraMasAntigua() {
		// TODO Auto-generated method stub
		return dtoconverter.map(carreraDAO.findCarreraMasAntigua(), CarreraDTO.class);
	}

	@Override
	public List<CorredorDTO> listarCorredoresPorTIempo() {
		// TODO Auto-generated method stub
		//ahcer que la querie obtenga solo el nombre
		CarreraDTO carreraAntigua = carreraMasAntigua();

        return dtoconverter.mapAll(carreracorredorDAO.findByCarreraNombreAsc(carreraAntigua.getNombre()), CorredorDTO.class);
        		

        /*
        return resultados.stream()
                .map(CarreraCorredor::getCorredor)
                .collect(Collectors.toList());
         */
	}
	
	@Override
	public List<CarreraDTO> findAllDTO() {
		// TODO Auto-generated method stub
		return dtoconverter.
					mapAll((List<Carrera>) carreraDAO.findAll(), 
							CarreraDTO.class);
	}
	
	@Override
	public List<CarreraDTO> carrerasDisponiblesPorCorredor(String dni) {		
		return dtoconverter.mapAll(
				carreraDAO.findCarrerasDisponiblesParaCorredor(dni), 
				CarreraDTO.class);
	}
	
	@Override
	public boolean insertar(CarreraConPCDTO carrera) {
		// TODO Auto-generated method stub
		boolean exito = false;
		
		if (!carreraDAO.existsById(carrera.getNombre())) {
			carreraDAO.save(dtoconverter.map(carrera, Carrera.class));
			exito = true;
		}
			
		
		return exito;
	}

	@Override
	public Iterable<Carrera> findAll() {
		// TODO Auto-generated method stub
		return carreraDAO.findAll();
	}
	
	

}
