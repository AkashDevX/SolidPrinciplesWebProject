<%@ page import="java.util.List" %>
<%@ page import="org.main.billing.Item" %>

<html>
<head>
    <title>Reorder Items Report - Synex Outlet Store</title>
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
    </div>
</body>
</html>
