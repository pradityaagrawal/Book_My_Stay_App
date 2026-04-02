import java.util.HashMap;
import java.util.Map;
public class CentralizedRoomInventoryManagement {


    static class RoomInventory {

        private Map<String, Integer> roomAvailability;

        public RoomInventory() {
            roomAvailability = new HashMap<>();
            roomAvailability.put("Single", 5);
            roomAvailability.put("Double", 3);
            roomAvailability.put("Suite", 2);
        }

        public Map<String, Integer> getRoomAvailability() {
            return roomAvailability;
        }

        public int getAvailability(String roomType) {
            return roomAvailability.getOrDefault(roomType, 0);
        }

        public void updateAvailability(String roomType, int count) {
            roomAvailability.put(roomType, count);
        }

        public void displayInventory() {
            System.out.println("Room Inventory");
            System.out.println("Single: " + roomAvailability.get("Single"));
            System.out.println("Double: " + roomAvailability.get("Double"));
            System.out.println("Suite: " + roomAvailability.get("Suite"));
        }
    }


    public static void main(String[] args) {

        RoomInventory inventory = new RoomInventory();

        inventory.displayInventory();
    }
}


