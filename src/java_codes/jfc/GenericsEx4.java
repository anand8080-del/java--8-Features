package java_codes.jfc;
                          
//                COMPLETE GENERICS 

interface Anand11<R, T , A>
{
	R Info3(T t1 , T t2, A c1 , A c2);
}

class Anuu implements Anand11<String , Integer , Character>
{
	public String Info3(Integer t1 , Integer t2 , Character c1 , Character c2) 
	{
		
		return t1.toString()+t2.toString()+c1.toString()+c2.toString();
		
	}
}

public class GenericsEx4 {

	public static void main(String[] args) {
		
          Anand11<String , Integer , Character> obj = new Anuu();
          String name=obj.Info3(3, 55, 'A','B');
          
          System.out.println(name);
	}

}
