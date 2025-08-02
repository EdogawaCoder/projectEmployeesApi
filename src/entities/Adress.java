package entities;

import java.util.UUID;

public class Adress {

	private UUID id;
	private String street;
	private String number;
	private String adressDetails;
	private String neighborhood;
	private String city;
	private String state;
	private String cep;

	public Adress() {
		// TODO Auto-generated constructor stub
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getStreet() {
		return street;
	}

	public void setStreet(String street) {
		this.street = street;
	}

	public String getNumber() {
		return number;
	}

	public void setNumber(String number) {
		this.number = number;
	}

	public String getAdressDetails() {
		return adressDetails;
	}

	public void setAdressDetails(String adressDetails) {
		this.adressDetails = adressDetails;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getCep() {
		return cep;
	}

	public void setCep(String cep) {
		this.cep = cep;
	}

	public String getNeighborhood() {
		return neighborhood;
	}

	public void setNeighborhood(String neighborhood) {
		this.neighborhood = neighborhood;
	}

	public Adress(UUID id, String street, String number, String adressDetails, String neighborhood, String city,
			String state, String cep) {
		super();
		this.id = id;
		this.street = street;
		this.number = number;
		this.adressDetails = adressDetails;
		this.neighborhood = neighborhood;
		this.city = city;
		this.state = state;
		this.cep = cep;
	}



}
