<jsp:directive.page contentType="text/html; charset=UTF-8" />
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="pt-br">
<head>
    <%@include file="base-head.jsp"%>
    <!-- Bootstrap Icons CDN -->
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css">
    <style>
        body, html {
            height: 100%;
        }
        #main-container {
            height: 70vh; /* ocupa toda a altura da tela */
            display: flex;
            flex-direction: column;
            justify-content: center; /* centraliza verticalmente */
            align-items: center; /* centraliza horizontalmente */
            text-align: center;
            padding: 20px;
        }
        #welcome {
            font-size: 2.5rem;
            font-weight: 700;
            display: flex;
            align-items: center;
            justify-content: center;
            gap: 10px;
            margin-bottom: 40px;
        }
        #welcome .bi-rocket-fill {
            color: #dc3545; /* cor vermelha (bootstrap danger) para o foguete */
            font-size: 3rem;
        }
        #profile-card {
        	display: flex;
        	flex-direction: column;
            width: 280px;
            border: 1px solid #ddd;
            border-radius: 10px;
            padding: 20px;
            box-shadow: 0 2px 8px rgb(0 0 0 / 0.1);
            background-color: #fff;
        }
        #profile-card img {
            width: 150px;
            height: 150px;
            object-fit: cover;
            border-radius: 10px;
            margin-bottom: 15px;
            align-self: anchor-center;
        }
        #github-link {
            display: block;
            font-size: 1.5rem;
            color: #24292e;
            text-decoration: none;
            font-weight: 600;
            transition: color 0.3s ease;
        }
        #github-link:hover {
            color: #0366d6;
            text-decoration: underline;
        }
    </style>
</head>
<body>
    <%@include file="modal.html"%>
    <%@include file="nav-menu.jsp"%>

    <div id="container" class="container-fluid">
        <div id="alert" style="${not empty message ? 'display: block;' : 'display: none;'}" class="alert alert-dismissable ${alertType eq 1 ? 'alert-success' : 'alert-danger'}">
          <a href="#" class="close" data-dismiss="alert" aria-label="close">&times;</a>
          ${message}
        </div>

        <div id="main-container">
            <div id="welcome">
                <span>Seja bem vindo ao CRUD Manager</span>
                <i class="bi bi-rocket-fill" title="Foguete"></i>
            </div>

            <div id="profile-card">
                <img src="images/sua-foto.jpg" alt="Foto do Mateus Monteiro" />
                <a id="github-link" href="https://github.com/Mateus-Oliveira-Monteiro" target="_blank" rel="noopener noreferrer">
                    Meu GitHub
                </a>
            </div>
        </div>
    </div>

    <script src="js/jquery.min.js"></script>
    <script src="js/bootstrap.min.js"></script>
</body>
</html>
