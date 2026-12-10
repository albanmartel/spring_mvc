package fr.fms.SpringStrockMvc.entities;

/**
 * named fixed-value group
 * to specify the status of an order
 */
public enum OrderStatus {
    PENDING,
    CONFIRMED,
    SHIPPED,
    CANCELLED
}
