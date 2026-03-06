package cop.microservices.product_service.dto;

import java.math.BigDecimal;



public class ProductSnapshotDto {

    private Integer productId;
    private BigDecimal price;

    public ProductSnapshotDto() {}

    public ProductSnapshotDto(Integer productId, BigDecimal price) {
        this.productId = productId;
        this.price = price;
    }

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
