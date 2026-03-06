package cop.microservices.admin_dashboard_service.dto;


public class DashboardStatsDTO {

    private CustomerStatsDTO customers;
    private ProductStatsDTO products;
    private ProductTypeStatsDTO productTypes;
    private OrderStatsDTO orders;
    private CartStatsDTO carts;
    private AuthUserStatsDTO users;
    
	public CustomerStatsDTO getCustomers() {
		return customers;
	}
	public void setCustomers(CustomerStatsDTO customers) {
		this.customers = customers;
	}
	public ProductStatsDTO getProducts() {
		return products;
	}
	public void setProducts(ProductStatsDTO products) {
		this.products = products;
	}
	public ProductTypeStatsDTO getProductTypes() {
		return productTypes;
	}
	public void setProductTypes(ProductTypeStatsDTO productTypes) {
		this.productTypes = productTypes;
	}
	public OrderStatsDTO getOrders() {
		return orders;
	}
	public void setOrders(OrderStatsDTO orders) {
		this.orders = orders;
	}
	public CartStatsDTO getCarts() {
		return carts;
	}
	public void setCarts(CartStatsDTO carts) {
		this.carts = carts;
	}
	public AuthUserStatsDTO getUsers() {
		return users;
	}
	public void setUsers(AuthUserStatsDTO users) {
		this.users = users;
	}
    
    

}