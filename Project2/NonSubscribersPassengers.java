package Projects.Project2;

public class NonSubscribersPassengers extends Passenger{
    private boolean discountCoupon = true;

    public NonSubscribersPassengers() {}

    public NonSubscribersPassengers(String passengerName, String passengerId, Car reservedCar, double tripCost, boolean discountCoupon) {
        super(passengerName, passengerId, reservedCar, tripCost);
        this.discountCoupon = discountCoupon;
    }

    public boolean isDiscountCoupon() {
        return discountCoupon;
    }

    public void setDiscountCoupon(boolean discountCoupon) {
        this.discountCoupon = discountCoupon;
    }

    public void carReservation(Car car){
        if(car.getMaxCapOfPassenger() == 0){
            throw new IllegalArgumentException("car is full");
        }

        this.reservedCar = car;
        car.setMaxCapOfPassenger(car.getMaxCapOfPassenger() - 1);

        double price = car.getTripRoute().getTripPrice();

        if(discountCoupon){
            this.setTripCost(price - (price * 0.1));
        }else{
            this.setTripCost(price);
        }
    }

    public void tripInf(){
        System.out.println("Car code " + reservedCar.getCarCode() + "\n"
                + " Route price " + reservedCar.getTripRoute().getTripPrice() + "\n"
                + " Cost after discount " + getTripCost());
    }
}
