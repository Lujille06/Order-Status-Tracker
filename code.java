import java.util.ArrayList;
public class Main
{
	public static void main(String[] args) {
		ArrayList<Order> list = new ArrayList<>();

		Order order1 = new Order(101, OrderStatus.PENDING); //passes the id and OrderStatus object in Order class
		Order order2 = new Order(102, OrderStatus.SHIPPED);
		Order order3 = new Order(103, OrderStatus.CANCELLED);
		
		list.add(order1); //adds Order objects in an arraylist
		list.add(order2);
		list.add(order3);
		
		for(Order order : list) { //displays order info
			System.out.println("Order: " + order.getId() + ": Status = "
			                   + order.getStatus() + ", Final? " + order.getStatus().isFinal()); 
		}
	}
}

enum OrderStatus {
	PENDING, PROCESSING, SHIPPED, DELIVERED, CANCELLED; // objects of enum class

	public boolean isFinal() { 
		return this == DELIVERED || this == CANCELLED; //returns true if it matches any of the condiiton, false if otherwise
	}
}

class Order {
	private int id;
	private OrderStatus status;

	Order(int id, OrderStatus status) { //accepts id and objects in OrderStatus
		this.id = id;
		this.status = status;
	}

	public int getId() {
		return id; //returns the id
	}

	public OrderStatus getStatus() {
		return status; //returns the object
	}
}
