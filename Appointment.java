
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Appointment implements Serializable {
    private String type;
    private LocalDateTime dateTime;
    private String notes;

    public Appointment(String type, LocalDateTime dateTime, String notes) {
        this.type = type;
        this.dateTime = dateTime;
        this.notes = notes;
    }
    
	public String getType() { 
        return type; 
    }
    public LocalDateTime getDateTime() { 
        return dateTime; 
    }
    public String getNotes() { 
        return notes; 
    }

    // Setters
    public void setType(String type) { 
        this.type = type; 
    }
    public void setDateTime(LocalDateTime dateTime) { 
        this.dateTime = dateTime; 
    }
    public void setNotes(String notes) { 
        this.notes = notes; 
    }

    @Override
    public String toString() {        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        return "Appointment Type: " + this.type +
                "\n Date and Time: " + this.dateTime.format(formatter) +
                "\n Notes: " + this.notes;
    }
}