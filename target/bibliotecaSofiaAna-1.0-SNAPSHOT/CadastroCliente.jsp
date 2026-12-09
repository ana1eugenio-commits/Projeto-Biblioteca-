<%-- 
    Document   : cadastroCliente
    Created on : 2026
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro de Cliente</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <body>

        <jsp:include page="/menu.jsp" />

        <div class="container container-cadastro">
            <h1 class="titulo-pagina">Cadastro de Cliente</h1>
            
            <div class="card-formulario">
                <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador">
                    <input type="hidden" name="opcao" value="${opcao}"/>
                    <input type="hidden" name="codCliente" value="${codCliente}"/>
                    
                    <div class="row g-3">
                        <div class="col-md-6">
                            <label class="form-label label-negrito">Nome:</label>
                            <input type="text" class="form-control input-custom" name="nomeCliente" value="${nomeCliente}" maxlength="500" required>
                        </div>
                        <div class="col-md-6">
                            <label class="form-label label-negrito">CPF:</label>
                            <input type="text" class="form-control input-custom" name="cpf" value="${cpf}" maxlength="45">
                        </div>
                        <div class="col-md-6">
                            <label class="form-label label-negrito">E-mail:</label>
                            <input type="email" class="form-control input-custom" name="email" value="${email}" maxlength="45">
                        </div>
                        <div class="col-md-6">
                            <label class="form-label label-negrito">Telefone:</label>
                            <input type="text" class="form-control input-custom" name="telefone" value="${telefone}" maxlength="50">
                        </div>
                        <div class="col-md-4">
                            <label class="form-label label-negrito">Endereço:</label>
                            <input type="text" class="form-control input-custom" name="endereco" value="${endereco}" maxlength="50">
                        </div>
                        <div class="col-md-4">
                            <label class="form-label label-negrito">Cidade:</label>
                            <input type="text" class="form-control input-custom" name="cidade" value="${cidade}" maxlength="50">
                        </div>
                        <div class="col-md-4">
                            <label class="form-label label-negrito">Estado:</label>
                            <input type="text" class="form-control input-custom" name="estado" value="${estado}" maxlength="50">
                        </div>
                    </div>

                    <div class="bloco-botoes">
                        <button type="submit" name="Salvar" class="btn-salvar">Salvar</button>
                        <a href="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador?opcao=cancelar" class="btn-cancelar">Cancelar</a>
                    </div>
                </form>
            </div>

            <c:if test="${not empty mensagem}">
                <div class="alerta-mensagem" role="alert">
                    ${mensagem}
                </div>
            </c:if>
            
            <c:if test="${not empty listaCliente}">
                <div class="table-responsive tabela-container">
                    <table class="table">
                        <thead>
                            <tr>
                                <th>CÓDIGO</th>
                                <th>NOME</th>
                                <th>CPF</th>
                                <th>EMAIL</th>
                                <th>CIDADE/UF</th>
                                <th>ALTERAR</th>
                                <th>EXCLUIR</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="cliente" items="${listaCliente}">
                                <tr>
                                    <td>${cliente.codCliente}</td>
                                    <td>${cliente.nomeCliente}</td>
                                    <td>${cliente.cpf}</td>
                                    <td>${cliente.email}</td>
                                    <td>${cliente.cidade} - ${cliente.estado}</td>
                                    <td>
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador" class="form-tabela"> 
                                            <input type="hidden" name="codCliente" value="${cliente.codCliente}"/>
                                            <input type="hidden" name="nomeCliente" value="${cliente.nomeCliente}"/>
                                            <input type="hidden" name="cpf" value="${cliente.cpf}"/>
                                            <input type="hidden" name="email" value="${cliente.email}"/>
                                            <input type="hidden" name="telefone" value="${cliente.telefone}"/>
                                            <input type="hidden" name="endereco" value="${cliente.endereco}"/>
                                            <input type="hidden" name="cidade" value="${cliente.cidade}"/>
                                            <input type="hidden" name="estado" value="${cliente.estado}"/>
                                            <input type="hidden" name="opcao" value="confirmarAlterar"/>
                                            <button type="submit" class="btn-alterar">Alterar</button>
                                        </form>
                                    </td>
                                    <td>
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador" class="form-tabela"> 
                                            <input type="hidden" name="codCliente" value="${cliente.codCliente}"/>
                                            <input type="hidden" name="nomeCliente" value="${cliente.nomeCliente}"/>
                                            <input type="hidden" name="cpf" value="${cliente.cpf}"/>
                                            <input type="hidden" name="email" value="${cliente.email}"/>
                                            <input type="hidden" name="telefone" value="${cliente.telefone}"/>
                                            <input type="hidden" name="endereco" value="${cliente.endereco}"/>
                                            <input type="hidden" name="cidade" value="${cliente.cidade}"/>
                                            <input type="hidden" name="estado" value="${cliente.estado}"/>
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