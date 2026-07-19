package com.foodapp.service;

import com.foodapp.dao.CustomerDAO;
import com.foodapp.dao.MenuDAO;
import com.foodapp.dao.OrderDAO;

public class FoodService {

    private CustomerDAO customerDAO = new CustomerDAO();

    private MenuDAO menuDAO = new MenuDAO();

    private OrderDAO orderDAO = new OrderDAO();

    public CustomerDAO getCustomerDAO() {

        return customerDAO;

    }

    public MenuDAO getMenuDAO() {

        return menuDAO;

    }

    public OrderDAO getOrderDAO() {

        return orderDAO;

    }

}