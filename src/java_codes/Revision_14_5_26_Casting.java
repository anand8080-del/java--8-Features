package java_codes;
class Parent
{
	public void Experience()
	{
		System.out.println("parent which havimg higher experiance memory....");
	}
}

class Child extends Parent
{
	public void Experiance1()
	{
		System.out.println("Child which having less Experiance memory....");
	}
}


public class Revision_14_5_26_Casting {

	public static void main(String[] args) {
	//********************OBJECT CASTING/NON PRIMITIVE CASTING******************************//
		
		
		//1) UPCASTING(IMPLICIT CASTING)
		//storing child object in parent refferance 
		//only inside the parent methods are accessible 
		//this process doing Automatically and safe 
		
		Parent TT = new Child();   //Upcasting(widening)
		//you need to create the object of Child otherwise ClassCastException will be occure 
		//in downCasting you convert parent refferance into Child Refferance so need to create Child object here 
		TT.Experience();
		
		//2) DOWNCASTING(EXPLICIT CASTING)
		//converting parent refferance into child refferance is DownCasting 
		//inside both Child and Object methods are accessible 
		//this process doing manually and Risky
		Child CD = (Child) TT;    //DownCasting(Narrowing) 
		
		CD.Experience();
		CD.Experiance1();
		
		
		
		//************************PRIMITIVE CASTING********************************//
		
		//1) widening(implicit casting)
		int a=10;
		long ls=a;
		System.out.println(ls);
		
		//Small datatype value stored inside larger datatype space 
		//safe and Automatic
		
		
		//2) Narrowing(Explicit Casting)
		
		double sa =256236726.4541245154545; 
		int i = (int)sa;
		System.out.println(i);
		
		//larger datatype value stored inside smaller datatype space becouse of this data loss also be occure
		//this process need to do manually and having Riskey
		
		
	}

}
