package com.controle_escolar.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class MatClasse {

	@Id
	@GeneratedValue (strategy = GenerationType.IDENTITY)
	
	private Long Id;
	private int data_mat;
	private String status;
	
	public MatClasse () {
		
	}
	public MatClasse (int data_mat, String status) {
		this.data_mat = data_mat;
		this.status = status;
	}
	public int getdata_mat () {
		return data_mat;
	}
	public String getstatus () {
		return status;
	}
	public Long getId () {
		return Id;
	}
}
