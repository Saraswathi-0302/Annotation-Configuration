package Com.jspiders.Annotations;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import Com.jspiders.Annotations.beans.Car;
import Com.jspiders.Annotations.beans.Engine;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
       ApplicationContext applicationContext=new ClassPathXmlApplicationContext("META-INF/beans.xml");
       
       Car car=applicationContext.getBean(Car.class);
       System.out.println(car);
       
       Engine engine=applicationContext.getBean(Engine.class);
    }
}

