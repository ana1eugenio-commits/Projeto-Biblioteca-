<%-- 
    Document   : cadastroFuncionario
    Created on : 2026
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro de Funcionário</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <body>

        <jsp:include page="/menu.jsp" />

        <div class="container container-cadastro">
            <h1 class="titulo-pagina">Cadastro de Funcionário</h1>
            
            <div class="card-formulario">
                <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">
                    <input type="hidden" name="opcao" value="${empty opcao ? 'cadastrar' : opcao}"/>
                    <input type="hidden" name="codFuncionario" value="${codFuncionario}"/>
                    
                    <div class="row g-3">
                        <div class="col-md-6">
                            <label class="form-label label-negrito">Nome:</label>
                            <input type="text" class="form-control input-custom" name="nomeFuncionario" value="${nomeFuncionario}" maxlength="500" required>
                        </div>
                        <div class="col-md-3">
                            <label class="form-label label-negrito">CPF:</label>
                            <input type="text" class="form-control input-custom" name="cpf" value="${cpf}" maxlength="45">
                        </div>
                        <div class="col-md-3">
                            <label class="form-label label-negrito">Data de Nascimento:</label>
                            <input type="date" class="form-control input-custom" name="dataNascimento" value="${dataNascimento}">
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
                            <label class="form-label label-negrito">Cargo:</label>
                            <input type="text" class="form-control input-custom" name="cargo" value="${cargo}" maxlength="50">
                        </div>
                        <div class="col-md-4">
                            <label class="form-label label-negrito">Data de Contratação:</label>
                            <input type="date" class="form-control input-custom" name="dataContratacao" value="${dataContratacao}">
                        </div>
                        <div class="col-md-4">
                            <label class="form-label label-negrito">Salário:</label>
                            <input type="number" step="0.01" class="form-control input-custom" name="salario" value="${salario}">
                        </div>
                    </div>

                    <div class="bloco-botoes">
                        <button type="submit" name="Salvar" class="btn-salvar">Salvar</button>
                        <a href="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador?opcao=cancelar" class="btn-cancelar">Cancelar</a>
                    </div>
                </form>
            </div>

            <c:if test="${not empty mensagem}">
                <div class="alerta-mensagem" role="alert">
                    ${mensagem}
                </div>
            </c:if>
            
            <c:if test="${not empty listaFuncionario}">
                <div class="table-responsive tabela-container">
                    <table class="table">
                        <thead>
                            <tr>
                                <th>CÓDIGO</th>
                                <th>NOME</th>
                                <th>CPF</th>
                                <th>DATA NASC.</th>
                                <th>EMAIL</th>
                                <th>TELEFONE</th>
                                <th>CARGO</th>
                                <th>DATA CONTRATAÇÃO</th>
                                <th>SALÁRIO</th>
                                <th>ALTERAR</th>
                                <th>EXCLUIR</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="funcionario" items="${listaFuncionario}">
                                <tr>
                                    <td>${funcionario.codFuncionario}</td>
                                    <td>${funcionario.nomeFuncionario}</td>
                                    <td>${funcionario.cpf}</td>
                                    <td>${funcionario.dataNascimento}</td>
                                    <td>${funcionario.email}</td>
                                    <td>${funcionario.telefone}</td>
                                    <td>${funcionario.cargo}</td>
                                    <td>${funcionario.dataContratacao}</td>
                                    <td>${funcionario.salario}</td>
                                    <td>
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador" class="form-tabela"> 
                                            <input type="hidden" name="codFuncionario" value="${funcionario.codFuncionario}"/>
                                            <input type="hidden" name="nomeFuncionario" value="${funcionario.nomeFuncionario}"/>
                                            <input type="hidden" name="cpf" value="${funcionario.cpf}"/>
                                            <input type="hidden" name="dataNascimento" value="${funcionario.dataNascimento}"/>
                                            <input type="hidden" name="email" value="${funcionario.email}"/>
                                            <input type="hidden" name="telefone" value="${funcionario.telefone}"/>
                                            <input type="hidden" name="cargo" value="${funcionario.cargo}"/>
                                            <input type="hidden" name="dataContratacao" value="${funcionario.dataContratacao}"/>
                                            <input type="hidden" name="salario" value="${funcionario.salario}"/>
                                            <input type="hidden" name="opcao" value="confirmarAlterar"/>
                                            <button type="submit" class="btn-alterar">Alterar</button>
                                        </form>
                                    </td>
                                    <td>
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador" class="form-tabela"> 
                                            <input type="hidden" name="codFuncionario" value="${funcionario.codFuncionario}"/>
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
