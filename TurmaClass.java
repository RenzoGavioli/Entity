package com.controle_escolar.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class TurmaClass {
	
	@Id
	@GeneratedValue (strategy = GenerationType.IDENTITY)
	
	private Long Id;
	private int codigo;
	private int ano;
	private String periodo;
	
	public TurmaClass () {
		
	}
	
	public TurmaClass (int codigo, int ano, String periodo) {
		this.codigo = codigo;
		this.ano = ano;
		this.periodo = periodo;
		
	}
	public int getcodigo () {
		return codigo;
	}
	
	public int getano () {
		return ano;
	}
	public String getperiodo () {
		return periodo;
	}
	public Long getId () {
		return Id;
	}

}
