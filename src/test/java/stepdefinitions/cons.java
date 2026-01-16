package stepdefinitions;

public class cons
{
	int x , y, z;
	public cons(int x , int t, int z)
	{
		x = x;
		y=t;
		this.z = z;
	}
	public static void main(String args[])
	{
		cons obj = new cons(3, 50, 40);
		System.out.println("i am confuse who is x :" +obj.x);
		System.out.println("i know that your are global variable :" +obj.y);
		System.out.println("Thanks this, now i know you z :" +obj.z);
	}
}