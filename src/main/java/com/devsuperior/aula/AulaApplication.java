package com.devsuperior.aula;

import com.devsuperior.entities.Order;
import com.devsuperior.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan("com.devsuperior")
public class AulaApplication implements CommandLineRunner {

  @Autowired
  private OrderService orderService;

  public static void main(String[] args) {
    new SpringApplicationBuilder(AulaApplication.class)
        .web(WebApplicationType.NONE)
        .run(args);
  }

  @Override
  public void run(String... args) throws Exception {
    Order order = new Order(1309, 95.90, 0.0);
    System.out.println("Pedido código: " + order.getCode());
    System.out.printf("Valor total: %.2f%n", orderService.total(order));
  }

}
