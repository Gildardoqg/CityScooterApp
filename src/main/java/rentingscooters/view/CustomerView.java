package rentingscooters.view;

import rentingscooters.domain.Customer;

import java.util.List;
import java.util.Scanner;

public class CustomerView {
    private final Scanner scanner;

    public CustomerView() {
        this.scanner = new Scanner(System.in);
    }

    // Muestra los detalles de un solo cliente
    public void displayCustomerDetails(Customer customer) {
        System.out.println("\n--- Detalle del Cliente ---");
        if (customer != null) {
            System.out.println("ID: " + customer.getId());
            System.out.println("Nombre: " + customer.getName());
            System.out.println("Email: " + customer.getEmail());
            System.out.println("Teléfono: " + customer.getPhone());
            System.out.println("Licencia: " + customer.getLicenseNumber());
        } else {
            System.out.println("Cliente no encontrado.");
        }
    }

    // Formulario para capturar los datos de un nuevo cliente
    public Customer inputCustomerData() {
        System.out.println("\n--- Registro de Nuevo Cliente ---");

        System.out.print("Ingrese ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Ingrese Nombre: ");
        String name = scanner.nextLine();

        System.out.print("Ingrese Email: ");
        String email = scanner.nextLine();

        System.out.print("Ingrese Teléfono: ");
        String phone = scanner.nextLine();

        System.out.print("Ingrese Número de Licencia: ");
        String license = scanner.nextLine();

        return new Customer(id, name, email, phone, license);
    }

    // Muestra una lista de clientes (útil para reportes)
    public void displayAllCustomers(List<Customer> customers) {
        System.out.println("\n=== Listado de Clientes ===");
        System.out.printf("%-5s | %-20s | %-20s\n", "ID", "Nombre", "Email");
        System.out.println("----------------------------------------------------------");
        for (Customer c : customers) {
            System.out.printf("%-5d | %-20s | %-20s\n", c.getId(), c.getName(), c.getEmail());
        }
    }


}
