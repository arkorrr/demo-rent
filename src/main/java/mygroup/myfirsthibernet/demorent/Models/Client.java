package mygroup.myfirsthibernet.demorent.Models;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "clients")
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String fullName;
    private String phone;
    private int desiredRooms;
    private String desiredDistrict;
    private double desiredPrice;

    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Rental> rentals = new ArrayList<>();

    public Client() {
        this.fullName = "Неизвестный клиент";
        this.phone = "0000000000";
        this.desiredRooms = 1;
        this.desiredDistrict = "Неизвестный район";
        this.desiredPrice = 0.0;
    }

    public Client(String fullName, String phone, int desiredRooms, String desiredDistrict, double desiredPrice) {
        this.fullName = fullName;
        this.phone = phone;
        this.desiredRooms = desiredRooms;
        this.desiredDistrict = desiredDistrict;
        this.desiredPrice = desiredPrice;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public int getDesiredRooms() { return desiredRooms; }
    public void setDesiredRooms(int desiredRooms) { this.desiredRooms = desiredRooms; }

    public String getDesiredDistrict() { return desiredDistrict; }
    public void setDesiredDistrict(String desiredDistrict) { this.desiredDistrict = desiredDistrict; }

    public double getDesiredPrice() { return desiredPrice; }
    public void setDesiredPrice(double desiredPrice) { this.desiredPrice = desiredPrice; }

    public List<Rental> getRentals() { return rentals; }
    public void setRentals(List<Rental> rentals) { this.rentals = rentals; }
}