<%@ page import="java.util.List" %>
<%@ page import="org.main.reporting.StockReport" %>

<html>
<head>
    <title>Stock Report - Synex Outlet Store</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css"> <!-- Font Awesome for icons -->
    <style>
        /* Global Styling */
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            background: linear-gradient(135deg, #1d3557, #457b9d, #a8dadc, #f1faee, #e63946);
            background-size: 300% 300%;
            animation: gradientShift 15s ease infinite;
            color: #f8f9fa;
            font-family: 'Poppins', sans-serif;
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            flex-direction: column; /* Align items vertically */
            position: relative;
            padding: 20px; /* Add padding around the page */
        }

        @keyframes gradientShift {
            0% { background-position: 0% 50%; }
            50% { background-position: 100% 50%; }
            100% { background-position: 0% 50%; }
        }

        /* Header Message Styling */
        .header-message {
            position: absolute; /* Positioning it in the top left corner */
            top: 20px; /* Space from the top */
            left: 20px; /* Space from the left */
            background: rgba(0, 0, 0, 0.7); /* Semi-transparent background */
            color: #ffffff; /* White text */
            padding: 10px 15px; /* Padding around the text */
            border-radius: 8px; /* Rounded corners */
            font-size: 1.2em; /* Font size */
            display: flex; /* Flex for icon alignment */
            align-items: center; /* Center the items */
            box-shadow: 0px 2px 5px rgba(0, 0, 0, 0.5); /* Shadow for depth */
        }

        /* Logo Styling */
        .logo {
            margin-right: 10px; /* Space between logo and text */
            font-size: 1.5em; /* Size of the logo (icon) */
        }

        /* Container Styling */
        .container {
            width: 80%; /* Set width of form container to 80% of the viewport */
            max-width: 800px; /* Set max-width for form container */
            background: rgba(0, 0, 0, 0.7); /* Semi-transparent background for the form */
            padding: 40px;
            border-radius: 12px; /* Rounded corners */
            box-shadow: 0px 4px 10px rgba(0, 0, 0, 0.3); /* Shadow for depth */
            text-align: left; /* Align text to the left */
            margin: 20px 0; /* Margin for spacing */
        }

        /* Header Styling */
        h1 {
            font-size: 2.5em;
            color: #ffffff;
            margin-bottom: 20px; /* Margin for spacing */
            text-align: center; /* Center the header */
            text-shadow: 2px 2px 10px rgba(0, 0, 0, 0.5);
        }

        /* Table Styling */
        table {
            width: 100%; /* Full width */
            border-collapse: collapse; /* Remove spacing between table cells */
            margin-top: 20px; /* Space above the table */
        }

        th, td {
            padding: 15px; /* Padding inside table cells */
            text-align: left; /* Align text to the left */
            border-bottom: 1px solid #dddddd; /* Bottom border */
            cursor: pointer; /* Pointer cursor for rows */
        }

        th {
            background: linear-gradient(135deg, #4c669f, #3b5998); /* Header background */
            color: #ffffff; /* White text */
        }

        tr:hover {
            background-color: rgba(255, 255, 255, 0.1); /* Light background on row hover */
        }

        .no-data {
            text-align: center; /* Center no data message */
            color: #f8f9fa; /* White text */
            font-size: 1.5em; /* Larger font size */
            margin-top: 20px; /* Space above the message */
        }

        /* Popup Styling */
        .popup {
            display: none; /* Hidden by default */
            position: fixed; /* Fixed position */
            z-index: 100; /* On top */
            left: 0;
            top: 0;
            width: 100%;
            height: 100%;
            overflow: auto; /* Enable scroll if needed */
            background-color: rgba(0, 0, 0, 0.8); /* Background color */
            padding-top: 60px; /* Space for the close button */
        }

        /* Popup Content */
        .popup-content {
            background-color: #282c34; /* Dark background */
            margin: 5% auto; /* 15% from the top and centered */
            padding: 20px;
            border: 1px solid #888;
            width: 80%; /* Could be more or less, depending on screen size */
            border-radius: 12px; /* Rounded corners */
            color: #f8f9fa; /* Light text color */
            box-shadow: 0px 4px 15px rgba(0, 0, 0, 0.5); /* Subtle shadow for depth */
            animation: fadeIn 0.3s; /* Fade-in effect for popup */
        }

        /* Close Button */
        .close {
            color: #ff5e5e; /* Red color for close button */
            float: right; /* Right aligned */
            font-size: 28px; /* Larger font size */
            font-weight: bold; /* Bold text */
        }

        .close:hover,
        .close:focus {
            color: #ff0000; /* Change color on hover */
            text-decoration: none;
            cursor: pointer; /* Pointer cursor */
        }

        /* Animation for popup */
        @keyframes fadeIn {
            from { opacity: 0; }
            to { opacity: 1; }
        }

        /* Responsive Design */
        @media (max-width: 768px) {
            h1 {
                font-size: 2em; /* Smaller font size for header */
            }

            .container {
                padding: 20px; /* Less padding on smaller screens */
            }

            th, td {
                font-size: 0.9em; /* Smaller font size for table */
            }
        }
    </style>
</head>
<body>
    <div class="header-message">
        <span class="logo"><i class="fas fa-user-circle"></i></span> <!-- User icon -->
        Hi Akash
    </div>
    <div class="container">
        <h1>Stock Report</h1>

        <%
            List<StockReport> stockReports = (List<StockReport>) request.getAttribute("stockReports");
            int offset = 0; // Set a default value
            int limit = 10; // Set a default value

            // You may retrieve these values from the request parameters if needed
            if (request.getParameter("offset") != null) {
                offset = Integer.parseInt(request.getParameter("offset"));
            }

            if (request.getParameter("limit") != null) {
                limit = Integer.parseInt(request.getParameter("limit"));
            }

            request.setAttribute("offset", offset);
            request.setAttribute("limit", limit);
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
                <tr onclick="showPopup('<%= stock.getItemCode() %>', '<%= stock.getItemName() %>', '<%= stock.getPurchaseDate() %>', '<%= stock.getExpiryDate() %>', <%= stock.getQuantity() %>)">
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
        <div class="pagination">
                    <%
                        // Enable the "Load More" button if more data is available
                        if (stockReports.size() == limit) {
                    %>
                        <form action="/stockReport" method="post">
                            <input type="hidden" name="offset" value="<%= offset + limit %>"/>
                            <input type="hidden" name="limit" value="<%= limit %>"/>
                            <button type="submit" class="load-more">Load More</button>
                        </form>
                    <%
                        }
                    %>
                </div>

                <% }    else { %>
        <p class="no-data">No stock data available.</p>
        <% } %>
    </div>

    <!-- Popup for Row Details -->
    <div id="myModal" class="popup">
        <div class="popup-content">
            <span class="close" onclick="closePopup()">&times;</span>
            <h2>Stock Details</br></br></h2>
            <p id="popup-details"></p>
        </div>
    </div>

    <script>
        // Function to show popup with details
        function showPopup(itemCode, itemName, purchaseDate, expiryDate, quantity) {
            var details = `Item Code: ${itemCode}</br></br>Item Name: ${itemName}</br></br>Purchase Date: ${purchaseDate}</br></br>Expiry Date: ${expiryDate}</br></br>Quantity: ${quantity}`;
            document.getElementById('popup-details').innerHTML = details;
            document.getElementById('myModal').style.display = "block"; // Show the modal
        }

        // Function to close the popup
        function closePopup() {
            document.getElementById('myModal').style.display = "none"; // Hide the modal
        }

        // Close the popup when clicking outside of it
        window.onclick = function(event) {
            var modal = document.getElementById('myModal');
            if (event.target == modal) {
                closePopup();
            }
        }
    </script>
</body>
</html>
