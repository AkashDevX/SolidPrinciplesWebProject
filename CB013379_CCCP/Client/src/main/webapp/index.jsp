<html>
<head>
    <title>Synex Outlet Store</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css"> <!-- Font Awesome for icons -->
    <style>
        /* Global Styling */
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            background: linear-gradient(135deg, #1d3557, #457b9d, #a8dadc, #f1faee, #e63946); /* Multi-color gradient background */
            background-size: 300% 300%; /* Expands background for smooth animation */
            animation: gradientShift 15s ease infinite; /* Shifting gradient for dynamic feel */
            color: #f8f9fa;
            font-family: 'Poppins', sans-serif;
            min-height: 100vh; /* Ensure body covers full height */
            display: flex;
            justify-content: center;
            align-items: center; /* Center content vertically */
            position: relative; /* Set position for child elements */
        }

        /* Keyframes for shifting background gradient */
        @keyframes gradientShift {
            0% { background-position: 0% 50%; }
            50% { background-position: 100% 50%; }
            100% { background-position: 0% 50%; }
        }

        /* Notification Popup Styling */
        .notification {
            position: absolute; /* Position in the top left corner */
            top: 20px; /* Distance from top */
            left: 20px; /* Distance from left */
            background: rgba(255, 255, 255, 0.9); /* Light background with transparency */
            color: #333; /* Dark text for contrast */
            padding: 10px 20px; /* Padding for the popup */
            border-radius: 12px; /* Rounded corners */
            box-shadow: 0 4px 10px rgba(0, 0, 0, 0.3); /* Shadow for depth */
            font-size: 1.2em; /* Font size */
            opacity: 0; /* Initially hidden */
            animation: fadeIn 1s forwards; /* Fade-in effect */
            display: flex; /* Use flexbox for logo and text alignment */
            align-items: center; /* Center items vertically */
        }

        /* Fade-in animation */
        @keyframes fadeIn {
            from { opacity: 0; }
            to { opacity: 1; }
        }

        /* Logo Styling */
        .notification i {
            margin-right: 10px; /* Space between logo and text */
            color: #e63946; /* Logo color */
            font-size: 1.5em; /* Logo size */
        }

        /* Container Styling */
        .container {
            max-width: 1000px;
            margin: 0 auto;
            padding: 40px;
            text-align: center;
        }

        /* Header Styling */
        h1 {
            font-size: 3.5em;
            color: #ffffff; /* White color contrasts with background */
            margin-bottom: 10px; /* Reduced margin for better spacing */
            text-shadow: 3px 3px 15px rgba(0, 0, 0, 0.5); /* Glow effect for header */
            transition: color 0.3s ease;
        }

        h1:hover {
            color: #ffdd57; /* Yellow accent when hovered */
        }

        /* Date and Time Styling */
        .date-time {
            font-size: 1.5em; /* Increased font size */
            color: #ffffff; /* White text for contrast */
            margin: 10px 0 40px 0; /* Margins for spacing */
            padding: 10px 20px; /* Padding for box */
            border-radius: 12px; /* Rounded corners */
            background: linear-gradient(135deg, #4c669f, #3b5998); /* Matching gradient: blue to purple */
            box-shadow: 0px 4px 10px rgba(0, 0, 0, 0.5); /* Subtle shadow for depth */
            display: inline-block; /* Makes the box wrap around the text */
        }

        /* Flexbox container for navigation */
        ul {
            list-style: none;
            padding: 0;
            display: flex;
            justify-content: center; /* Centering the links horizontally */
            gap: 20px; /* Space between links */
        }

        /* Link Styling */
        ul li a {
            text-decoration: none;
            color: #ffffff; /* White text contrasts with darker button backgrounds */
            font-size: 1.5em;
            padding: 15px 30px;
            border-radius: 12px;
            background: linear-gradient(135deg, #4c669f, #3b5998); /* Matching gradient: cool blue to purple */
            box-shadow: 0px 4px 10px rgba(0, 0, 0, 0.3);
            transition: background 0.3s ease, transform 0.3s ease, box-shadow 0.3s ease, color 0.3s ease;
            font-weight: bold;
            display: inline-block; /* Makes the links behave like buttons */
        }

        /* Link Hover Effect */
        ul li a:hover {
            background: linear-gradient(135deg, #ff4b1f, #ff416c); /* Pinkish/red color on hover */
            transform: scale(1.05); /* Slight enlargement */
            box-shadow: 0px 8px 15px rgba(0, 0, 0, 0.5); /* Enhanced shadow */
            color: #f1faee; /* Slightly off-white hover text for contrast */
        }

        /* Fix for the unwanted bottom space */
        html, body {
            height: 100%; /* Ensure the full height is used */
        }

        /* Responsive Font and Layout */
        @media (max-width: 768px) {
            h1 {
                font-size: 2.5em;
            }

            .date-time {
                font-size: 1.2em; /* Adjust font size on smaller screens */
            }

            ul {
                flex-direction: column; /* Stack links vertically on smaller screens */
                gap: 15px;
            }

            ul li a {
                padding: 12px 20px; /* Adjust padding for smaller screens */
                font-size: 1.2em;
            }
        }
    </style>
    <script>
        // JavaScript function to update the date and time
        function updateTime() {
            const dateTimeElement = document.getElementById('dateTime');
            const now = new Date();
            const date = now.toLocaleDateString(); // Get the current date
            const time = now.toLocaleTimeString(); // Get the current time
            dateTimeElement.textContent = `${date} - ${time}`; // Display date and time
        }

        // Set interval to update the time every second
        setInterval(updateTime, 1000);
    </script>
</head>
<body onload="updateTime()"> <!-- Call updateTime when page loads -->
    <div class="notification">
        <i class="fas fa-user-circle"></i> <!-- User icon -->
        Hello, Akash!
    </div> <!-- Notification popup -->
    <div class="container">
        <h1>Point of Sales(POS) </br> Synex Outlet Store</h1>
        <div class="date-time" id="dateTime"></div> <!-- Date and Time container -->
        <ul>

            <li><a href="addStock.jsp">Manage Items</a></li>
            <li><a href="checkout.jsp">Generate Bill</a></li>
            <li><a href="reports.jsp">View Reports</a></li>
        </ul>
    </div>
</body>
</html>
