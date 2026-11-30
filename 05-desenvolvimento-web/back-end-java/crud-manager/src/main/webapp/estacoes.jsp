<jsp:directive.page contentType="text/html; charset=UTF-8" />
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
	<%@include file="base-head.jsp"%>
	<title>CRUD Manager - Estações</title>
</head>
<body>
	<%@include file="modal.html"%>
	<%@include file="nav-menu.jsp"%>
	
	<div id="container" class="container-fluid">
		<div id="alert" style="${not empty message ? 'display: block;' : 'display: none;'}" 
			 class="alert alert-dismissable ${alertType eq 1 ? 'alert-success' : 'alert-danger'}">
		  <a href="#" class="close" data-dismiss="alert" aria-label="close">&times;</a>
		  ${message}
		</div>
		
		<div id="top" class="row">
 			<div class="col-md-3">
		        <h3>Estações</h3>
		    </div>
		     
		    <div class="col-md-6">
		        <div class="input-group h2">
		            <input name="data[search]" class="form-control" id="search" type="text" placeholder="Pesquisar estações">
		            <span class="input-group-btn">
		                <button class="btn btn-danger" type="submit">
		                    <span class="glyphicon glyphicon-search"></span>
		                </button>
		            </span>
		        </div>
		    </div>
		     
		    <div class="col-md-3">
		        <a href="${pageContext.request.contextPath}/estacao/form" 
		           class="btn btn-danger pull-right h2">
		           <span class="glyphicon glyphicon-plus"></span>&nbsp;Adicionar Estação
		        </a>
		    </div>
     	</div>
     	
     	<hr />
     	
     	<div id="list" class="row">
     		<div class="table-responsive col-md-12">
		        <table class="table table-striped table-hover" cellspacing="0" cellpadding="0">
		            <thead>
		                <tr>
		                    <th>Nome</th>
		                    <th>Oxigênio Embarcado</th>
		                    <th>Data de Lançamento</th>
		                    <th>Astronauta</th>
		                    <th>Editar</th>
		                    <th>Excluir</th>
		                 </tr>
		            </thead>
		            <tbody>
		            	<c:forEach var="estacao" items="${estacoes}">
							<tr>
			                    <td>${estacao.getNome()}</td>
			                    <td>${estacao.getOxigenio()}</td>
			                    <td>${estacao.getLancamento()}</td>
			                    <td>${estacao.getUser().getName()}</td>				                    
			                    
			                    <td class="actions">
			                        <a class="btn btn-info btn-xs" 
			                           href="${pageContext.request.contextPath}/estacao/update?estacaoId=${estacao.getId()}" >
			                           <span class="glyphicon glyphicon-edit"></span>
			                        </a>
			                    </td>
			                    
			                    <td class="actions">
			                        <a class="btn btn-danger btn-xs modal-remove"
			                           estacao-id="${estacao.getId()}" 
			                           estacao-name="${estacao.getNome()}" data-toggle="modal" 
			                           data-target="#delete-modal"  href="#">
			                           <span class="glyphicon glyphicon-trash"></span>
			                        </a>
			                    </td>
			                </tr>
						</c:forEach>
		            </tbody>
		         </table>
		     </div>
     	</div>
     	
     	<div id="bottom" class="row">
     		<div class="col-md-12">
		        <ul class="pagination">
		            <li class="disabled"><a>&lt; Anterior</a></li>
		            <li class="disabled"><a>1</a></li>
		            <li><a href="#">2</a></li>
		            <li><a href="#">3</a></li>
		            <li class="next"><a href="#" rel="next">Próximo &gt;</a></li>
		        </ul><!-- /.pagination -->
		    </div>
     	</div>
	</div>
	<script src="js/jquery.min.js"></script>
	<script src="js/bootstrap.min.js"></script>
	<script type="text/javascript">
		$(document).ready(function() {
		    // fecha o alert após 3 segundos
		    setTimeout(function() {
		        $("#alert").slideUp(500);
		    }, 3000);
		    
		    // ao clicar no delete de alguma estação, pega o nome, id e configura o modal
		    $(".modal-remove").click(function () {
	            var estacaoName = $(this).attr('estacao-name');
	            var estacaoId = $(this).attr('estacao-id');
	            $(".modal-body #hiddenValue").text("a estação '"+estacaoName+"'");
	            $("#id").attr("value", estacaoId);
	            $("#form").attr("action", "estacao/delete");
	        });

	        // pesquisa dinâmica na tabela pelo nome da estação
	        $("#search").on("keyup", function () {
	            let search = $(this).val().toLowerCase();
	            $("#list tbody tr").each(function () {
	                let nome = $(this).find("td:first").text().toLowerCase();
	                $(this).toggle(nome.includes(search));
	            });
	        });
		});
	</script>
<%@ include file="footer.jsp" %>
</body>
</html>
