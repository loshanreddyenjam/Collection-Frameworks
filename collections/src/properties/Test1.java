package properties;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.Properties;

public class Test1 {

	public static void main(String[] args) throws Exception {
	
		FileOutputStream fos=new FileOutputStream("D:\\iostreams\\properties-Ex\\movie.properties");
		Properties ps=new Properties();
		ps.setProperty("Moviename", "spirit");
		ps.setProperty("HeroName", "Prabhas");
		ps.setProperty("Heroine", "Triptii Dimri");
		ps.setProperty("Screenplay", "sandeep reddy vanga");
		ps.setProperty("intial release", "MAR-05-2026");
		System.out.println("Data sent successfully");
		ps.store(fos, "***MovieDetails.***");
		
		fos.close();

	}

}
