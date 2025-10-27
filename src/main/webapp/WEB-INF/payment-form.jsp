<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    String orderId = (String) request.getAttribute("orderId");
    String amount = (String) request.getAttribute("amount");
    String customer = (String) request.getAttribute("customer");
    String email = (String) request.getAttribute("email");

    if (orderId == null) {
        // If accessed directly, get from parameters
        orderId = request.getParameter("orderId");
        amount = request.getParameter("amount");
        customer = request.getParameter("customer");
        email = request.getParameter("email");
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Secure Payment Gateway</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            padding: 20px;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
        }
        .container {
            max-width: 600px;
            margin: 0 auto;
            background: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 10px 30px rgba(0,0,0,0.3);
        }
        .header {
            background: #1976d2;
            color: white;
            padding: 20px;
            margin: -30px -30px 20px -30px;
            border-radius: 10px 10px 0 0;
            text-align: center;
        }
        .order-info {
            background: #e3f2fd;
            padding: 15px;
            border-radius: 5px;
            margin-bottom: 20px;
        }
        .form-group {
            margin: 15px 0;
        }
        label {
            display: block;
            margin-bottom: 5px;
            font-weight: bold;
            color: #333;
        }
        input[type="text"] {
            width: 100%;
            padding: 12px;
            border: 1px solid #ddd;
            border-radius: 5px;
            box-sizing: border-box;
            font-size: 16px;
        }
        .card-group {
            display: flex;
            gap: 10px;
        }
        .card-group .form-group {
            flex: 1;
        }
        button {
            background: #4caf50;
            color: white;
            padding: 15px;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            font-size: 16px;
            width: 100%;
            transition: background 0.3s;
        }
        button:hover {
            background: #45a049;
        }
        .secure {
            text-align: center;
            color: #4caf50;
            margin-top: 10px;
        }
        .demo-note {
            background: #fff3cd;
            border: 1px solid #ffeaa7;
            padding: 15px;
            border-radius: 5px;
            margin-top: 20px;
            font-size: 0.9em;
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>💳 Secure Payment Gateway</h1>
            <p>Payment WAR Application</p>
        </div>

        <div class="order-info">
            <h3>Order Details:</h3>
            <p><strong>Order ID:</strong> <%= orderId %></p>
            <p><strong>Customer:</strong> <%= customer %></p>
            <p><strong>Email:</strong> <%= email %></p>
            <p><strong>Amount to Pay:</strong> $<%= amount %></p>
        </div>

        <form action="payment" method="post">
            <input type="hidden" name="orderId" value="<%= orderId %>">
            <input type="hidden" name="amount" value="<%= amount %>">
            <input type="hidden" name="customer" value="<%= customer %>">
            <input type="hidden" name="email" value="<%= email %>">

            <div class="form-group">
                <label for="cardHolder">Card Holder Name:</label>
                <input type="text" id="cardHolder" name="cardHolder" required
                       value="<%= customer %>">
            </div>

            <div class="form-group">
                <label for="cardNumber">Card Number:</label>
                <input type="text" id="cardNumber" name="cardNumber" required
                       placeholder="1234 5678 9012 3456"
                       value="4111111111111111">
            </div>

            <div class="card-group">
                <div class="form-group">
                    <label for="expiry">Expiry Date (MM/YY):</label>
                    <input type="text" id="expiry" name="expiry" required
                           placeholder="12/25" value="12/25">
                </div>

                <div class="form-group">
                    <label for="cvv">CVV:</label>
                    <input type="text" id="cvv" name="cvv" required
                           placeholder="123" value="123">
                </div>
            </div>

            <button type="submit">🔒 Pay $<%= amount %></button>
            <div class="secure">🔐 256-bit SSL Encrypted | MySQL Database Connected</div>
        </form>

        <div class="demo-note">
            <strong>Demo Instructions:</strong><br>
            • Use <code>4111111111111111</code> for successful payment (Visa)<br>
            • Use other numbers for possible failure simulation<br>
            • This is connected to the same MySQL database as Cart WAR
        </div>
    </div>
</body>
</html>