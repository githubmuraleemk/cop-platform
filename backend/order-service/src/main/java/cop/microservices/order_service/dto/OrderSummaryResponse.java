package cop.microservices.order_service.dto;

public class OrderSummaryResponse {
	
	 private Integer orderId;
	    private Integer customerId;
	    private Integer numberOfItems;
		public OrderSummaryResponse(Integer orderId, Integer customerId, Integer numberOfItems) {
			super();
			this.orderId = orderId;
			this.customerId = customerId;
			this.numberOfItems = numberOfItems;
		}
		public Integer getOrderId() {
			return orderId;
		}
		public void setOrderId(Integer orderId) {
			this.orderId = orderId;
		}
		public Integer getCustomerId() {
			return customerId;
		}
		public void setCustomerId(Integer customerId) {
			this.customerId = customerId;
		}
		public Integer getNumberOfItems() {
			return numberOfItems;
		}
		public void setNumberOfItems(Integer numberOfItems) {
			this.numberOfItems = numberOfItems;
		}
	    
	    

}
