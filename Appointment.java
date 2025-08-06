import java.time.LocalDate;
import java.time.LocalTime;

public class Appointment {
    private Pet pet;
    private String serviceType;
    private LocalDate date;
    private LocalTime time;

    public Appointment(Pet pet, String serviceType, LocalDate date, LocalTime time) {
        this.pet = pet;
        this.serviceType = serviceType;
        this.date = date;
        this.time = time;
    }

    public Pet getPet() {
        return pet;
    }

    public String getServiceType() {
        return serviceType;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getTime() {
        return time;
    }

    @Override
    public String toString() {
        return "Appointment for " + pet.getName() + " on " + date + " at " + time + " for " + serviceType;
    }
}
