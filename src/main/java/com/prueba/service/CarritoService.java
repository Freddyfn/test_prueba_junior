package com.prueba.service;

public class CarritoService {

    // MÉTODO 1 (básico)
    public double calcularTotal(double precio, int cantidad) {
        double total = 0;

        if(precio<0){
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }

        if (cantidad > 0) {
            total = precio * cantidad;
        }else{
            throw new IllegalArgumentException("No se puede tener Cantidad=0");
        }

        return total;
    }

    // MÉTODO 2 (más complejo)
    public double calcularTotalConDescuento(double precio, int cantidad, double descuento) {
        double total = precio * cantidad;

        if (descuento > 0) {
            total = total - (total * descuento);
        }else{
            throw new IllegalArgumentException("No se acepta descuento negativo");
        }
        return total;
    }
}