package xmlconfiguration.contructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Person {
	private int id;
	private String name;
	private String addhress;
	
    private Car car;
    private Bike bike;
@Autowired        //establish has a relation for car and bike
public Person(@Value(value="101")int id,@Value(value="kumar")String name,@Value(value="hyd")String addhress) {
		this.id = id;
		this.name = name;
		this.addhress = addhress;
	 }
@Override
public String toString() {
	return "Person [id=" + id + ", name=" + name + ", addhress=" + addhress + ", car=" + car + ", bike=" + bike + "]";
}
	
	
	
}
