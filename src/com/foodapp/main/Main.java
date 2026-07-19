package com.foodapp.main;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.foodapp.dao.BillDAO;
import com.foodapp.dao.CustomerDAO;
import com.foodapp.dao.DatabaseSetup;
import com.foodapp.dao.MenuDAO;
import com.foodapp.dao.PaymentDAO;
import com.foodapp.model.Customer;
import com.foodapp.model.Menu;
import com.foodapp.model.Order;
import com.foodapp.model.OrderItem;
import com.foodapp.model.Payment;
import com.foodapp.service.OrderService;

public class Main {

    private static Scanner sc = new Scanner(System.in);

    private static CustomerDAO customerDAO = new CustomerDAO();
    private static MenuDAO menuDAO = new MenuDAO();
    private static PaymentDAO paymentDAO = new PaymentDAO();
    private static BillDAO billDAO = new BillDAO();
    private static OrderService orderService = new OrderService();

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n==========================================");
            System.out.println("      ONLINE FOOD ORDERING SYSTEM");
            System.out.println("==========================================");
            System.out.println("1. Create Database & Tables");
            System.out.println("2. Customer Management");
            System.out.println("3. Food Menu Management");
            System.out.println("4. Order Management");
            System.out.println("5. Bill Management");
            System.out.println("6. Payment Management");
            System.out.println("7. Exit");
            System.out.println("==========================================");
            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    DatabaseSetup.createDatabase();
                    DatabaseSetup.createTables();
                    break;

                case 2:
                    customerMenu();
                    break;

                case 3:
                    menuMenu();
                    break;

                case 4:
                    orderMenu();
                    break;

                case 5:
                    billMenu();
                    break;

                case 6:
                    paymentMenu();
                    break;

