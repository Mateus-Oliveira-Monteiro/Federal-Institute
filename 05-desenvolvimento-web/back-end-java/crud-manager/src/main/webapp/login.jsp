<jsp:directive.page contentType="text/html; charset=UTF-8" />
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="pt-br">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>Login - CRUD Manager</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css" />
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css" />
  
  <style>
    body, html {
      height: 100%;
      font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
      background: linear-gradient(135deg, #f8f9fa, #e9ecef);
    }
    html, body {
  height: 100%;
  margin: 0;
}

main {
  flex: 1;
  display: flex;
  justify-content: center;
  align-items: center;
  background: linear-gradient(135deg, #f8f9fa, #e9ecef);
}

    .login-card {
      margin-top: 300px;
      max-width: 420px;
      width: 100%;
      background-color: #ffffff;
      border-radius: 12px;
      padding: 2rem;
      box-shadow: 0 4px 16px rgba(0, 0, 0, 0.1);
    }

    .login-title {
      font-size: 1.8rem;
      font-weight: bold;
      color: #dc3545;
    }

    .login-icon {
      font-size: 2rem;
      color: #dc3545;
      margin-right: 10px;
    }

    .form-control:focus {
      border-color: #dc3545;
      box-shadow: 0 0 0 0.2rem rgba(220, 53, 69, 0.25);
    }

    .btn-danger {
      background-color: #dc3545;
      border-color: #dc3545;
    }

    .btn-danger:hover {
      background-color: #c82333;
      border-color: #bd2130;
    }

    .text-danger {
      font-size: 0.9rem;
    }

    footer {
      font-size: 0.9rem;
    }
  </style>
</head>

<body>
  <div class="d-flex flex-column min-vh-100">
    <main>
  <div class="login-card">
    <div class="text-center mb-4">
      <i class="bi bi-person-circle login-icon"></i>
      <span class="login-title">Área de Login</span>
    </div>

    <form action="${pageContext.request.contextPath}/login" method="POST">
      <div class="mb-3">
        <label for="user_login_id" class="form-label">E-mail</label>
        <input type="text" class="form-control" id="user_login_id" name="user_login" placeholder="exemplo@email.com" required />
      </div>

      <div class="mb-3">
        <label for="user_pw_id" class="form-label">Senha</label>
        <input type="password" class="form-control" id="user_pw_id" name="user_pw" placeholder="••••••••" required />
      </div>

      <c:if test="${param.erro == 'true'}">
        <div class="text-danger mb-3">Usuário ou senha inválidos.</div>
      </c:if>

      <div class="d-grid">
        <button type="submit" class="btn btn-danger btn-lg">Entrar</button>
      </div>
    </form>
  	</div>
	</main>
  </div>
</body>
</html>
