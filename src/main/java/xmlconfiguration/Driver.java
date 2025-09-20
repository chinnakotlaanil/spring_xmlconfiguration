package xmlconfiguration;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import xmlconfiguration.contructor.Bike;
import xmlconfiguration.contructor.Person;

public class Driver {
public static void main(String[] args) {
	ApplicationContext Context=new ClassPathXmlApplicationContext("xml.xml");
	Book book=(Book)Context.getBean("book");
	book.reading();
	System.out.println("========");
	Student student=Context.getBean(Student.class,"mystudent");
	student.studentSetdetails();
	System.out.println("========");
    Bike bike=	Context.getBean(Bike.class,"bike");
     System.out.println(bike);
     System.out.println("========");
     Person person=Context.getBean(Person.class,"person");
    System.out.println(person);
}
}
