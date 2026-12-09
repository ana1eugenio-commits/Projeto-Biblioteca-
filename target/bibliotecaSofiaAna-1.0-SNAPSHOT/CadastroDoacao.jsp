<%-- 
    Document   : CadastroDoacao
    Author     : 16387412633
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro de Doação</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <body>

        <jsp:include page="/menu.jsp" />

        <div class="container container-cadastro">
            <h1 class="titulo-pagina">Cadastro de Doação</h1>
            
            <div class="card-formulario">
                <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/DoacaoControlador">
                    <input type="hidden" name="opcao" value="${empty opcao ? 'cadastrar' : opcao}"/>
                    <input type="hidden" name="codDoacao" value="${codDoacao}"/>
                    
                    <div class="row g-3">
                        <div class="col-md-6">
                            <label class="form-label label-negrito">Cliente:</label>
                            <select name="codCliente" class="form-select input-custom" required>
                                <option value="">-- Selecione --</option>
                                <c:forEach var="cliente" items="${listaCliente}">
                                    <option value="${cliente.codCliente}" ${cliente.codCliente == codCliente ? 'selected' : ''}>${cliente.nomeCliente}</option>
                                </c:forEach>
                            </select>
                        </div>
                        <div class="col-md-6">
                            <label class="form-label label-negrito">Data da Doação:</label>
                            <input type="date" class="form-control input-custom" name="dataDoacao" value="${dataDoacao}">
                        </div>
                        <div class="col-md-12">
                            <label class="form-label label-negrito">Descrição:</label>
                            <textarea class="form-control input-custom" name="descricao" rows="3" maxlength="500">${descricao}</textarea>
                        </div>
                    </div>

                    <div class="bloco-botoes">
                        <button type="submit" name="Salvar" class="btn-salvar">Salvar</button>
                        <a href="${pageContext.request.contextPath}${URL_BASE}/DoacaoControlador?opcao=cancelar" class="btn-cancelar">Cancelar</a>
                    </div>
                </form>
            </div>

            <c:if test="${not empty mensagem}">
                <div class="alerta-mensagem" role="alert">
                    ${mensagem}
                </div>
            </c:if>
            
            <c:if test="${not empty listaDoacao}">
                <div class="table-responsive tabela-container">
                    <table class="table">
                        <thead>
                            <tr>
                                <th>codDoacao</th>
                                <th>CLIENTE</th>
                                <th>DATA</th>
                                <th>DESCRIÇÃO</th>
                                <th>ALTERAR</th>
                                <th>EXCLUIR</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="doacao" items="${listaDoacao}">
                                <tr>
                                    <td>${doacao.codDoacao}</td>
                                    <td>${doacao.codCliente}</td>
                                    <td>${doacao.dataDoacao}</td>
                                    <td>${doacao.descricao}</td>
                                    <td>
                                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/DoacaoControlador" class="form-tabela">
                                            <input type="hidden" name="codDoacao" value="${doacao.codDoacao}"/>
                                            <input type="hidden" name="codCliente" value="${doacao.codCliente}"/>
                                            <input type="hidden" name="dataDoacao" value="${doacao.dataDoacao}"/>
                                            <input type="hidden" name="descricao" value="${doacao.descricao}"/>
                                            <input type="hidden" name="opcao" value="confirmarAlterar"/>
                                            <button type="submit" class="btn-alterar">Alterar</button>
                                        </form>
                                    </td>
                                    <td>
                                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/DoacaoControlador" class="form-tabela">
                                            <input type="hidden" name="codDoacao" value="${doacao.codDoacao}"/>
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