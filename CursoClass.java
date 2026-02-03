package com.controle_escolar.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class CursoClass {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long Id;
	private String nome;
	private int carga_h;
	private String descricao;

	public CursoClass () {
		
	}
	
	public CursoClass (String nome, int carga_h, String descricao) {
		this.nome = nome;
		this.carga_h = carga_h;
		this.descricao = descricao;
	}
	public String getnome() {
		return nome;
	}
	public int getcarga_h () {
		return carga_h;
	}
	public String getdescricao () {
		return descricao;
	}
	public Long getId () {
		return Id;
	}
}

