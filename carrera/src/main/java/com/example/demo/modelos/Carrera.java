package com.example.demo.modelos;

import java.time.LocalDate;
import java.util.Set;

import io.micrometer.common.lang.NonNull;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)

@Entity
public class Carrera {
	
	@NonNull
	@EqualsAndHashCode.Include
	@Id
	private String nombre;
	private int cupo;
	private LocalDate fecha;
	@OneToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
	private Set<PuntoControl> pcs;
	
	
}
