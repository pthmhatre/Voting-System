<html>
<head>
    <title>Login Page</title>
</head>
<body>
    <center>
        <h1>Login</h1>
        <form action="/login" method="post">
            Email: <input type="text" name="email" required /><br><br>
            Password: <input type="password" name="password" required /><br><br>
            <input type="submit" value="Login"/>
        </form>
        <font color="red">${errorMessage}</font>
    </center>
</body>
</html>
