<html>
<head>
    <title>Add Stock - Synex Outlet Store</title>

</head>
<body>
    <h1>Add Stock</h1>
    <form action="addStock" method="post">
        <label for="itemCode">Item Code:</label>
        <input type="text" name="itemCode" id="itemCode">

        <label for="quantity">Quantity:</label>
        <input type="number" name="quantity" id="quantity">

        <label for="purchaseDate">Purchase Date:</label>
        <input type="date" name="purchaseDate" id="purchaseDate">

        <label for="expiryDate">Expiry Date:</label>
        <input type="date" name="expiryDate" id="expiryDate">

        <button type="submit">Add Stock</button>
    </form>

    <% if (request.getAttribute("message") != null) { %>
    <div class="message">
        <%= request.getAttribute("message") %>
    </div>
    <% } %>
</body>
</html>
