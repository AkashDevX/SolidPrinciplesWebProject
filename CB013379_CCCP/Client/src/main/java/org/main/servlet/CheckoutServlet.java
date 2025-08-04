package org.main.servlet;

import org.main.billing.Item;
import org.main.facade.StoreFacade;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {
    private StoreFacade storeFacade;

    @Override
    public void init() throws ServletException {
        storeFacade = new StoreFacade();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String itemCode = request.getParameter("itemCode");
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        if (itemCode != null && !itemCode.isEmpty()) {
            Item item = storeFacade.getItemByCode(itemCode);

            PrintWriter out = response.getWriter();
            if (item != null) {
                out.print("{\"success\": true, \"item\": {\"name\": \"" + item.getName() + "\", \"price\": " + item.getPrice() + "}}");
            } else {
                out.print("{\"success\": false, \"message\": \"Invalid Item Code\"}");
            }
            out.flush();
        } else {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write("{\"success\": false, \"message\": \"Item code is required\"}");
        }
    }



    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Item> items = new ArrayList<>();

        // Get the item codes and quantities from the request
        String[] itemCodes = request.getParameterValues("itemCode");
        String[] quantities = request.getParameterValues("quantity");



        for (int i = 0; i < itemCodes.length; i++) {
            Item item = storeFacade.getItemByCode(itemCodes[i]);
            if (item != null) {
                item.setQuantity(Integer.parseInt(quantities[i]));
                items.add(item);

                System.out.println(items);

            }
        }



        double cashTendered = Double.parseDouble(request.getParameter("cashTendered"));
        double discountRate = Double.parseDouble(request.getParameter("discountRate")) / 100.0;

        // Calculate the total amount manually inside the servlet
        double totalAmount = 0;
        for (Item item : items) {
            totalAmount += item.getPrice() * item.getQuantity();
        }

        // Calculate discount amount and final amount
        double discountAmount = totalAmount * discountRate;
        double finalAmount = totalAmount - discountAmount;
        double change = cashTendered - finalAmount;

        // Set attributes for the bill summary to be displayed in the response
        request.setAttribute("items", items);
        request.setAttribute("totalAmount", totalAmount);
        request.setAttribute("discountAmount", discountAmount);
        request.setAttribute("finalAmount", finalAmount);
        request.setAttribute("cashTendered", cashTendered);
        request.setAttribute("change", change);

        // Generate the bill summary and process payment
        storeFacade.processPayment(items, cashTendered); // Update inventory, deduct stock, etc.
        storeFacade.generateBill(items, cashTendered, change, discountRate); // Save the transaction to the database

        // Display the bill summary in the response HTML
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><head><title>Bill Summary</title></head><body>");
        out.println("<h1>Bill Summary</h1>");
        out.println("<table border='1'>");
        out.println("<tr><th>Item Name</th><th>Quantity</th><th>Price</th><th>Total</th></tr>");

        // Display each item in the bill summary
        for (Item item : items) {
            double itemTotal = item.getPrice() * item.getQuantity();
            out.println("<tr><td>" + item.getName() + "</td><td>" + item.getQuantity() + "</td><td>Rs. " + item.getPrice() + "</td><td>Rs. " + itemTotal + "</td></tr>");
        }

        out.println("</table>");
        out.println("<p><b>Total Amount:</b> Rs. " + totalAmount + "</p>");
        out.println("<p><b>Discount Amount:</b> Rs. " + discountAmount + "</p>");
        out.println("<p><b>Final Amount:</b> Rs. " + finalAmount + "</p>");
        out.println("<p><b>Cash Tendered:</b> Rs. " + cashTendered + "</p>");
        out.println("<p><b>Change:</b> Rs. " + change + "</p>");
        out.println("<form action='/checkout' method='post'>");
        out.println("<input type='hidden' name='cashTendered' value='" + cashTendered + "'>");
        out.println("<input type='hidden' name='discountRate' value='" + (discountRate * 100) + "'>");

        // Add hidden inputs for each item
        for (Item item : items) {
            out.println("<input type='hidden' name='itemCode[]' value='" + item.getCode() + "'>");
            out.println("<input type='hidden' name='quantity[]' value='" + item.getQuantity() + "'>");
        }

//        out.println("<input type='submit' value='Confirm Checkout'></form>");
        out.println("</body></html>");
    }
}
