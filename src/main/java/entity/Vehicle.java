package entity;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity @Table(name="Vehicles")
public class Vehicle {

	@Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    private String ownerName;

   
    private String vehicleNumber;

    private String model;
    private int registrationYear;

    // Default constructor required by Hibernate
    public Vehicle() {}

    public Vehicle(String ownerName, String vehicleNumber, String model, int registrationYear) {
        this.ownerName = ownerName;
        this.vehicleNumber = vehicleNumber;
        this.model = model;
        this.registrationYear = registrationYear;
    }

    // Getters & setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }

    public String getVehicleNumber() { return vehicleNumber; }
    public void setVehicleNumber(String vehicleNumber) { this.vehicleNumber = vehicleNumber; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public int getRegistrationYear() { return registrationYear; }
    public void setRegistrationYear(int registrationYear) { this.registrationYear = registrationYear; }

    @Override
    public String toString() {
        return "Vehicle [id=" + id +
               ", ownerName=" + ownerName +
               ", vehicleNumber=" + vehicleNumber +
               ", model=" + model +
               ", registrationYear=" + registrationYear + "]";
    }
}
	

