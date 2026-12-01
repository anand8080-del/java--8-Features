package java_codes.oops2;

class ChildrenException extends Exception
{
    public ChildrenException()
    {
        super("you are a children not having vote chance for you....!");
    }
}

class AgeNotMatchException extends Exception
{
    public AgeNotMatchException(String str)
    {
        super(str);
    }
}

public class CustomException5 
{
    public static void main(String args[]) throws ChildrenException, AgeNotMatchException 
    {
        int age = 15;

        if(age > 2 && age < 10)
        {
            throw new ChildrenException();
        }
        else if(age >= 10 && age < 18)
        {
            throw new AgeNotMatchException("you are a not allowed here oakayyyy");
        }
        else if(age >= 18)
        {
            System.out.println("you are eligible for voting");
        }
        else
        {
            // optional
        }
    }
}
