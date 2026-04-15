package com.javacurso.projectOne.entities.enums;

public enum OrderStatus {
    //Atribue um valor numerico de 0 a x pela ordem dos valores do enum de cima pra baixo
    WAITING_PAYMENT(1), //Especifique o valor, pois se for automatico, caso os elementos do meio da ordem mudem os valores dos proximos elementos também irão mudar
    PAID(2),
    SHIPPED(3),
    DELIVERED(4),
    CANCELED(5);
    
    private final int code;
    
    private OrderStatus(int code) {
        this.code = code;
    }
    
    public int getCode() {
        return code;
    }

    public static OrderStatus valueOf(int code) {
        //Loop entre os valores do enum
        for(OrderStatus status: OrderStatus.values()){ 
            if(status.getCode() == code){
                return status;
            }
        }

        throw new IllegalArgumentException("Invalid Order Status Code");
    }
}
