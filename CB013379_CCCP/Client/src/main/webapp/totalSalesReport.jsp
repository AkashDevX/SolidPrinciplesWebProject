<%@ page import="java.util.List" %>
<%@ page import="org.main.reporting.SaleReport" %>

<html>
<head>
    <title>Total Sales Report</title>
</head>
<body>
    <h1>Total Sales Report</h1>

    <%
        List<SaleReport> sales = (List<SaleReport>) request.getAttribute("sales");

        if (sales != null && !sales.isEmpty()) {
    %>
            <table border="1">
                <thead>
                    <tr>
                        <th>Item Name</th>
                        <th>Item Code</th>
                        <th>Quantity</th>
                        <th>Revenue</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                        for (SaleReport sale : sales) {
                    %>
                            <tr>
                                <td><%= sale.getItemName() %></td>
                                <td><%= sale.getItemCode() %></td>
                                <td><%= sale.getTotalQuantity() %></td>
                                <td><%= sale.getTotalRevenue() %></td>
                            </tr>
                    <%
                        }
                    %>
                </tbody>
            </table>
    <%
        } else {
    %>
            <p>No sales data available.</p>
    <%
        }
    %>

</body>
</html>
