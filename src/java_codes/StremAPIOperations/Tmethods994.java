package java_codes.StremAPIOperations;

import java.util.List;
                 /// costom class Example of an  flatMap();

class Order
{
	int orderId;
	List<String> items;
	
	public Order(int orderId,List<String> items)
	{
		this.orderId=orderId;
		this.items=items;
	}
	
	public List<String> getItems()
	{
		return items;
	}
	
	
}

public class Tmethods994 {

	public static void main(String[] args) {
		
		List<Order> ite = List.of(
				
				new Order(101,List.of("laptop","Mouse")),
				new Order(102,List.of("keyboard","LAN"))
				
				);
		
		ite.stream()
		.flatMap((i) -> i.items.stream())
		.forEach(System.out::println);
		
		
		
	}

}
