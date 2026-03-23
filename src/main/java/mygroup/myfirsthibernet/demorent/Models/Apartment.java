package mygroup.myfirsthibernet.demorent.Models;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "apartments")
public class Apartment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String address;
    private String district;
    private int rooms;
    private double price;

    @ManyToOne
    @JoinColumn(name = "landlord_id")
    private Landlord landlord;

    @OneToMany(mappedBy = "apartment", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Rental> rentals = new ArrayList<>();

    public Apartment() {
        this.address = "Неизвестный адрес";
        this.district = "Неизвестный район";
        this.rooms = 1;
        this.price = 0.0;
    }

    public Apartment(String address, String district, int rooms, double price, Landlord landlord) {
        this.address = address;
        this.district = district;
        this.rooms = rooms;
        this.price = price;
        this.landlord = landlord;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getDistrict() { return district; }
    public void setDistrict(String district) { this.district = district; }

    public int getRooms() { return rooms; }
    public void setRooms(int rooms) { this.rooms = rooms; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public Landlord getLandlord() { return landlord; }
    public void setLandlord(Landlord landlord) { this.landlord = landlord; }

    public List<Rental> getRentals() { return rentals; }
    public void setRentals(List<Rental> rentals) { this.rentals = rentals; }
}