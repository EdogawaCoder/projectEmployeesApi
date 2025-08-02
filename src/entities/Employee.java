package entities;

import java.time.LocalDate;
import java.util.UUID;

public class Employee {

	private UUID id;
	private String name;
	private String cpf;
	private LocalDate dateAdmission;
	private Adress address;
	
	public Adress getAddress() {
		return address;
	}

	public void setAddress(Adress address) {
		this.address = address;
	}

	public Employee() {
		// TODO Auto-generated constructor stub
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public LocalDate getDateAdmission() {
		return dateAdmission;
	}

	public void setDateAdmission(LocalDate dateAdmission) {
		this.dateAdmission = dateAdmission;
	}

	public Employee(UUID id, String name, String cpf, LocalDate dateAdmission, Adress address) {
		super();
		this.id = id;
		this.name = name;
		this.cpf = cpf;
		this.dateAdmission = dateAdmission;
		this.address = address;
	}

	
	
	
}
