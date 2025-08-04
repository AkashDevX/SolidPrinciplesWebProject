package org.main.servlet;

import org.main.reporting.SaleReport;
import org.main.facade.StoreFacade;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/salesReport")
public class SalesReportServlet extends HttpServlet {
    private StoreFacade storeFacade;

    @Override
    public void init() throws ServletException {
        storeFacade = new StoreFacade();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String date = request.getParameter("date");
        List<SaleReport> sales = storeFacade.getTotalSales(date);

        // Log and set sales report data
        System.out.println("Sales Report Data: " + sales);
        request.setAttribute("sales", sales);

        // Forward to the JSP for rendering
        request.getRequestDispatcher("/totalSalesReport.jsp").forward(request, response);
    }
}
