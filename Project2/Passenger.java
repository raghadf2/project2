package Projects.Project2;

public abstract class Passenger {
    private String passengerName;
    private String passengerId;
    protected Car reservedCar;
    private double tripCost;

    public Passenger(){}

    public Passenger(String passengerName, String passengerId, Car reservedCar, double tripCost) {
        this.passengerName = passengerName;
        this.passengerId = passengerId;
        this.reservedCar = reservedCar;
        this.tripCost = tripCost;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    public String getPassengerId() {
        return passengerId;
    }

    public void setPassengerId(String passengerId) {
        this.passengerId = passengerId;
    }

    public Car getCar() {
        return reservedCar;
    }

    public void setCar(Car car) {
        this.reservedCar = car;
    }

    public double getTripCost() {
        return tripCost;
    }

    public void setTripCost(double tripCost) {
        this.tripCost = tripCost;
    }

    public abstract void carReservation(Car car);

    public void tripInf(){}
}
