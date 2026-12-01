<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Formulário JSP</title>
</head>
<body>
    <h2>Envie seus dados</h2>
    <form method="POST" action="request-body">
        Nome: <input type="text" name="nome"><br><br>
        Email: <input type="email" name="email"><br><br>
        Mensagem: <textarea name="mensagem"></textarea><br><br>
        <input type="submit" value="Enviar">
    </form>
</body>
</html>
