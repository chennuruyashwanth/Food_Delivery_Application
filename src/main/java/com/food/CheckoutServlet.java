package com.food;

import java.io.IOException;
import java.sql.Timestamp;

import com.tap.DAOImpl.OrderDAOImpl;
import com.tap.DAOImpl.OrderItemDAOImpl;
import com.tap.Model.Cart;
import com.tap.Model.CartItem;
import com.tap.Model.Order;
import com.tap.Model.OrderItem;
import com.tap.Model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        System.out.println("===== CHECKOUT SERVLET CALLED =====");

        HttpSession session = req.getSession();

        User user = (User) session.getAttribute("user");
        Cart cart = (Cart) session.getAttribute("cart");

        System.out.println("User = " + user);
        System.out.println("Cart = " + cart);

        if (user == null) {
            resp.sendRedirect("login.html");
            return;
        }

        if (cart == null || cart.getItems().isEmpty()) {
            resp.sendRedirect("cart.jsp");
            return;
        }

        Integer restaurantId =
                (Integer) session.getAttribute("restaurantId");

        if (restaurantId == null) {
            resp.sendRedirect("cart.jsp");
            return;
        }

        String paymentMode =
                req.getParameter("paymentMode");

        double totalAmount = 0;

        for (CartItem item : cart.getItems().values()) {
            totalAmount += item.getTotalPrice();
        }

        Order order = new Order();

        order.setUserId(user.getUserId());
        order.setRestaurantId(restaurantId);
        order.setOrderDate(new Timestamp(System.currentTimeMillis()));
        order.setPaymentMethod(paymentMode);
        order.setStatus("Placed");
        order.setTotalAmount(totalAmount);

        OrderDAOImpl orderDAO = new OrderDAOImpl();
        
        System.out.println("================================");
        System.out.println("Status = " + order.getStatus());
        System.out.println("Payment Method = " + order.getPaymentMethod());
        System.out.println("Restaurant Id = " + order.getRestaurantId());
        System.out.println("Total Amount = " + order.getTotalAmount());
        System.out.println("================================");

        int orderId = orderDAO.addOrder(order);

        System.out.println("Generated Order ID = " + orderId);

        if (orderId <= 0) {
            System.out.println("Order insertion failed");
            resp.sendRedirect("cart.jsp");
            return;
        }

        OrderItemDAOImpl orderItemDAO =
                new OrderItemDAOImpl();

        for (CartItem item : cart.getItems().values()) {

            OrderItem orderItem = new OrderItem();

            orderItem.setOrderId(orderId);
            orderItem.setMenuId(item.getMenuId());
            orderItem.setQuantity(item.getQuantity());
            orderItem.setItemTotal(item.getTotalPrice());

            orderItemDAO.addOrder(orderItem);
        }

        session.setAttribute("orderId", orderId);
        session.setAttribute("paymentMode", paymentMode);
        session.setAttribute("totalAmount", totalAmount);

        session.removeAttribute("cart");
        session.removeAttribute("restaurantId");

        System.out.println("Order Saved Successfully");
        System.out.println("Order ID = " + orderId);

        resp.sendRedirect("orderConfirmation.jsp");
    }
}