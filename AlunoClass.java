package com.controle_escolar.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class AlunoClass {

	@Id
	@GeneratedValue (strategy = GenerationType.IDENTITY)
	private Long Id;
	private String nome;
	private String email;
	private int data_nasc;
	
	public AlunoClass () {
		
	}
	public AlunoClass ( String nome, String email, int data_nac) {
		this.nome = nome;
		this.email = email;
		this.data_nasc = data_nasc;
	}
	public String getnome() {
		return nome;
		
	}
	public String getemail() {
		return email;
	}
	public int getdata_nasc() {
		return data_nasc;
		
	}
	public Long getId() {
		return Id;
	}
}
