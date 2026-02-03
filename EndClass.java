package com.controle_escolar.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GenerationType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class EndClass {

	@Id
	@GeneratedValue (strategy = GenerationType.IDENTITY)
	
	private Long Id;
	private String rua;
	private int num;
	private String bairro;
	private String cidade;
	
	public EndClass() {
		
	}
	public EndClass (String rua, int num, String bairro, String cidade) {
		this.rua = rua;
		this.num = num;
		this.bairro = bairro;
		this.cidade = cidade;
	}
	public String getrua () {
		return rua;
	}
	public int getnum () {
		return num;
	}
	public String getbairro () {
		return bairro;
	}
	public String getcidade () {
		return cidade;
	}
	public Long getId () {
		return Id;
	}
	
}

