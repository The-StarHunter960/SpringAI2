package ts.demo.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Meteo {
    @Id 
    private Integer id;
    private LocalDate date;
    private Double temp;

    @ManyToOne
    private Location location;

    public Meteo(){}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public Double getTemp() { return temp; }
    public void setTemp(Double temp) { this.temp = temp; }

    public Location getLocation() { return location; }
    public void setLocation(Location location) { this.location = location; }
}
