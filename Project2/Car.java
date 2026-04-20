package Projects.Project2;

public class Car {
    private String carCode;
    protected Route tripRoute;
    private int maxCapOfPassenger;

    public Car(){}

    public Car(String carCode, Route tripRoute, int maxCapOfPassenger) {
        this.carCode = carCode;
        this.tripRoute = tripRoute;
        this.maxCapOfPassenger = maxCapOfPassenger;
    }

    public String getCarCode() {
        return carCode;
    }

    public void setCarCode(String carCode) {
        this.carCode = carCode;
    }

    public Route getTripRoute() {
        return tripRoute;
    }

    public void setTripRoute(Route tripRoute) {
        this.tripRoute = tripRoute;
    }

    public int getMaxCapOfPassenger() {
        return maxCapOfPassenger;
    }

    public void setMaxCapOfPassenger(int maxCapOfPassenger) {
        this.maxCapOfPassenger = maxCapOfPassenger;
    }

}
