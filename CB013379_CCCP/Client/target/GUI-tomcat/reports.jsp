<html>
<head>
    <title>Reports Menu - Synex Outlet Store</title>

</head>
<body>
    <h1>Reports Menu</h1>

    <div class="button-container">
        <!-- Stock Report -->
        <form action="stockReport" method="get">
            <button type="submit">View Stock Report</button>
        </form>

        <!-- Bill Report -->
        <form action="billReport" method="get">
            <button type="submit">View Bill Report</button>
        </form>

        <!-- Reorder Report -->
        <form action="reorderReport" method="get">
            <button type="submit">View Reorder Report</button>
        </form>
    </div>

    <!-- Sales Report -->
    <form action="totalSalesReport" method="get">
        <label for="date">Select Date:</label>
        <input type="date" name="date" id="date">
        <button type="submit">View Total Sales Report</button>
    </form>

</body>
</html>
