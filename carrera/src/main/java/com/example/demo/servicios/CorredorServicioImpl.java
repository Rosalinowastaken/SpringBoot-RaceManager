package com.example.demo.servicios;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dtos.CarreraCorredorCompletoDTO;
import com.example.demo.dtos.CarreraDTO;
import com.example.demo.dtos.CorredorDTO;
import com.example.demo.errores.RollBackException;
import com.example.demo.modelos.Carrera;
import com.example.demo.modelos.CarreraCorredor;
import com.example.demo.modelos.Corredor;
import com.example.demo.repositorios.CarreraCorredorRepositorio;
import com.example.demo.repositorios.CarreraRepostorio;
import com.example.demo.repositorios.CorredorRepositorio;
import com.example.demo.utilidades.DtoConverter;

import jakarta.transaction.Transactional;

@Service
public class CorredorServicioImpl implements ICorredorServicio {
	
	@Autowired private DtoConverter dtocovnerter;
	@Autowired private CorredorRepositorio corredorDAO;
	@Autowired private CarreraRepostorio carreraDAO;
	@Autowired private CarreraCorredorRepositorio carreracorredorDAO;
	@Override
	public Optional<CorredorDTO> findById(String dni) {
		// TODO Auto-generated method stub
		return corredorDAO.findById(dni)
				.map(cr -> dtocovnerter.map(cr, CorredorDTO.class))
;				
	}
	@Override
	public boolean crearCorredor(Corredor corredor) {
		// TODO Auto-generated method stub
		boolean exito = false;
	    if (!corredorDAO.existsById(corredor.getDni())) {
	        exito = true;
	        corredorDAO.save(corredor);
	    }
	    return exito;
	}
	@Override
	public List<CarreraDTO> listarCarrerasDisponibles(String dni) {
		// TODO Auto-generated method stub
		return dtocovnerter.mapAll(carreraDAO.findCarrerasDisponiblesParaCorredor(dni), CarreraDTO.class);
	}
	
	//utlizar rollback y transactional
    @Override
    @Transactional(rollbackOn = RollBackException.class)
    public int registrarCorredor(CarreraCorredorCompletoDTO cccDTO ) {

    	int dorsal = -1;
    	CarreraCorredor cc;
    	Corredor corredor = dtocovnerter.map(cccDTO.getCorredor(), Corredor.class);
    	Optional<Carrera> carrera = carreraDAO.findById(cccDTO.getCarreraNombre());
    	
    	if(!corredorDAO.existsById(corredor.getDni())) {
    		corredorDAO.save(corredor);
    		
    		if(carrera.isPresent())
    			if(carreraDAO.cuantosInscritos(carrera.get().getNombre()) < carrera.get().getCupo())
    				if(carreraDAO.findCarrerasDisponiblesParaCorredor(corredor.getDni()).contains(carrera.get()))
    				{
    					dorsal = carreraDAO.cuantosInscritos(carrera.get().getNombre()) + 1;
    					
    					cc = CarreraCorredor.builder()
    							.carrera(carrera.get())
    							.corredor(corredor)
    							.dorsal(dorsal)
    							.build();
    					carreracorredorDAO.save(cc);
    				}
    				else
    					throw new RollBackException("corredor isncirot ya en al carrera " + carrera.get().getNombre());
    			else
    				throw new RollBackException("Carrera con cupo lleno. Cupo actual: " + carrera.get().getCupo());
    		else
    			throw new RollBackException("la carrera " + carrera.get().getNombre() + "no exste ");
    		
    	System.out.println(corredor.getDni() + " | " + carrera.get().getNombre() + " no existe " );
    	
    	}
    	return dorsal;
    }
	@Override
	public List<CorredorDTO> findAllDTO() {
		// TODO Auto-generated method stub
		return dtocovnerter.mapAll((List<Corredor>) corredorDAO.findAll(), CorredorDTO.class);
	}
	@Override
	public Iterable<Corredor> findAll() {
		// TODO Auto-generated method stub
		return corredorDAO.findAll();
	}

	
	

}
