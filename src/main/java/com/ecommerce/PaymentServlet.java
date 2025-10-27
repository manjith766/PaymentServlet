package com.ecommerce;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class PaymentServlet extends HttpServlet {

    // ✅ FIXED: Changed 'doget' to 'doGet'
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String orderId = request.getParameter("orderId");
        String amount = request.getParameter("amount");
        String customer = request.getParameter("customer");
        String email = request.getParameter("email");

        // Set attributes for JSP
        request.setAttribute("orderId", orderId);
        request.setAttribute("amount", amount);
        request.setAttribute("customer", customer);
        request.setAttribute("email", email);

        RequestDispatcher dispatcher = request.getRequestDispatcher("/payment-form.jsp");
        dispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String orderId = request.getParameter("orderId");
        String amount = request.getParameter("amount");
        String cardNumber = request.getParameter("cardNumber");
        String expiry = request.getParameter("expiry");
        String cvv = request.getParameter("cvv");
        String cardHolder = request.getParameter("cardHolder");

        // Process payment
        boolean paymentSuccess = processPayment(cardNumber);
        String paymentId = "PAY" + System.currentTimeMillis();
        String transactionId = "TXN" + System.currentTimeMillis();

        // Get last 4 digits of card
        String cardLastFour = cardNumber.length() > 4 ?
                cardNumber.substring(cardNumber.length() - 4) : cardNumber;

        // Save payment to database
        String status = paymentSuccess ? "SUCCESS" : "FAILED";
        DatabaseUtil.savePayment(paymentId, orderId, Double.parseDouble(amount),
                cardLastFour, status, transactionId);

        // Update order status
        DatabaseUtil.updateOrderStatus(orderId, status);

        // Show result
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Payment Result</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; margin: 40px; }");
        out.println(".success { color: #2e7d32; background: #e8f5e8; padding: 20px; border-radius: 8px; }");
        out.println(".failed { color: #d32f2f; background: #ffebee; padding: 20px; border-radius: 8px; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");

        if (paymentSuccess) {
            out.println("<div class='success'>");
            out.println("<h1>✅ Payment Successful!</h1>");
            out.println("<p><strong>Order ID:</strong> " + orderId + "</p>");
            out.println("<p><strong>Amount:</strong> $" + amount + "</p>");
            out.println("<p><strong>Transaction ID:</strong> " + transactionId + "</p>");
            out.println("<p><strong>Card:</strong> **** **** **** " + cardLastFour + "</p>");
            out.println("</div>");
        } else {
            out.println("<div class='failed'>");
            out.println("<h1>❌ Payment Failed</h1>");
            out.println("<p>Sorry, your payment could not be processed. Please try again.</p>");
            out.println("</div>");
        }

        out.println("<br>");
        out.println("<a href='http://localhost:8080/cart-war'>← Back to Shopping</a>");
        out.println("</body>");
        out.println("</html>");
    }

    private boolean processPayment(String cardNumber) {
        // Simulate payment processing
        if (cardNumber == null || cardNumber.replace(" ", "").length() != 16) {
            return false;
        }

        // Cards starting with 4 (Visa) are always successful
        // Other cards have 20% failure rate
        if (cardNumber.startsWith("4")) {
            return true;
        } else {
            return Math.random() > 0.2;
        }
    }
}