                case 7:
                    System.out.println("\nThank You...");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }

    // ==========================================================
    // CUSTOMER MANAGEMENT
    // ==========================================================

    public static void customerMenu() {

        while (true) {

            System.out.println("\n==========================================");
            System.out.println("          CUSTOMER MANAGEMENT");
            System.out.println("==========================================");
            System.out.println("1. Add Customer");
            System.out.println("2. View Customers");
            System.out.println("3. Search Customer");
            System.out.println("4. Update Customer");
            System.out.println("5. Delete Customer");
            System.out.println("6. Customer Count");
            System.out.println("7. Back");
            System.out.println("==========================================");
            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    sc.nextLine();

                    System.out.print("Customer Name : ");
                    String name = sc.nextLine();

                    System.out.print("Phone : ");
                    String phone = sc.nextLine();

                    System.out.print("Email : ");
                    String email = sc.nextLine();

                    System.out.print("Address : ");
                    String address = sc.nextLine();

                    Customer customer = new Customer(
                            0,
                            name,
                            phone,
                            email,
                            address
                    );

                    customerDAO.addCustomer(customer);
                    break;

                case 2:
                    customerDAO.viewCustomers();
                    break;

                case 3:

                    System.out.print("Customer ID : ");
                    customerDAO.searchCustomer(sc.nextInt());
                    break;

                case 4:

                    System.out.print("Customer ID : ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("New Phone : ");
                    phone = sc.nextLine();

                    System.out.print("New Address : ");
                    address = sc.nextLine();

                    Customer update = new Customer();

                    update.setCustomerId(id);
                    update.setPhone(phone);
                    update.setAddress(address);

                    customerDAO.updateCustomer(update);

                    break;

                case 5:

                    System.out.print("Customer ID : ");
                    customerDAO.deleteCustomer(sc.nextInt());

                    break;

                case 6:

                    customerDAO.customerCount();

                    break;

                case 7:

                    return;

                default:

                    System.out.println("Invalid Choice.");
            }
        }
    }
    
    // ==========================================================
    // FOOD MENU MANAGEMENT
    // ==========================================================

    public static void menuMenu() {

        while (true) {

            System.out.println("\n==========================================");
            System.out.println("          FOOD MENU MANAGEMENT");
            System.out.println("==========================================");
            System.out.println("1. Add Food Item");
            System.out.println("2. View Menu");
            System.out.println("3. Search Food Item");
            System.out.println("4. Update Food Price");
            System.out.println("5. Delete Food Item");
            System.out.println("6. Food Count");
            System.out.println("7. Back");
            System.out.println("==========================================");
            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    sc.nextLine();

                    System.out.print("Food Name : ");
                    String foodName = sc.nextLine();

                    System.out.print("Category : ");
                    String category = sc.nextLine();

                    System.out.print("Price : ");
                    double price = sc.nextDouble();

                    sc.nextLine();

                    System.out.print("Availability (Available/Unavailable) : ");
                    String availability = sc.nextLine();

                    Menu menu = new Menu(
                            foodName,
                            category,
                            price,
                            availability
                    );

                    menuDAO.addMenu(menu);

                    break;

                case 2:

                    menuDAO.displayMenu();

                    break;

                case 3:

                    System.out.print("Food ID : ");
                    menuDAO.searchMenu(sc.nextInt());

                    break;

                case 4:

                    System.out.print("Food ID : ");
                    int foodId = sc.nextInt();

                    System.out.print("New Price : ");
                    double newPrice = sc.nextDouble();

                    menuDAO.updatePrice(foodId, newPrice);

                    break;

                case 5:

                    System.out.print("Food ID : ");
                    menuDAO.deleteMenu(sc.nextInt());

                    break;

                case 6:

                    menuDAO.foodCount();

                    break;

                case 7:

                    return;

                default:

                    System.out.println("Invalid Choice.");
            }
        }
    }
    
    // ==========================================================
    // ORDER MANAGEMENT
    // ==========================================================

    public static void orderMenu() {

        while (true) {

            System.out.println("\n==========================================");
            System.out.println("            ORDER MANAGEMENT");
            System.out.println("==========================================");
            System.out.println("1. Place Order");
            System.out.println("2. View Orders");
            System.out.println("3. Search Orders");
            System.out.println("4. Update Order Status");
            System.out.println("5. Back");
            System.out.println("==========================================");
            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Customer ID : ");
                    int customerId = sc.nextInt();

                    Order order = new Order();

                    order.setCustomerId(customerId);
                    order.setOrderDate(new Date(System.currentTimeMillis()));
                    order.setTotalAmount(0);
                    order.setOrderStatus("PLACED");

                    List<OrderItem> items = new ArrayList<>();

                    while (true) {

                        System.out.println("\n----------- AVAILABLE MENU -----------");
                        menuDAO.displayMenu();

                        System.out.print("\nFood ID : ");
                        int foodId = sc.nextInt();

                        double foodPrice = menuDAO.getFoodPrice(foodId);

                        if (foodPrice <= 0) {

                            System.out.println("Invalid Food ID.");
                            continue;

                        }

                        System.out.print("Quantity : ");
                        int quantity = sc.nextInt();

                        OrderItem item = new OrderItem();

                        item.setFoodId(foodId);
                        item.setQuantity(quantity);
                        item.setItemTotal(foodPrice * quantity);

                        items.add(item);

                        System.out.print("Add More Items (Y/N) : ");
                        char ch = sc.next().charAt(0);

                        if (ch == 'N' || ch == 'n') {
                            break;
                        }
                    }

                    Payment payment = new Payment();

                    System.out.println("\n========== PAYMENT ==========");
                    System.out.println("1. Cash");
                    System.out.println("2. UPI");
                    System.out.println("3. Card");

                    System.out.print("Choose Payment Mode : ");
                    int mode = sc.nextInt();

                    switch (mode) {

                        case 1:
                            payment.setPaymentMode("CASH");
                            break;

                        case 2:
                            payment.setPaymentMode("UPI");
                            break;

                        case 3:
                            payment.setPaymentMode("CARD");
                            break;

                        default:
                            payment.setPaymentMode("CASH");
                    }

                    payment.setPaymentStatus("SUCCESS");
                    payment.setTransactionId("TXN" + System.currentTimeMillis());

                    boolean success =
                            orderService.placeOrder(
                                    order,
                                    items,
                                    payment);

                    if (success) {

                        System.out.println("\n====================================");
                        System.out.println("Order Placed Successfully.");
                        System.out.println("Payment Successful.");
                        System.out.println("Bill Generated.");
                        System.out.println("====================================");

                    } else {

                        System.out.println("\nOrder Failed.");

                    }

                    break;

                case 2:

                    orderService.getOrderDAO().displayOrders();

                    break;

                case 3:

                    System.out.print("Customer ID : ");

                    orderService.getOrderDAO().searchOrder(
                            sc.nextInt());

                    break;

                case 4:

                    System.out.print("Order ID : ");
                    int orderId = sc.nextInt();

                    sc.nextLine();

                    System.out.print("New Status : ");
                    String status = sc.nextLine();

                    orderService.getOrderDAO().updateStatus(
                            orderId,
                            status);

                    break;

                case 5:

                    return;

                default:

                    System.out.println("Invalid Choice.");
            }
        }
    } 
    
    
    // ==========================================================
    // BILL MANAGEMENT
    // ==========================================================

    public static void billMenu() {

        while (true) {

            System.out.println("\n==========================================");
            System.out.println("           BILL MANAGEMENT");
            System.out.println("==========================================");
            System.out.println("1. View Bill");
            System.out.println("2. Bill Count");
            System.out.println("3. Back");
            System.out.println("==========================================");
            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Order ID : ");

                    int orderId = sc.nextInt();

                    billDAO.displayBill(orderId);

                    break;

                case 2:

                    billDAO.billCount();

                    break;

                case 3:

                     return;

                default:

                    System.out.println("Invalid Choice.");
            }

        }

    }

    // ==========================================================
    // PAYMENT MANAGEMENT
    // ==========================================================

    public static void paymentMenu() {

        while (true) {

            System.out.println("\n==========================================");
            System.out.println("         PAYMENT MANAGEMENT");
            System.out.println("==========================================");
            System.out.println("1. View Payments");
            System.out.println("2. Search Payment");
            System.out.println("3. Update Payment Status");
            System.out.println("4. Delete Payment");
            System.out.println("5. Payment Count");
            System.out.println("6. Back");
            System.out.println("==========================================");
            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    paymentDAO.viewPayments();

                    break;

                case 2:

                    System.out.print("Payment ID : ");

                    paymentDAO.searchPayment(sc.nextInt());

                    break;

                case 3:

                    System.out.print("Payment ID : ");
                    int paymentId = sc.nextInt();

                    sc.nextLine();

                    System.out.print("New Status : ");
                    String status = sc.nextLine();

                    paymentDAO.updatePaymentStatus(paymentId, status);

                    break;

                case 4:

                    System.out.print("Payment ID : ");

                    paymentDAO.deletePayment(sc.nextInt());

                    break;

                case 5:

                    paymentDAO.paymentCount();

                    break;

                case 6:

                    return;

                default:

                    System.out.println("Invalid Choice.");
            }

        }

    }

} 
    