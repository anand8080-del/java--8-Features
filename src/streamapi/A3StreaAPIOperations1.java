package streamapi;

import java.util.List;

class Studentmarks
{
	int id;
	int marks;
	String name;
	String cast;
	
	
	public Studentmarks( int id ,int marks , String name , String cast )
	{
		this.id=id;
		this.marks=marks;
		this.name=name;
		this.cast=cast;	
		
	}
	
    public void ShowInfo()
    {
     	System.out.println(id);
    	  System.out.println(marks);
    	  System.out.println(name);
    	  System.out.println(cast);
    }
}

public class A3StreaAPIOperations1 {

	public static void main(String[] args) {
		
		Studentmarks std1 = new Studentmarks(1,5552,"Anand","open");
		Studentmarks std2 = new Studentmarks(2,999,"Anuradha","Open");
		Studentmarks std3 = new Studentmarks(3,55,"Tukaram","OBC");
		Studentmarks std4 = new Studentmarks(4,112,"Aditya","OBC");

         List<Studentmarks> an = List.of(std1,std2,std3,std4);
         
         an.stream().filter((i) -> {return i.marks>50;}).forEach((s) -> {System.out.println(s.id+ " "+ s.name+ " ");});
	}

}
