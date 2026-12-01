package java_codes.StremAPIOperations;

import java.util.Arrays;
import java.util.List;

class Student111
{
  int id;
  String name ;
  double price;
  
  public Student111(int id,String name,double price)
  {
	  this.id=id;
	  this.name=name;
	  this.price=price;  
  }
  
  public String toString()
  {
	  return id +" "+name + " "+ price;
  }
	
}

public class Tmethods3 {

	public static void main(String[] args) {
		
		Student111 xx1 = new Student111(1,"anand",555.5);
		Student111 xx2 = new Student111(3,"ananda2",515.654);
		Student111 xx3 = new Student111(2,"ananada",5451.21);
		Student111 xx4 = new Student111(2,"anandaaa",6262.541);
		Student111 xx5 = new Student111(1,"anandaaaaa0",6541.654);
		
		List<Student111> list1 = Arrays.asList(xx1,xx2,xx3);
		
		list1.stream()
		.peek((i) -> {System.out.println("P"+i.id);})
		.map((i) -> {return i.id+"  "+ i.name +"  "+i.price;})
		.forEach((i) -> {System.out.println(i);});
		

	}

}
