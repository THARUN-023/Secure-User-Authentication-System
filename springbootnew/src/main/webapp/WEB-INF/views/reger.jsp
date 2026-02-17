<%@page language = "java" %>
<!DOCTYPE html>
<html>
<head>
    <title>New Register</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #87CEEB; /* Sky blue background */
        }
        .container {
            width: 300px;
            margin: 120px auto;
            padding: 20px;
            background: white;
            border-radius: 8px;
            text-align: center;
            box-shadow: 0px 0px 10px #555;
        }
        input {
            width: 90%;
            padding: 10px;
            margin: 8px 0;
            border: 1px solid #ccc;
            border-radius: 4px;
        }
        button {
            width: 100%;
            padding: 10px;
            margin-top: 10px;
            border: none;
            border-radius: 4px;
            background-color: #007BFF;
            color: white;
            font-size: 16px;
            cursor: pointer;
        }
    </style>
</head>
<body>

    <div class="container">
        <h2>New Register</h2>
    <form action="/register" method="post">
        <input type="text" placeholder="Username" name="username">
        <input type="email" placeholder="Email ID" name="email">
        <input type="password" placeholder="Create Password" name="password">

        <button type="submit">Submit</button>
    </form>
    </div>

</body>
</html>
