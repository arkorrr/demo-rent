package mygroup.myfirsthibernet.demorent.Models;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "rentals")
public class Rental {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate startDate;
    private LocalDate endDate;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    @ManyToOne
    @JoinColumn(name = "apartment_id")
    private Apartment apartment;

    public Rental() {
        this.startDate = LocalDate.now();
        this.endDate = LocalDate.now().plusMonths(1);
    }

    public Rental(LocalDate startDate, LocalDate endDate, Client client, Apartment apartment) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.client = client;
        this.apartment = apartment;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }

    public Apartment getApartment() { return apartment; }
    public void setApartment(Apartment apartment) { this.apartment = apartment; }
}