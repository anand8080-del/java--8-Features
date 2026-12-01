package java_codes;  // Behaviour of .Equals and .Hashcode //

import java.util.Objects;

class Student31
{
	int id;
	String name;
	
	public Student31(int id, String name)
	{
		this.id=id;
		this.name=name;
	}
	
	public boolean equals(Object obj)
	{
		Student31 s = (Student31)obj;
		return this.id==s.id && this.name.equals(s.name);
		
	}
	@Override
    public int hashCode() {

        return Objects.hash(id,name);

    }

}

public class Revision4_5_7_26_HashcodesAndEqulasBehaviour {

	public static void main(String[] args) {
	
		Student31 s1 = new Student31(101,"Anand");
		Student31 s2 = new Student31(101,"Anand");
		
		System.out.println(s1.equals(s2));
		
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		
		
	
	}

}
