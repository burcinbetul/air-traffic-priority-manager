public class Node {
    public String flightCode;
    public String type; //Normal or emergency.
    public Node next;

    public Node(String flightCode,String type){
        this.flightCode = flightCode;
        this.type = type;
        next = null;
    }
}
