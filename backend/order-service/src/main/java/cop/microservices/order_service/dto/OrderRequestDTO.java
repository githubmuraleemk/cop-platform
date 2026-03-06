/*package cop.microservices.order_service.dto;

import java.util.List;

public class OrderRequestDTO {

    private Integer customerId;
    private List<OrderItemRequestDTO> items;
    
	public Integer getCustomerId() {
		return customerId;
	}
	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
	}
	public List<OrderItemRequestDTO> getItems() {
		return items;
	}
	public void setItems(List<OrderItemRequestDTO> items) {
		this.items = items;
	}

    // getters & setters
    
}*/
package cop.microservices.order_service.dto;

import java.math.BigDecimal;
import java.util.List;

public class OrderRequestDTO {

    private Integer customerId;
    //private BigDecimal totalAmount;
    private String status;
    private List<OrderItemRequestDTO> orderItems;

    // getters & setters
    public Integer getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Integer customerId) {
        this.customerId = customerId;
    }

    /*
    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }
    */

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<OrderItemRequestDTO> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(List<OrderItemRequestDTO> orderItems) {
        this.orderItems = orderItems;
    }
}


