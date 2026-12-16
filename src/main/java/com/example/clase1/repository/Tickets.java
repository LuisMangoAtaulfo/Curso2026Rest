package com.example.clase1.repository;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Recibos")
public class Tickets {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	private String descripcion;

	public Tickets() {}
	public Tickets(String name, String descripcion) {
		super();
		this.name = name;
		this.descripcion = descripcion;
	}
	public Long getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public String getDescripcion() {
		return descripcion;
	}
	
	
	
	
}
