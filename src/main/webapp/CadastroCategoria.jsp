<%-- 
    Document   : cadastroCategoria
    Created on : 2026
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro de Categoria</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <body>

        <jsp:include page="/menu.jsp" />

        <div class="container container-cadastro">
            <h1 class="titulo-pagina">Cadastro de Categoria</h1>
            
            <div class="card-formulario">
                <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CategoriaControlador">
                    <input type="hidden" name="opcao" value="${opcao}"/>
                    <input type="hidden" name="codCategoria" value="${codCategoria}"/>
                    
                    <div class="row g-3">
                        <div class="col-md-12">
                            <label class="form-label label-negrito">Nome da Categoria:</label>
                            <input type="text" class="form-control input-custom" name="nomeCategoria" value="${nomeCategoria}" maxlength="500" required>
                        </div>
                    </div>

                    <div class="bloco-botoes">
                        <button type="submit" name="Salvar" class="btn-salvar">Salvar</button>
                        <a href="${pageContext.request.contextPath}${URL_BASE}/CategoriaControlador?opcao=cancelar" class="btn-cancelar">Cancelar</a>
                    </div>
                </form>
            </div>

            <c:if test="${not empty mensagem}">
                <div class="alerta-mensagem" role="alert">
                    ${mensagem}
                </div>
            </c:if>
            
            <c:if test="${not empty listaCategoria}">
                <div class="table-responsive tabela-container">
                    <table class="table">
                        <thead>
                            <tr>
                                <th>CÓDIGO</th>
                                <th>NOME</th>
                                <th>ALTERAR</th>
                                <th>EXCLUIR</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="categoria" items="${listaCategoria}">
                                <tr>
                                    <td>${categoria.codCategoria}</td>
                                    <td>${categoria.nomeCategoria}</td>
                                    <td>
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/CategoriaControlador" class="form-tabela"> 
                                            <input type="hidden" name="codCategoria" value="${categoria.codCategoria}"/>
                                            <input type="hidden" name="nomeCategoria" value="${categoria.nomeCategoria}"/>
                                            <input type="hidden" name="opcao" value="confirmarAlterar"/>
                                            <button type="submit" class="btn-alterar">Alterar</button>
                                        </form>
                                    </td>
                                    <td>
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/CategoriaControlador" class="form-tabela"> 
                                            <input type="hidden" name="codCategoria" value="${categoria.codCategoria}"/>
                                            <input type="hidden" name="nomeCategoria" value="${categoria.nomeCategoria}"/>
                                            <input type="hidden" name="opcao" value="confirmarExcluir"/>
                                            <button type="submit" class="btn-excluir">Excluir</button>
                                        </form>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </c:if>
        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>