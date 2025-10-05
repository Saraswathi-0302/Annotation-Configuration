package Com.jspiders.Annotations.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.Data;


@Component
@Data
public class Engine
{
  @Value("${engineId}")
  private int engineId;
  @Value("${engineType}")
  private String engineType;
  @Value("{engineCapacity}")
  private String engineCapacity;
}
