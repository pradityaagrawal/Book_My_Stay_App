public class displayRoomdetails {
    public static abstract class Room {

        protected int numberOfBeds;
        protected int squareFeet;
        protected double pricePerNight;

        public Room(int numberOfBeds, int squareFeet, double pricePerNight) {
            this.numberOfBeds = numberOfBeds;
            this.squareFeet = squareFeet;
            this.pricePerNight = pricePerNight;
        }

        public void displayRoomDetails() {
            System.out.println("Beds: " + numberOfBeds);
            System.out.println("Size: " + squareFeet + " sqft");
            System.out.println("Price per night: " + pricePerNight);
        }
    }

    public static class SingleRoom extends Room {

        public SingleRoom() { super(1, 250, 1500.0); }
    }

    public static class DoubleRoom extends Room {

        public DoubleRoom() { super(2, 400, 2500.0); }
    }

    public static class SuiteRoom extends Room {

        public SuiteRoom() { super(3, 750, 5000.0); }
    }

    public class DRD {

        public static void main(String[] args) {

            System.out.println("Hotel Room Initialization");
            System.out.println();

            int singleAvailable = 5;
            int doubleAvailable = 3;
            int suiteAvailable = 2;

            Room singleRoom = new SingleRoom();
            System.out.println("Single Room:");
            singleRoom.displayRoomDetails();
            System.out.println("Available: " + singleAvailable);
            System.out.println();

            Room doubleRoom = new DoubleRoom();
            System.out.println("Double Room:");
            doubleRoom.displayRoomDetails();
            System.out.println("Available: " + doubleAvailable);
            System.out.println();

            Room suiteRoom = new SuiteRoom();
            System.out.println("Suite Room:");
            suiteRoom.displayRoomDetails();
            System.out.println("Available: " + suiteAvailable);
        }
    }
}