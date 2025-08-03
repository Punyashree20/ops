package nceh.ops;

import java.util.ArrayList;
import java.util.List;

public class OrderMain implements ordoperation{
	static List<Order> o=new ArrayList<>();

	public static void main(String[] args) {
		
		OrderMain obj= new OrderMain();
		obj.addord();
		System.out.println(o);
		
        
	}  

	@Override
	public void addord() 
	{
		Order ord1=new Order(300, 12, 20, 5000);
		Order ord2=new Order(600, 18, 50, 8000);
		Order ord3=new Order(900, 22, 100, 6000);
		OrderMain obj= new OrderMain();
		obj.o.add(ord1);
		obj.o.add(ord2);
		obj.o.add(ord3);
		
	}

	@Override
	public Order search(long id) {
	
		return null;
	}

	@Override
	public List<Order> dislay() {
		
		return null;
	}

}
