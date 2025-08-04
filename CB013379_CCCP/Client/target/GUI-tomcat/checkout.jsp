<html>
<head>
    <title>Checkout - Synex Outlet Store</title>

</head>
<body>
    <h1>Checkout</h1>
    <form action="checkout" method="post">
        <label for="itemCode">Item Code:</label>
        <input type="text" name="itemCode" id="itemCode">

        <label for="quantity">Quantity:</label>
        <input type="number" name="quantity" id="quantity">

        <label for="cashTendered">Cash Tendered:</label>
        <input type="number" step="0.01" name="cashTendered" id="cashTendered">

        <label for="discountRate">Discount Rate (%):</label>
        <input type="number" step="0.1" name="discountRate" id="discountRate">

        <button type="submit">Checkout</button>
    </form>

    <% if (request.getAttribute("change") != null) { %>
    <div class="message">
        Change: <%= request.getAttribute("change") %>
    </div>
    <% } %>
</body>
</html>
