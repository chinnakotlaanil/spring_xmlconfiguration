package xmlconfiguration.contructor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Car {
 private String  brand;
 private String  color;
 private int cost;
public Car(@Value(value="tata")String  brand,@Value(value="black") String color,@Value(value="5444") int cost) {

	this.brand = brand;
	this.color = color;
	this.cost = cost;
}
@Override
public String toString() {
	return "Car [brand=" + brand + ", color=" + color + ", cost=" + cost + "]";
}
 
 
}
