package modelo;

import interfaces.IVendible;

import java.time.LocalDateTime;

/**
 * Clase que representa un pedido en el POS.
 * Implementa la interfaz IVendible para calcular su total.
 */
public class Pedido implements IVendible {

    // ============================================================
    // CONSTANTES DE NEGOCIO (Regla del sílabo: uso de final)
    // ============================================================
    public static final double DESCUENTO = 0.10;       // 10% de descuento
    public static final int CANTIDAD_MINIMA = 4;       // Mínimo de galletas para descuento

    private int idPedido;
    private int idCliente;
    private int idGalleta;
    private int cantidad;
    private double subtotal;
    private double descuento;
    private double total;

    // Nuevos campos agregados para el Delivery
    private String tipoEntrega; // "TIENDA" o "DELIVERY"
    private String direccion;
    private double costoDelivery;

    private String estado; // "COMPLETADO" o "ANULADO"
    private LocalDateTime fecha;

    // Constructor vacío
    public Pedido() {
    }

    // Constructor con parámetros
    public Pedido(int idPedido, int idCliente, int idGalleta, int cantidad,
                  double subtotal, double descuento, double total,
                  String tipoEntrega, String direccion, double costoDelivery,
                  String estado, LocalDateTime fecha) {
        this.idPedido = idPedido;
        this.idCliente = idCliente;
        this.idGalleta = idGalleta;
        this.cantidad = cantidad;
        this.subtotal = subtotal;
        this.descuento = descuento;
        this.total = total;
        this.tipoEntrega = tipoEntrega;
        this.direccion = direccion;
        this.costoDelivery = costoDelivery;
        this.estado = estado;
        this.fecha = fecha;
    }

    // ============================================================
    // IMPLEMENTACIÓN DE IVendible
    // ============================================================
    /**
     * Calcula el total a pagar aplicando la regla de negocio:
     * Si la cantidad es >= CANTIDAD_MINIMA, aplica un 10% de descuento.
     * Luego suma el costo de delivery si lo hubiera.
     */
    @Override
    public double calcularTotal() {
        double descuentoCalculado = 0.0;

        if (this.cantidad >= CANTIDAD_MINIMA) {
            // Calculamos el 10% del subtotal
            descuentoCalculado = this.subtotal * DESCUENTO;
        }

        // El total final es: (Subtotal - Descuento) + Costo de Delivery
        return (this.subtotal - descuentoCalculado) + this.costoDelivery;
    }

    // Getters y Setters
    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public int getIdGalleta() {
        return idGalleta;
    }

    public void setIdGalleta(int idGalleta) {
        this.idGalleta = idGalleta;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    public double getDescuento() {
        return descuento;
    }

    public void setDescuento(double descuento) {
        this.descuento = descuento;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getTipoEntrega() {
        return tipoEntrega;
    }

    public void setTipoEntrega(String tipoEntrega) {
        this.tipoEntrega = tipoEntrega;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public double getCostoDelivery() {
        return costoDelivery;
    }

    public void setCostoDelivery(double costoDelivery) {
        this.costoDelivery = costoDelivery;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }
}