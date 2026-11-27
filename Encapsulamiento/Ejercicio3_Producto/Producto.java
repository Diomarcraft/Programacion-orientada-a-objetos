package Encapsulamiento.Ejercicio3_Producto;

public class Producto {
    private final String codigo;
    private final String nombre;
    private double precio;
    private int stock;

    public Producto(String codigo, String nombre, double precio, int stock) {
        this.codigo = codigo;
        this.nombre = nombre;
        setPrecio(precio); // Usamos el setter para validar
        setStock(stock);
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getStock() { return stock; }

    public void setPrecio(double precio) {
        if (precio >= 0) this.precio = precio;
        else System.out.println("Precio invalido.");
    }

    public void setStock(int stock) {
        if (stock >= 0) this.stock = stock;
        else System.out.println("Stock invalido.");
    }

    public void vender(int unidades) {
        if (unidades <= 0) {
            System.out.println("Cantidad invalida.");
        } else if (unidades > stock) {
            System.out.println("Sin stock suficiente. Disponible: " + stock);
        } else {
            stock -= unidades;
            System.out.println("Venta realizada: " + unidades + " unidades.");
        }
    }

    public void reabastecer(int unidades) {
        if (unidades > 0) {
            stock += unidades;
            System.out.println("Stock actualizado. Nuevo stock: " + stock);
        } else {
            System.out.println("Cantidad de reabastecimiento invalida.");
        }
    }

    // RETO: reduce el precio en el porcentaje indicado (0 a 100)
    public void aplicarDescuento(double porcentaje) {
        if (porcentaje < 0 || porcentaje > 100) {
            System.out.println("Porcentaje invalido. Debe estar entre 0 y 100.");
        } else {
            double descuento = precio * porcentaje / 100;
            precio -= descuento;
            System.out.println("Descuento del " + porcentaje + "% aplicado. Nuevo precio: $" + precio);
        }
    }

    // RETO: true si hay al menos una unidad disponible
    public boolean hayStock() {
        return stock > 0;
    }
}
