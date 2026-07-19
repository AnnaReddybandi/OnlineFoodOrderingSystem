package com.foodapp.service;

import java.sql.Connection;
import java.util.List;

import com.foodapp.connection.DBConnection;
import com.foodapp.dao.BillDAO;
import com.foodapp.dao.OrderDAO;
import com.foodapp.dao.OrderItemDAO;
import com.foodapp.dao.PaymentDAO;
import com.foodapp.model.Order;
import com.foodapp.model.OrderItem;
import com.foodapp.model.Payment;

public class OrderService {

    private OrderDAO orderDAO = new OrderDAO();
    private OrderItemDAO orderItemDAO = new OrderItemDAO();
    private PaymentDAO paymentDAO = new PaymentDAO();
    private BillDAO billDAO = new BillDAO();

    public boolean placeOrder(Order order,
                              List<OrderItem> items,
                              Payment payment) {

        Connection con = null;

        try {

            con = DBConnection.getConnection();
            con.setAutoCommit(false);

            // 1. Create Order
            int orderId = orderDAO.placeOrder(order, con);

            if (orderId <= 0) {
                throw new RuntimeException("Order Creation Failed");
            }

            double totalAmount = 0;

            // 2. Assign Order ID & Calculate Total
            for (OrderItem item : items) {
                item.setOrderId(orderId);
                totalAmount += item.getItemTotal();
            }

            // 3. Batch Insert Order Items
            orderItemDAO.addOrderItems(items, con);

            // 4. Update Order Total
            orderDAO.updateTotalAmount(orderId, totalAmount, con);

            // 5. Save Payment
            payment.setOrderId(orderId);
            payment.setAmount(totalAmount);

            paymentDAO.addPayment(payment, con);

            // 6. Generate Bill
            billDAO.generateBill(orderId, con);

            con.commit();

            System.out.println("\n==================================");
            System.out.println("Order Placed Successfully");
            System.out.println("Order ID      : " + orderId);
            System.out.println("Total Amount  : ₹" + totalAmount);
            System.out.println("==================================");

            return true;

        } catch (Exception e) {

            try {
                if (con != null) {
                    con.rollback();
                    System.out.println("Transaction Rolled Back.");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            System.out.println("Order Failed : " + e.getMessage());
            return false;

        } finally {

            try {
                if (con != null) {
                    con.setAutoCommit(true);
                    con.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    // Getter for OrderDAO
    public OrderDAO getOrderDAO() {
        return orderDAO;
    }

    // Optional getters (useful in future)
    public PaymentDAO getPaymentDAO() {
        return paymentDAO;
    }

    public BillDAO getBillDAO() {
        return billDAO;
    }

    public OrderItemDAO getOrderItemDAO() {
        return orderItemDAO;
    }
}