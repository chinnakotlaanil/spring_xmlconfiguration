package xmlconfiguration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component    //it will genrate the object id 
public class Student {
	@Value(value="anil")
	private String name;
	@Value(value = "hyde")
	private String addhress;
	@Value(value="20")
	private String age;
	
	@Autowired    // it will establish has a relation
 private Book book;
	
	public void studentSetdetails() {
		System.out.println(name);
		System.out.println(addhress);
		System.out.println(age);
		System.out.println(book);
	
	}
	
	

}
