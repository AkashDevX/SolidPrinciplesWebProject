package org.main.servlet;

import org.main.facade.StoreFacade;
import org.main.billing.Item;
import org.main.reporting.BillReport;
import org.main.reporting.SaleReport;
import org.main.reporting.StockReport;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/reports")
public class ReportsServlet extends HttpServlet {
    private StoreFacade storeFacade;

    @Override
    public void init() throws ServletException {
        storeFacade = new StoreFacade();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String reportType = request.getParameter("reportType");

        if ("stock".equals(reportType)) {
            List<StockReport> stockReports = storeFacade.getStockReport();
            if (stockReports != null && !stockReports.isEmpty()) {
                request.setAttribute("stockReports", stockReports);
            } else {
                request.setAttribute("stockReports", null);  // No stock reports found
            }
            request.getRequestDispatcher("/stockReport.jsp").forward(request, response);

        } else if ("reorder".equals(reportType)) {
            List<Item> reorderItems = storeFacade.getReorderItems();
            if (reorderItems != null && !reorderItems.isEmpty()) {
                request.setAttribute("reorderItems", reorderItems);
            } else {
                request.setAttribute("reorderItems", null);  // No reorder items found
            }
            request.getRequestDispatcher("/reorderReport.jsp").forward(request, response);

        } else if ("sales".equals(reportType)) {
            String date = request.getParameter("date");
            List<SaleReport> sales = storeFacade.getTotalSales(date);
            if (sales != null && !sales.isEmpty()) {
                request.setAttribute("sales", sales);
            } else {
                request.setAttribute("sales", null);  // No sales found
            }
            request.getRequestDispatcher("/totalSalesReport.jsp").forward(request, response);

        } else if ("bills".equals(reportType)) {
            List<BillReport> billReports = storeFacade.getBillReport();
            if (billReports != null && !billReports.isEmpty()) {
                request.setAttribute("billReports", billReports);
            } else {
                request.setAttribute("billReports", null);  // No bills found
            }
            request.getRequestDispatcher("/billReport.jsp").forward(request, response);
        }
    }
}
