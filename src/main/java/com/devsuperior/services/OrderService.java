package com.devsuperior.services;

import com.devsuperior.entities.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

  @Autowired
  private ShippingService shippingService;

  public Double total(Order order) {
    double discount = order.getBasic() * (order.getDiscount() / 100.0);
    return (order.getBasic() - discount) + shippingService.shipment(order);
  }

}
