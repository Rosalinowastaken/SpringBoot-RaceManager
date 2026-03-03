package com.example.demo.servicios;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dtos.PuntoControlDTO;
import com.example.demo.modelos.PuntoControl;
import com.example.demo.repositorios.PuntoControlRepostorio;
import com.example.demo.utilidades.DtoConverter;

@Service
public class PuntoControlServicioImpl implements IPuntoControlServicio{
	
	@Autowired DtoConverter dtocovnerter;
    @Autowired
    private PuntoControlRepostorio pcDAO;

	@Override
	public boolean crearPC(PuntoControlDTO pcDTO) {
		// TODO Auto-generated method stub
		boolean exito = false;
		if(!pcDAO.existsById(pcDTO.getKm())) {
			exito = true;
			pcDAO.save(dtocovnerter.map(pcDTO, PuntoControl.class));
		}
		return exito;
	}

	@Override
	public Optional<PuntoControlDTO> obtenerPorKm(Float km) {
		// TODO Auto-generated method stub
		return pcDAO.findById(km).map( pc -> dtocovnerter.map(pc, PuntoControlDTO.class));
	}

}
