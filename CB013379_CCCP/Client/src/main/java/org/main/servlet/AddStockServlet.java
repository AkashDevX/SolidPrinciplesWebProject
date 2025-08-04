package org.main.servlet;

import org.main.facade.StoreFacade;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/addStock")
public class AddStockServlet extends HttpServlet {
    private StoreFacade storeFacade;

    @Override
    public void init() throws ServletException {
        storeFacade = new StoreFacade();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String itemCode = request.getParameter("itemCode");
        int quantity = Integer.parseInt(request.getParameter("quantity"));
        String purchaseDate = request.getParameter("purchaseDate");
        String expiryDate = request.getParameter("expiryDate");
        String itemName=request.getParameter("itemName");
        double itemPrice= Double.parseDouble(request.getParameter("itemPrice"));
        storeFacade.addNewStock(itemCode,itemName,itemPrice ,quantity, purchaseDate, expiryDate);

        request.setAttribute("message", "Stock added successfully.");
        request.getRequestDispatcher("/addStock.jsp").forward(request, response);
    }
}
