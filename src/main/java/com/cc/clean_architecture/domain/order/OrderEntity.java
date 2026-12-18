package com.cc.clean_architecture.domain.order;

import java.util.UUID;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class OrderEntity {
    private UUID            id;
    private UUID            clientId;
    private Enum            orderStatus;
    private LocalDateTime   createDateTime;  
    private List<ItemOrderEntity> item;  

    public OrderEntity(){
        this.id             = UUID.randomUUID();
        this.clientId       = UUID.randomUUID();
        this.item           = new ArrayList<ItemOrderEntity>();
        this.orderStatus    = OrderStatus.PENDENT;
        this.createDateTime = LocalDateTime.now();
    }

    public void validate(){
        Objects.requireNonNull(id, "Order Id is mandatory");
        Objects.requireNonNull(clientId, "Client Id is mandatory");
    }

    public void addItem(ItemOrderEntity newItemOrder){
        this.validateOrder();

        for (ItemOrderEntity item : this.item) {
            if (item.getProductId() == newItemOrder.getProductId()){
                item.setQuantity(item.getQuantity() + newItemOrder.getQuantity());
            }
        }

        this.item.add(newItemOrder);
    }

    public void removeItem(UUID productId){
        
        boolean removed = false;
        
        this.validateOrder();

        for (ItemOrderEntity item : this.item) {
            
            if (item.getProductId() == productId){
                
                removed = this.item.remove(item);
                
                System.out.println("Item removed successfully");
                
                break;
            }
        }

        if (!removed){
            System.out.println("Product " + productId + " not found");
        }
    }

    private void validateOrder(){
        if (this.orderStatus != OrderStatus.PENDENT){
            throw new IllegalArgumentException("Order must have status equals to pendent");
        }
    }

    public float calcTotal(){
        
        float total = 0;

        for (ItemOrderEntity itemOrderEntity : this.item) {
            total += itemOrderEntity.calcTotal();
        }

        return total;
    }

    public void pay(float paidValue){
        
        if (this.item.isEmpty()){
            throw new IllegalArgumentException("There is no items in the order");
        }
        else if (this.orderStatus == OrderStatus.CANCELLED){
            throw new IllegalArgumentException("Can't pay a cancelled order");
        }
        else if (this.orderStatus == OrderStatus.PAID){
            throw new IllegalArgumentException("Order already paid");
        }

        float totalOrder = this.calcTotal();

        if (paidValue < totalOrder){
            throw new IllegalArgumentException("Paid value R$" + totalOrder + " is not suficient");

        }

        this.orderStatus = OrderStatus.PAID;
    
    }

    public void cancel(){
        
        if (this.orderStatus == OrderStatus.PAID){
            throw new IllegalArgumentException("Order already paid");
        }

        this.orderStatus = OrderStatus.CANCELLED;

    }



}
