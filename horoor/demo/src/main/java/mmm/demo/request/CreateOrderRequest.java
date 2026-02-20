package mmm.demo.request;

import lombok.Data;
import mmm.demo.domain.OrderType;


@Data
public class CreateOrderRequest {
    private String coinId;
    private double quantity;
    private OrderType orderType;
}
