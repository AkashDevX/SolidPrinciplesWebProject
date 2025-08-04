<%@ page import="java.util.List" %>
<%@ page import="org.main.reporting.StockReport" %>

<html>
<head>
    <title>Stock Report - Synex Outlet Store</title>

</head>
<body>
    <h1>Stock Report</h1>

    <%
        List<StockReport> stockReports = (List<StockReport>) request.getAttribute("stockReports");
        if (stockReports != null && !stockReports.isEmpty()) {
    %>
    <table>
        <thead>
            <tr>
                <th>Item Code</th>
                <th>Item Name</th>
                <th>Purchase Date</th>
                <th>Expiry Date</th>
                <th>Quantity</th>
            </tr>
        </thead>
        <tbody>
        <%
            for (StockReport stock : stockReports) {
        %>
            <tr>
                <td><%= stock.getItemCode() %></td>
                <td><%= stock.getItemName() %></td>
                <td><%= stock.getPurchaseDate() %></td>
                <td><%= stock.getExpiryDate() %></td>
                <td><%= stock.getQuantity() %></td>
            </tr>
        <%
            }
        %>
        </tbody>
    </table>
    <% } else { %>
    <p class="no-data">No stock data available.</p>
    <% } %>
</body>
</html>
