package com.food;

import java.io.IOException;
import java.util.List;

import com.tap.DAOImpl.OrderDAOImpl;
import com.tap.Model.Order;
import com.tap.Model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/orderHistory")
public class OrderHistoryServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();

        User user = (User) session.getAttribute("user");

        if(user == null) {
            resp.sendRedirect("login.html");
            return;
        }

        OrderDAOImpl orderDAO = new OrderDAOImpl();

        List<Order> orders =
                orderDAO.getOrdersByUserId(user.getUserId());

        req.setAttribute("orders", orders);

        req.getRequestDispatcher("orderHistory.jsp")
           .forward(req, resp);
    }
}