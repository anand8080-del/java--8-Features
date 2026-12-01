package java_codes;
                   //Hierarchial Inheritance//
// the inheritance which having single parent and multiple childs is known as Hierarchial Inheritance
//for Example TATACARS which having multiple childs like TATA punch , TATA Siera , TATA Nyano , TATA RangeRover

class TATA
{
	public void info()
	{
		System.out.println("the company Established in 1989 in INDIA");
		System.out.println("the Owner of this company is Ratan Tata");
		System.out.println("this company Specially Famous for the car Safety");
		System.out.println("this is the number one car selling company");
	}
}

class TATAPunch extends TATA
{
	public void Punch()
	{
		System.out.println("WELCOME TO TATA PUNCH");
		System.out.println("the car specilly developed for the family ");
		System.out.println("this is 5 Sitter Car");
	}
}

class TATASiera extends TATA
{
	public void Siera()
	{
		System.out.println("WELCOME TO TATA SIERA ");
		System.out.println("this is the Seven Sitter car");
		System.out.println("Available in both varients petrol/Diseal and Electric");
	}
}

class TATARangeRover extends TATA
{
	public void RangeRover()
	{
		System.out.println("WELCOME TO TATA RANGE ROVER");
		System.out.println("this is seven sitter car");
		System.out.println("the sefety of the car is very high");
		System.out.println("completely man made car");
	}
}

public class Revision2_2_7_26_Opps2 {

	public static void main(String[] args) {
		
		TATARangeRover TR = new TATARangeRover();
		TR.info();
		TR.RangeRover();
		
		System.out.println("=====================================================");
		
		TATASiera TS = new TATASiera();
		TS.info();
		TS.Siera();
		
		System.out.println("=====================================================");
		
		TATAPunch TP = new TATAPunch();
		TP.info();
		TP.Punch();
		
		
		
	}

}
