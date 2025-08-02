package controllers;

import java.util.Scanner;

import entities.Employee;

/* Class which implements the functions of the API. 
 * このクラスは API の機能を実装します。 
 * このクラスはAPI のきのう を じっそう します。
 */

public class EmployeesController {

	public void registmployee() {

		var scanner = new Scanner(System.in);

		System.out.println("\nDATABASE EMPLOYEE \n");

		var employee = new Employee();
		employee.setAddress(new entities.Adress());

		employee.getAddress().setId(java.util.UUID.randomUUID());

		employee.setId(java.util.UUID.randomUUID());

		System.out.print("ENTER THE EMPLOYEE NAME..........................: ");
		employee.setName(scanner.nextLine());

		System.out.print("ENTER THE EMPLOYEE CPF...........................: ");
		employee.setCpf(scanner.nextLine());

		System.out.print("ENTER THE EMPLOYEE DATE ADMISSION (dd/MM/yyyy)...: ");
		employee.setDateAdmission(java.time.LocalDate.parse(scanner.nextLine(),
				java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")));

		System.out.print("ENTER THE EMPLOYEE STREET........................: ");
		employee.getAddress().setStreet(scanner.nextLine());

		System.out.print("ENTER THE EMPLOYEE NUMBER........................: ");
		employee.getAddress().setNumber(scanner.nextLine());

		System.out.print("ENTER THE EMPLOYEE ADRESS DETAILS................: ");
		employee.getAddress().setAdressDetails(scanner.nextLine());

		System.out.print("ENTER THE EMPLOYEE NEIGHBORHOOD..................: ");
		employee.getAddress().setNeighborhood(scanner.nextLine());

		System.out.print("ENTER THE EMPLOYEE CITY..........................: ");
		employee.getAddress().setCity(scanner.nextLine());

		System.out.print("ENTER THE EMPLOYEE STATE.........................: ");
		employee.getAddress().setState(scanner.nextLine());

		System.out.print("ENTER THE EMPLOYEE CEP...........................: ");
		employee.getAddress().setCep(scanner.nextLine());

		System.out.println("\nEMPLOYEE REGISTERED DATA:");
		System.out.println("\tID........................: " + employee.getId());
		System.out.println("\tNAME......................: " + employee.getName());
		System.out.println("\tCPF.......................: " + employee.getCpf());
		System.out.println("\tDATE ADMISSION............: " + employee.getDateAdmission());
		System.out.println("\tSTREET....................: " + employee.getAddress().getStreet());
		System.out.println("\tNUMBER....................: " + employee.getAddress().getNumber());
		System.out.println("\tADRESS DETAILS............: " + employee.getAddress().getAdressDetails());
		System.out.println("\tNEIGHBORHOOD..............: " + employee.getAddress().getNeighborhood());
		System.out.println("\tCITY.......................: " + employee.getAddress().getCity());
		System.out.println("\tSTATE......................: " + employee.getAddress().getState());
		System.out.println("\tCEP........................: " + employee.getAddress().getCep());
		
		
		
		
		scanner.close();

	}
}