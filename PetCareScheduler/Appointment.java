import java.io.Serializable;
import java.time.LocalDateTime;

public class Appointment implements Serializable {
    private String appointmentType;
    private LocalDateTime appointmentDateTime;
    private String notes;

    public Appointment(String appointmentType, LocalDateTime appointmentDateTime, String notes) {
        this.appointmentType = appointmentType;
        this.appointmentDateTime = appointmentDateTime;
        this.notes = notes;
    }

    public String getAppointmentType() {
        return appointmentType;
    }

    public LocalDateTime getAppointmentDateTime() {
        return appointmentDateTime;
    }

    public String getNotes() {
        return notes;
    }

    public void setAppointmentType(String appointmentType) {
        this.appointmentType = appointmentType;
    }

    public void setAppointmentDateTime(LocalDateTime appointmentDateTime) {
        this.appointmentDateTime = appointmentDateTime;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public boolean isUpcoming() {
        return appointmentDateTime.isAfter(LocalDateTime.now());
    }

    public boolean isPast() {
        return appointmentDateTime.isBefore(LocalDateTime.now());
    }

    @Override
    public String toString() {
        return "Appointment Type: " + appointmentType +
               "\nDate and Time: " + appointmentDateTime +
               "\nNotes: " + (notes == null || notes.isBlank() ? "No notes" : notes);
    }
}