package rentingscooters;

import rentingscooters.domain.Customer;
import rentingscooters.domain.PickupPoint;
import rentingscooters.domain.Scooter;
import rentingscooters.services.PickupPointServiceImpl;
import rentingscooters.services.ScooterServiceImpl;
import rentingscooters.view.PickupPointView;
import rentingscooters.view.ScooterView;
import rentingscooters.view.CustomerView;

public class ScooterCityMain {
    public static void main(String[] args) {

        ScooterServiceImpl scooterService = new ScooterServiceImpl();

        Scooter scooter = new Scooter();

        Customer customer = new Customer();

        PickupPoint pickupPoint = new PickupPoint();

        PickupPointServiceImpl pickupPointService = new PickupPointServiceImpl();

        CustomerView customerView = new CustomerView();
        // 1. Pedir datos al usuario
        Customer nuevoCliente = customerView.inputCustomerData();

        // 2. Mostrar los datos confirmados
        customerView.displayCustomerDetails(nuevoCliente);









        ScooterView scooterView = new ScooterView(scooterService, scooter, pickupPoint);
        PickupPointView pickupPointView = new PickupPointView( pickupPoint, pickupPointService);



        pickupPointView.createPickupPointView();
        pickupPointService.createPickupPoint(pickupPoint);

        scooterView.createScooterView();
        scooterService.printScooter(scooter);

    }
}
