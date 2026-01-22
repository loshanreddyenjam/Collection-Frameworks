package properties;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class Test2 {

	public static void main(String[] args) throws Exception {
		
		FileInputStream fis=new FileInputStream("D:\\iostreams\\properties-Ex\\movie.properties");
		Properties ps=new Properties();
		ps.load(fis);
		System.out.println(" Movie-details");
		System.out.println("=================");
		System.out.println("MovieName  : "+ps.getProperty("Moviename"));
		System.out.println("HeroName  : "+ps.getProperty("HeroName"));
		System.out.println("HeroineName  : "+ps.getProperty("Heroine"));
		System.out.println("Screenplay  : "+ps.getProperty("Screenplay"));
		System.out.println("intial release  : "+ps.getProperty("intial release"));
		System.out.println("----------****************------------");
	}

}
