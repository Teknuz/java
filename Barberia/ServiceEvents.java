import java.io.Serializable;
import java.time.LocalDate;

public class ServiceEvents implements Serializable {
    private int serviceId;
    private String serviceName;
    private LocalDate date;
    private int serviceItems;
    private double barberPoints;

    public ServiceEvents(int serviceId, int serviceItems) {
        this.serviceId = serviceId;
        this.serviceName = getServiceNameById(serviceId);
        this.date = LocalDate.now();
        this.serviceItems = serviceItems;
        this.barberPoints = serviceItems * getPointsPerService(serviceId);
    }

    private String getServiceNameById(int serviceId) {
        switch (serviceId) {
            case 1:
                return "Haircut";
            case 2:
                return "Beard";
            case 3:
                return "Eyebrows";
            default:
                return "Unknown Service";
        }
    }

    private double getPointsPerService(int serviceId) {
        switch (serviceId) {
            case 1:
                return 10.0;
            case 2:
                return 7.0;
            case 3:
                return 5.0;
            default:
                return 0.0;
        }
    }

    public int getServiceId() {
        return serviceId;
    }

    public String getServiceName() {
        return serviceName;
    }

    public LocalDate getDate() {
        return date;
    }

    public int getServiceItems() {
        return serviceItems;
    }

    public double getBarberPoints() {
        return barberPoints;
    }

    @Override
    public String toString() {
        return "Date: " + date +
               "\nService Selected: " + serviceName +
               "\nTotal Services: " + serviceItems +
               "\nBarber Points: " + barberPoints;
    }
}