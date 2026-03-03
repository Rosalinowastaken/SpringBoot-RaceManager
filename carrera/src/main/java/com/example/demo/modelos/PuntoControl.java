package com.example.demo.modelos;

import java.util.Optional;

import io.micrometer.common.lang.NonNull;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)

@Entity
public class PuntoControl {

	@NonNull
	@EqualsAndHashCode.Include
	@Id
	private Float km;
	@Column(length = 20, unique = true)
	private String juez;
	@ManyToOne(fetch = FetchType.EAGER, optional = true)
	private Corredor primero;
	
	private int tiempo;
	

}
