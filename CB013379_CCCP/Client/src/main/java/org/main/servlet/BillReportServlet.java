package org.main.servlet;

import org.main.reporting.BillReport;
import org.main.facade.StoreFacade;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/billReport")
public class BillReportServlet extends HttpServlet {
    private StoreFacade storeFacade;

    @Override
    public void init() throws ServletException {
        storeFacade = new StoreFacade();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<BillReport> billReports = storeFacade.getBillReport();

        // Log and set bill report data
        System.out.println("Bill Report Data: " + billReports);
        request.setAttribute("billReports", billReports);

        // Forward to the JSP for rendering
        request.getRequestDispatcher("/billReport.jsp").forward(request, response);
    }
}
