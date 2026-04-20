package Projects.Project2;

public class SubscribersPassengers extends Passenger{

    public SubscribersPassengers() {}

    public SubscribersPassengers(String passengerName, String passengerId, Car reservedCar, double tripCost) {
        super(passengerName, passengerId, reservedCar, tripCost);
    }

    public void carReservation(Car car){
      if(car.getMaxCapOfPassenger() == 0){
          throw new IllegalArgumentException("car is full");
      }

      this.reservedCar = car;
      car.setMaxCapOfPassenger(car.getMaxCapOfPassenger() - 1);

      double price = car.getTripRoute().getTripPrice();

      this.setTripCost(price * 0.5);
    }

    public void tripInf(){
        System.out.println("Car code " + reservedCar.getCarCode() + "\n"
                + " Route price " + reservedCar.getTripRoute().getTripPrice() + "\n"
                + " Cost after discount " + getTripCost());
    }
}
