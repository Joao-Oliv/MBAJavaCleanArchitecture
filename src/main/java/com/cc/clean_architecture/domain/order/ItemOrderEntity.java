package com.cc.clean_architecture.domain.order;

import java.util.Objects;
import java.util.UUID;

public class ItemOrderEntity {
    private UUID    productId;
    private float   unitPrice;
    private int     quantity;

     public UUID getProductId() {
        return productId;
    }
    
    public float getUnitPrice() {
        return unitPrice;
    }
    
    public int getQuantity() {
        return quantity;
    }
        
    public void setProductId(UUID productId) {
        this.productId = Objects.requireNonNull(productId, "ProductId cannot be null");
    }
    
    public void setUnitPrice(float unitPrice) {
        
        if (unitPrice < 0) {
            throw new IllegalArgumentException("Price cannot be lesser than zero");
        }

        this.unitPrice = unitPrice;
    }
    
    public void setQuantity(int quantity) {
        
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantoty must be bigger than zero");
        }

        this.quantity = quantity;
    }

    public ItemOrderEntity(UUID productId, float unitPrice, int quantity){

        this.productId = UUID.randomUUID();
        this.unitPrice = unitPrice;
        this.quantity  = quantity;
    }

    public float calcTotal(){
        return this.unitPrice * this.quantity;
    }

}
