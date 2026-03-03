package com.example.demo.repositorios;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.dtos.CarreraDTO;
import com.example.demo.modelos.Carrera;

@Repository
public interface CarreraRepostorio extends CrudRepository<Carrera, String> {
	Optional<Carrera> findByNombre(String nombre);
	
	@Query(value = "SELECT * FROM carrera ORDER BY fecha ASC LIMIT 1", nativeQuery = true)
    Carrera findCarreraMasAntigua();
	
    @Query("""
            SELECT c FROM Carrera c
            WHERE c.cupo > (
                SELECT COUNT(cc) FROM CarreraCorredor cc WHERE cc.carrera.nombre = c.nombre
            )
            AND c NOT IN (
                SELECT cc.carrera FROM CarreraCorredor cc WHERE cc.corredor.dni = ?1
            )
        """)
        List<Carrera> findCarrerasDisponiblesParaCorredor(String dni);
	
	@Query("SELECT COUNT (*) FROM CarreraCorredor cc WHERE cc.carrera.nombre = ?1")
	int cuantosInscritos (String nombre);


}
