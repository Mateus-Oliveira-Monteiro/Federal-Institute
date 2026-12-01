<jsp:directive.page contentType="text/html; charset=UTF-8" />
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>
<html>
<head>
	<%@include file="base-head.jsp"%>
</head>
<body>
	<%@include file="nav-menu.jsp"%>

	<div id="container" class="container-fluid">
		<h3 class="page-header">${not empty estacao ? 'Atualizar' : 'Adicionar'} Estação</h3>

		<form action="${pageContext.request.contextPath}/estacao/${action}" method="POST">
			
			<input type="hidden" value="${estacao.getId()}" name="estacaoId">

			<div class="row">
				<div class="form-group col-md-6">
					<label for="name">Nome</label>
					<input type="text" class="form-control" id="name" name="name" 
						   autofocus placeholder="Nome da Estação" 
						   required 
						   oninvalid="this.setCustomValidity('Por favor, informe o nome da estação.')"
						   oninput="setCustomValidity('')"
						   value="${estacao.getNome()}" />
				</div>

				<div class="form-group col-md-6">
					<label for="oxigenio">Oxigênio Embarcado</label>
					<input type="number" step="0.01" class="form-control" id="oxigenio" name="oxigenio" 
						   placeholder="Quantidade de Oxigênio ex: 207.55" 
						   required 
						   oninvalid="this.setCustomValidity('Por favor, informe a quantidade de Oxigênio')"
						   oninput="setCustomValidity('')" 
						   value="${estacao.getOxigenio()}"/>
				</div>				
			</div>

			<fmt:formatDate value="${estacao.getLancamento()}" pattern="yyyy-MM-dd" var="dataFormatada" />
			<div class="row">
				<div class="form-group col-md-6">
					<label for="lancamento">Data de Lançamento</label>
					<input type="date" class="form-control" id="lancamento" name="lancamento" 
						   required 
						   oninvalid="this.setCustomValidity('Por favor, informe a data de lançamento.')"
						   oninput="setCustomValidity('')"
						   value="${dataFormatada}" />
				</div>

				<div class="form-group col-md-6">
					<label for="user">Astronauta</label>
					<select id="user" class="form-control selectpicker" name="user" 
						    required oninvalid="this.setCustomValidity('Por favor, selecione o usuário.')"
						    oninput="setCustomValidity('')">
					  
					  <option value="" ${not empty estacao ? "" : 'selected'}>
					  	Selecione um usuário
					  </option>
					  
					  <c:forEach var="user" items="${users}">
					  	<option value="${user.getId()}" 
					  		${estacao.getUser().getId() == user.getId() ? 
					  			'selected' : ''}>
					  		${user.getName()}
					  	</option>	
					  </c:forEach>
					</select>
				</div>
			</div>

			<hr />
			<div id="actions" class="row pull-right">
				<div class="col-md-12">
					<a href="${pageContext.request.contextPath}/estacoes" class="btn btn-default">Cancelar</a>
					
					<button type="submit" class="btn btn-primary">
						${not empty estacao ? 'Atualizar' : 'Cadastrar'} Estação
					</button>
				</div>
			</div>
		</form>
	</div>
</body>
</html>
