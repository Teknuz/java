import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Cliente implements Serializable {
    private String id;
    private String name;
    private String address;
    private LocalDate joinDate;
    private List<ServiceEvents> events;
    private double totalPoints;

    public Cliente(String id, String name, String address) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.joinDate = LocalDate.now();
        this.events = new ArrayList<>();
        this.totalPoints = 0.0;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public LocalDate getJoinDate() {
        return joinDate;
    }

    public List<ServiceEvents> getEvents() {
        return events;
    }

    public double getTotalPoints() {
        return totalPoints;
    }

    public void addEvent(ServiceEvents event) {
        this.events.add(event);
        this.totalPoints += event.getBarberPoints();
    }

    public int getTotalServices() {
        int total = 0;
        for (ServiceEvents event : events) {
            total += event.getServiceItems();
        }
        return total;
    }
}