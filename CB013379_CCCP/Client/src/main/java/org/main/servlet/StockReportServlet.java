package org.main.servlet;

import org.main.reporting.StockReport;
import org.main.facade.StoreFacade;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/stockReport")
public class StockReportServlet extends HttpServlet {
    private StoreFacade storeFacade;

    @Override
    public void init() throws ServletException {
        storeFacade = new StoreFacade();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<StockReport> stockReports = storeFacade.getStockReport();

        // Log and set stock report data
        System.out.println("Stock Report Data: " + stockReports);
        request.setAttribute("stockReports", stockReports);

        // Forward to the JSP for rendering
        request.getRequestDispatcher("/stockReport.jsp").forward(request, response);



        int offset = Integer.parseInt(request.getParameter("offset"));
        int limit = Integer.parseInt(request.getParameter("limit"));

        List<StockReport> stockReportss = storeFacade.fetchAdditionalStockReports(offset, limit);

        request.setAttribute("stockReports", stockReportss);
        request.setAttribute("offset", offset);
        request.setAttribute("limit", limit);

        request.getRequestDispatcher("/stockReport.jsp").forward(request, response);
    }
}
