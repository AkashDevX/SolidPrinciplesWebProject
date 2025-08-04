<%@ page import="java.util.List" %>
<%@ page import="org.main.billing.Item" %>

<html>
<head>
    <title>Reorder Items Report - Synex Outlet Store</title>

</head>
<body>
    <h1>Reorder Items Report</h1>

    <%
        List<Item> reorderItems = (List<Item>) request.getAttribute("reorderItems");

        if (reorderItems != null && !reorderItems.isEmpty()) {
    %>
        <table>
            <thead>
                <tr>
                    <th>Item Code</th>
                    <th>Item Name</th>
                    <th>Quantity</th>
                </tr>
            </thead>
            <tbody>
            <%
                for (Item item : reorderItems) {
            %>
                <tr>
                    <td><%= item.getCode() %></td>
                    <td><%= item.getName() %></td>
                    <td><%= item.getQuantity() %></td>
                </tr>
            <%
                }
            %>
            </tbody>
        </table>
    <%
        } else {
    %>
        <p class="no-data">No reorder items available.</p>
    <%
        }
    %>

</body>
</html>
