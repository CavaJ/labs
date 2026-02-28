public class GenerateRandomPointsInCircumference
{
	public static void main(String[] args)
	{
		int radius = 4;
		
		for (int i = 0; i < 10; i ++)
		{
			double angle = Math.random()* Math.PI * 2;
			double x = Math.cos(angle) * radius;
			double y = Math.sin(angle) * radius;
			
			System.out.println("(" + x + ", " + y + ")");
		} // for
	} // main
} // class 