import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Pet implements Serializable {
    private String petId;
    private String petName;
    private String speciesName;
    private int age;
    private String ownerName;
    private String contactInfo;
    private LocalDate registerDate;
    private List<Appointment> appointments;

    public Pet(String petId, String petName, String speciesName, int age,
               String ownerName, String contactInfo, LocalDate registerDate) {
        this.petId = petId;
        this.petName = petName;
        this.speciesName = speciesName;
        this.age = age;
        this.ownerName = ownerName;
        this.contactInfo = contactInfo;
        this.registerDate = registerDate;
        this.appointments = new ArrayList<>();
    }

    public String getPetId() {
        return petId;
    }

    public String getPetName() {
        return petName;
    }

    public String getSpeciesName() {
        return speciesName;
    }

    public int getAge() {
        return age;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    public LocalDate getRegisterDate() {
        return registerDate;
    }

    public List<Appointment> getAppointments() {
        return appointments;
    }

    public void setPetName(String petName) {
        this.petName = petName;
    }

    public void setSpeciesName(String speciesName) {
        this.speciesName = speciesName;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }

    public void setRegisterDate(LocalDate registerDate) {
        this.registerDate = registerDate;
    }

    public void addAppointment(Appointment appointment) {
        appointments.add(appointment);
    }

    public Appointment getLastVetVisit() {
        Appointment lastVet = null;

        for (Appointment appointment : appointments) {
            if (appointment.getAppointmentType().equalsIgnoreCase("Vet Visit")) {
                if (lastVet == null ||
                    appointment.getAppointmentDateTime().isAfter(lastVet.getAppointmentDateTime())) {
                    lastVet = appointment;
                }
            }
        }

        return lastVet;
    }

    @Override
    public String toString() {
        return "Pet ID: " + petId +
               "\nName: " + petName +
               "\nSpecies/Breed: " + speciesName +
               "\nAge: " + age +
               "\nOwner: " + ownerName +
               "\nContact: " + contactInfo +
               "\nRegister Date: " + registerDate +
               "\nAppointments Count: " + appointments.size();
    }
}