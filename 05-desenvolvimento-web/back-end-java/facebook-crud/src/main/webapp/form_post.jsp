<jsp:directive.page contentType="text/html; charset=UTF-8" />
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>

<head>
<meta charset="UTF-8">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/bootstrap.min.css">
<title>Cadastro Posts</title>
</head>

<body>

	<div class="container">
		<div class="row">
			<div class="col-2"></div>

			<form action="/facebook/post/save" method="GET" class="col-8">
				<h1>Cadastro de Posts</h1>

				<input type="hidden" id="post_id" name="post_id"
					value="${post.getId()}" required>

				<div class="mb-3">
					<label for="post_content" class="form-label">Conteúdo</label> 
					<input
						type="text" id="post_content" name="post_content"
						class="form-control" value="${post.getContent()}" required>
				</div>

				<%
   				 String dataHoje = java.time.LocalDate.now().toString();
				%>
				<div class="mb-3">
    				<label class="form-label">Data</label>
    					<input type="hidden" name="post_date" value="<%= dataHoje %>">
    				<input type="text" class="form-control" value="<%= dataHoje %>" readonly>
				</div>
				


				<div class="mb-3">
    				<label for="user_email" class="form-label">Email</label>
    				<input type="email" id="user_email" name="user_email" class="form-control"
           			value="${sessionScope.userEmail}" readonly>
				</div>
				<input type="hidden" name="user_id" value="${sessionScope.usuario_logado.id}">
		
				

				<button type="submit" class="btn btn-primary">Enviar</button>
			</form>

			<div class="col-2"></div>
		</div>
	</div>

	<script src="js/bootstrap.bundle.min.js"></script>
</body>

</html>