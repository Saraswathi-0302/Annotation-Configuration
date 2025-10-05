package Com.jspiders.Annotations.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@Data
public class Car 
{
	@Value("${carId}")
	private int carId;
	@Value("${brand}")
	private String brand;
	@Value("${model}")
	private String model;
	@Value("${price}")
	private String price;
	private Engine engine;
	
	@Autowired
	public Car(Engine engine)
	{
		this.engine=engine;
	}

	
	
}



