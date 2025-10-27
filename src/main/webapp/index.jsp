<!DOCTYPE html>
<html>
<head>
    <title>Payment Application</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            padding: 20px;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            min-height: 100vh;
            text-align: center;
        }
        .container {
            max-width: 800px;
            margin: 0 auto;
            padding: 40px;
        }
        .card {
            background: white;
            color: #333;
            padding: 40px;
            border-radius: 10px;
            box-shadow: 0 10px 30px rgba(0,0,0,0.3);
            margin-top: 50px;
        }
        h1 {
            font-size: 2.5em;
            margin-bottom: 10px;
        }
        .btn {
            display: inline-block;
            background: #667eea;
            color: white;
            padding: 15px 30px;
            text-decoration: none;
            border-radius: 5px;
            font-size: 1.2em;
            margin: 10px;
            transition: background 0.3s;
        }
        .btn:hover {
            background: #764ba2;
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="card">
            <h1>💳 Welcome to Payment WAR</h1>
            <p>This is the payment processing application that receives redirects from Cart WAR.</p>

            <h3>Access Methods:</h3>
            <a href="http://localhost:8080/cart-war" class="btn">🚀 Go to Cart Application</a>
            <br>
            <small>Or wait to be redirected from the cart application after checkout.</small>

            <div style="margin-top: 30px; padding: 15px; background: #f8f9fa; border-radius: 5px;">
                <h3>Database Status:</h3>
                <%
                    try {
                        Class.forName("com.mysql.cj.jdbc.Driver");
                        out.println("<p style='color: green'>✅ MySQL Driver loaded successfully</p>");
                    } catch (Exception e) {
                        out.println("<p style='color: red'>❌ MySQL Driver error: " + e.getMessage() + "</p>");
                    }
                %>
            </div>
        </div>
    </div>
</body>
</html>