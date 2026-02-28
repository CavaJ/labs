import java.io.*;
import java.util.*;

//class to shuffle the Dataset
public class DatasetShuffler
{
	public static void main(String[] args)
	{
		BufferedReader reader = null;
		PrintWriter writer = null;
		
		try
		{
			reader = new BufferedReader(new FileReader(args[0]));
			ArrayList<String> lines = new ArrayList<String>();
			
			String line = null;
			while((line = reader.readLine()) != null)
			{
				if(Boolean.parseBoolean(args[2])) { System.out.println(line); System.exit(0); } // if
				lines.add(line);
			} // while
			
			//shuffle
			Collections.shuffle(lines);
			
			//System.out.println("First line: \n" + lines.get(0));
			
			writer = new PrintWriter(new File(args[1]));
			for (String oneLine : lines)
			{
				writer.println(oneLine);
			} // for
			
		} // try
		catch(Exception e)
		{
			e.printStackTrace();
		} // catch
		finally
		{
			try
			{
				if (reader != null)
					reader.close();
				
				if(writer != null)
					writer.close();
			} // try
			catch(IOException e)
			{
					e.printStackTrace();
			} // catch
			
		} // finally
		
	} // main
	
} // class DatasetShuffler