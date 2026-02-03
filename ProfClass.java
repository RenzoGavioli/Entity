package com.controle_escolar.entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Entity;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ProfClass {

	@Id
	@GeneratedValue (strategy = GenerationType.IDENTITY)
	
	private String nome;
	private String email;
	private String especialidade;
	private Long Id;
	
	public ProfClass () {
		
	}
	public ProfClass (String nome, String email, String especialidade) {
		this.nome = nome;
		this.email = email;
		this.especialidade = especialidade;
	
	}
	public String getnome () {
		return nome;
	}
	public String getemail () {
		return nome;
	}
	public String getespecialidade () {
		return especialidade;
	}
	public Long getId () {
		return Id;
	}
}
