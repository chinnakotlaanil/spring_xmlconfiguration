package xmlconfiguration.contructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Bike {
  private String brand;
  private String color;
  private int cost;
 
 
public Bike(@Value(value="bbbb")String brand ,@Value(value="black") String color, @Value(value="3000")int cost){
	this.brand = brand;
	this.color = color;
	this.cost = cost;
}

@Override
public String toString() {
	return "Bike [brand=" + brand + ", color=" + color + ", cost=" + cost + "]";
}

}
