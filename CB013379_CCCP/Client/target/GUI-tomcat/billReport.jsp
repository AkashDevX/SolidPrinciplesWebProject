<%@ page import="java.util.List" %>
<%@ page import="org.main.reporting.BillReport" %>  <!-- Import your BillReport class -->

<html>
<head>
    <title>Bill Report - Synex Outlet Store</title>

</head>
<body>
    <h1>Bill Report</h1>

    <%
        List<BillReport> billReports = (List<BillReport>) request.getAttribute("billReports");
        if (billReports != null && !billReports.isEmpty()) {
    %>
    <table>
        <thead>
            <tr>
                <th>Bill ID</th>
                <th>Total Amount</th>
                <th>Discount</th>
                <th>Cash Tendered</th>
                <th>Change</th>
                <th>Serial Number</th>
                <th>Bill Date</th>
            </tr>
        </thead>
        <tbody>
        <%
            for (BillReport bill : billReports) {
        %>
            <tr>
                <td><%= bill.getBillId() %></td>
                <td><%= bill.getTotalAmount() %></td>
                <td><%= bill.getDiscount() %></td>
                <td><%= bill.getCashTendered() %></td>
                <td><%= bill.getChangeAmount() %></td>
                <td><%= bill.getSerialNumber() %></td>
                <td><%= bill.getBillDate() %></td>
            </tr>
        <%
            }
        %>
        </tbody>
    </table>
    <% } else { %>
    <p class="no-data">No bill data available.</p>
    <% } %>
</body>
</html>
