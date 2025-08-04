package org.main.servlet;

import org.main.billing.Item;
import org.main.facade.StoreFacade;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/reorderReport")
public class ReorderReportServlet extends HttpServlet {
    private StoreFacade storeFacade;

    @Override
    public void init() throws ServletException {
        storeFacade = new StoreFacade();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Item> reorderItems = storeFacade.getReorderItems();

        // Log and set reorder items data
        System.out.println("Reorder Items Data: " + reorderItems);
        request.setAttribute("reorderItems", reorderItems);

        // Forward to the JSP for rendering
        request.getRequestDispatcher("/reorderReport.jsp").forward(request, response);
    }
}
