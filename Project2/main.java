package Projects.Project2;

public class main {
    public static void main(String[] args) {

        Route r1 = new Route("King Fahd Road, Riyadh","Olaya Street, Riyadh",100);
        Route r2 = new Route("Airport Terminal 1, Riyadh","King Abdullah Financial District",200);

        Car c1 = new Car("F-23-1",r1,2);
        Car c2 = new Car("S-22-9",r2,0);

        Passenger[] p = new Passenger[2];

        p[0] = new SubscribersPassengers("Ali", "1", null, 0);
        p[1] = new NonSubscribersPassengers("Omar", "2", null, 0, true);

        try {
            p[0].carReservation(c1);
            p[1].carReservation(c2);
        } catch(Exception e){
            System.out.println(e.getMessage());
        }

        p[0].tripInf();
        p[1].tripInf();

    }
}
