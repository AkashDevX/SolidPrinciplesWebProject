<%@ page import="java.util.List" %>
<%@ page import="org.main.reporting.BillReport" %>

<html>
<head>
    <title>Bill Report - Synex Outlet Store</title>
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

        /* Modal Styles */
        .modal {
            display: none; /* Hidden by default */
            position: fixed; /* Stay in place */
            z-index: 1; /* Sit on top */
            left: 0;
            top: 0;
            width: 100%; /* Full width */
            height: 100%; /* Full height */
            overflow: auto; /* Enable scroll if needed */
            background-color: rgba(0, 0, 0, 0.7); /* Black w/ opacity */
        }

        .modal-content {
            background-color: rgba(255, 255, 255, 0.9); /* White background with slight transparency */
            margin: 15% auto; /* 15% from the top and centered */
            padding: 20px; /* Padding */
            border: 1px solid #888; /* Border */
            width: 70%; /* Could be more or less, depending on screen size */
            border-radius: 8px; /* Rounded corners */
            box-shadow: 0px 4px 10px rgba(0, 0, 0, 0.3); /* Shadow for depth */
            animation: fadeIn 0.4s; /* Fade in animation */
            font-color:black;
        }

        @keyframes fadeIn {
            from {opacity: 0;}
            to {opacity: 1;}
        }

        .close {
            color: #aaa; /* Gray color */
            float: right; /* Float to the right */
            font-size: 28px; /* Size */
            font-weight: bold; /* Bold */
        }

        .close:hover,
        .close:focus {
            color: black; /* Change color on hover */
            text-decoration: none; /* No underline */
            cursor: pointer; /* Pointer cursor */
        }

        /* Popup Details Styling */
        #popup-details {
            line-height: 1.6; /* Improve readability */
            color: #333; /* Dark text for details */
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
                <tr onclick="showPopup('<%= bill.getBillId() %>', '<%= bill.getTotalAmount() %>', '<%= bill.getDiscount() %>', '<%= bill.getCashTendered() %>', '<%= bill.getChangeAmount() %>', '<%= bill.getSerialNumber() %>', '<%= bill.getBillDate() %>')">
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
    </div>

    <!-- Modal for displaying bill details -->
    <div id="myModal" class="modal">
        <div class="modal-content">
            <span class="close" onclick="closePopup()">&times;</span>
            <h2>Bill Details</h2>
            <p id="popup-details"></p>
        </div>
    </div>

    <script>
        // Function to show popup
        function showPopup(billId, totalAmount, discount, cashTendered, change, serialNumber, billDate) {
            const details = `
                <strong>Bill ID:</strong> ${billId}<br>
                <strong>Total Amount:</strong> $${totalAmount}<br>
                <strong>Discount:</strong> $${discount}<br>
                <strong>Cash Tendered:</strong> $${cashTendered}<br>
                <strong>Change:</strong> $${change}<br>
                <strong>Serial Number:</strong> ${serialNumber}<br>
                <strong>Bill Date:</strong> ${billDate}
            `;
            document.getElementById("popup-details").innerHTML = details;
            document.getElementById("myModal").style.display = "block"; // Show modal
        }

        // Function to close the popup
        function closePopup() {
            document.getElementById("myModal").style.display = "none"; // Hide modal
        }

        // Close the modal when the user clicks anywhere outside of the modal
        window.onclick = function(event) {
            const modal = document.getElementById("myModal");
            if (event.target === modal) {
                modal.style.display = "none"; // Hide modal
            }
        }
    </script>
</body>
</html>
