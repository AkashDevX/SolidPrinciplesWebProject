<html>
<head>
    <title>View Reports - Synex Outlet Store</title>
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

        /* Button Container Styling */
        .button-container {
            display: flex; /* Align buttons horizontally */
            flex-direction: column; /* Stack buttons vertically */
            gap: 15px; /* Space between buttons */
            align-items: center; /* Center buttons */
        }

        /* Button Styling */
        button {
            padding: 15px 30px; /* Padding for the button */
            background: linear-gradient(135deg, #4c669f, #3b5998);
            color: #ffffff; /* White text on button */
            border: none; /* No border */
            border-radius: 8px; /* Rounded corners */
            font-size: 1.5em; /* Larger button font size */
            cursor: pointer; /* Pointer cursor for button */
            transition: background 0.3s ease, transform 0.3s ease; /* Transition for button hover effects */
            font-weight: bold;
            display: block; /* Full width button */
        }

        /* Button Hover Effect */
        button:hover {
            background: linear-gradient(135deg, #ff4b1f, #ff416c); /* Change color on hover */
            transform: scale(1.05); /* Slightly enlarge on hover */
        }

        /* Form Element Styling */
        input {
            padding: 10px; /* Padding for input */
            margin-bottom: 20px; /* Space between input fields */
            border: none; /* Remove default border */
            border-radius: 8px; /* Rounded corners */
            background: #f1faee; /* Light background for inputs */
            color: #333; /* Dark text for input */
            font-size: 1em; /* Input font size */
            width: 100%; /* Full width input */
            max-width: 400px; /* Max width for input */
            box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1); /* Light shadow for inputs */
        }

        /* Date Label Styling */
        label {
            font-size: 1.2em; /* Label font size */
            margin-bottom: 10px; /* Space below label */
            display: block; /* Block display for labels */
            color: #ffffff; /* White text */
        }

        /* Responsive Design */
        @media (max-width: 768px) {
            h1 {
                font-size: 2em; /* Smaller font size for header */
            }

            .container {
                padding: 20px; /* Less padding on smaller screens */
            }

            button {
                font-size: 1.2em; /* Smaller button font size */
            }

            input {
                max-width: 100%; /* Full width on small screens */
            }
        }
    </style>
</head>
<body>
    <div class="header-message">
        <span class="logo"><i class="fas fa-user-circle"></i></span> <!-- User icon -->
        Hi, Akash!
    </div>
    <div class="container">
        <h1>View Reports</h1>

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
            <!-- Sales Report -->
                    <form action="totalSalesReport" method="get" style="text-align: center;"> <!-- Center the sales report form -->
                        <label for="date">Select Date:</label>
                        <input type="date" name="date" id="date" required>
                        <button type="submit">View Total Sales Report</button>
                    </form>
        </div>


    </div>
</body>
</html>
