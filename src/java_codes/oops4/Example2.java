package java_codes.oops4;

 // the combination of an data and the method in an single unit is known as encapsulation class
// steps for achieve encapsulation 1) assign private instance veriables
                                  //2) use setter and getter for modification and view of an data

//                Simple example of an Encapsulation


class Employeee
{
	public int empId;
	
	public void setId(int empId)
	{
		this.empId=empId;
	}
	
	public int gateId()
	{
		return empId;
	}
}

public class Example2 {

	public static void main(String[] args) {
		
		Employeee xx = new Employeee();
		xx.setId(101);
		//xx.empId=101;
		System.out.println(xx.gateId());
		
	}

}
