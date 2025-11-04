public class TowerControl {
    public Node emergencyQueueTop;
    public Node normalQueueFront;
    public Node normalQueueRear;

    public TowerControl() {
        emergencyQueueTop = null;
        normalQueueFront = null;
        normalQueueRear = null;
    }

    //It records the aircraft according to its type
    public void addFlight(String code, String type) {
        Node newFlight = new Node(code, type);
        //emergency queue
        if (type.equals("emergency")) {
            newFlight.next = emergencyQueueTop;
            emergencyQueueTop = newFlight;
        }
        // Normal Queue
        else if (type.equals("normal")) {
            if (normalQueueFront == null) {
                normalQueueFront = newFlight;
                normalQueueRear = newFlight;
            } else {
                normalQueueRear.next = newFlight;
                normalQueueRear = newFlight;
            }
        }
    }

    //Gives permission to land and removes the aircraft from the list.
    public String grantLandingPermission() {
        String deletedFlightCode = null;
        if (emergencyQueueTop != null) {
            deletedFlightCode = emergencyQueueTop.flightCode;
            emergencyQueueTop = emergencyQueueTop.next;
            return deletedFlightCode;
        }
        else if (normalQueueFront != null) {
            deletedFlightCode = normalQueueFront.flightCode;
            normalQueueFront = normalQueueFront.next;
        }
        // if Queue is empty, rear is null.
        if (normalQueueFront == null) {
            normalQueueRear = null;
        }
        else {
            System.out.println("No flight in the queue.");
            return null;
        }
        return deletedFlightCode;
    }
    public void showQueue(){
        if(emergencyQueueTop == null){
            System.out.println("The queue is empty.");
        }
        Node temp1 = emergencyQueueTop; //temporary variable for stack.
        while(temp1 != null){
            System.out.println(temp1.flightCode + " " + temp1.type);
            temp1 = temp1.next;
        }
        System.out.println("--------");
        if(normalQueueFront == null){
            System.out.println("The queue is empty.");
        }
        Node temp2 = normalQueueFront; //temporary variable for queue.
        while(temp2 != null){
            System.out.println(temp2.flightCode + " " + temp2.type);
            temp2 = temp2.next;
        }
    }


}
