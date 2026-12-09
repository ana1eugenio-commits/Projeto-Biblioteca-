<%-- 
    Document   : CadastroEmprestimo
    Created on : 2026
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro de Empréstimo</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <body>

        <jsp:include page="/menu.jsp" />

        <div class="container container-cadastro">
            <h1 class="titulo-pagina">Cadastro de Empréstimo</h1>
            
            <div class="card-formulario">
                <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/EmprestimoControlador">
                    <input type="hidden" name="opcao" value="${empty opcao ? 'cadastrar' : opcao}"/>
                    <input type="hidden" name="codEmprestimo" value="${codEmprestimo}"/>
                    
                    <div class="row g-3">
                        <div class="col-md-6">
                            <label class="form-label label-negrito">Cliente:</label>
                            <select class="form-select input-custom" name="clienteCodCliente" required>
                                <option value="">-- Selecione --</option>
                                <c:forEach var="cliente" items="${listaCliente}">
                                    <option value="${cliente.codCliente}" ${cliente.codCliente == clienteCodCliente ? 'selected' : ''}>${cliente.nomeCliente}</option>
                                </c:forEach>
                            </select>
                        </div>

                        <div class="col-md-4">
                            <label class="form-label label-negrito">Data do Empréstimo:</label>
                            <input type="date" class="form-control input-custom" name="dataEmprestimo" value="${dataEmprestimo}">
                        </div>

                        <div class="col-md-4">
                            <label class="form-label label-negrito">Data Prevista de Devolução:</label>
                            <input type="date" class="form-control input-custom" name="dataPrevistaDevolucao" value="${dataPrevistaDevolucao}">
                        </div>

                        <div class="col-md-4">
                            <label class="form-label label-negrito">Data de Devolução:</label>
                            <input type="date" class="form-control input-custom" name="dataDevolucao" value="${dataDevolucao}">
                        </div>

                        <div class="col-md-6">
                            <label class="form-label label-negrito">Multa:</label>
                            <input type="number" step="0.01" class="form-control input-custom" name="multa" value="${multa}">
                        </div>

                        <div class="col-md-6">
                            <label class="form-label label-negrito">Status:</label>
                            <select class="form-select input-custom" name="status">
                                <option value="">-- Selecione --</option>
                                <option value="emprestado" ${status == 'emprestado' ? 'selected' : ''}>Emprestado</option>
                                <option value="devolvido" ${status == 'devolvido' ? 'selected' : ''}>Devolvido</option>
                                <option value="atrasado" ${status == 'atrasado' ? 'selected' : ''}>Atrasado</option>
                            </select>
                        </div>
                    </div>

                    <div class="bloco-botoes">
                        <button type="submit" name="Salvar" class="btn-salvar">Salvar</button>
                        <a href="${pageContext.request.contextPath}${URL_BASE}/EmprestimoControlador?opcao=cancelar" class="btn-cancelar">Cancelar</a>
                    </div>
                </form>
            </div>

            <c:if test="${not empty mensagem}">
                <div class="alerta-mensagem" role="alert">
                    ${mensagem}
                </div>
            </c:if>
            
            <c:if test="${not empty listaEmprestimo}">
                <div class="table-responsive tabela-container">
                    <table class="table">
                        <thead>
                            <tr>
                                <th>CÓDIGO</th>
                                <th>CLIENTE</th>
                                <th>DATA EMPRÉSTIMO</th>
                                <th>PREVISTA DEVOLUÇÃO</th>
                                <th>DEVOLUÇÃO</th>
                                <th>MULTA</th>
                                <th>STATUS</th>
                                <th>ALTERAR</th>
                                <th>EXCLUIR</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="emprestimo" items="${listaEmprestimo}">
                                <tr>
                                    <td>${emprestimo.codEmprestimo}</td>
                                    <td>${emprestimo.clienteCodCliente}</td>
                                    <td>${emprestimo.dataEmprestimo}</td>
                                    <td>${emprestimo.dataPrevistaDevolucao}</td>
                                    <td>${emprestimo.dataDevolucao}</td>
                                    <td>${emprestimo.multa}</td>
                                    <td>${emprestimo.status}</td>
                                    <td>
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/EmprestimoControlador" class="form-tabela"> 
                                            <input type="hidden" name="codEmprestimo" value="${emprestimo.codEmprestimo}"/>
                                            <input type="hidden" name="clienteCodCliente" value="${emprestimo.clienteCodCliente}"/>
                                            <input type="hidden" name="dataEmprestimo" value="${emprestimo.dataEmprestimo}"/>
                                            <input type="hidden" name="dataPrevistaDevolucao" value="${emprestimo.dataPrevistaDevolucao}"/>
                                            <input type="hidden" name="dataDevolucao" value="${emprestimo.dataDevolucao}"/>
                                            <input type="hidden" name="multa" value="${emprestimo.multa}"/>
                                            <input type="hidden" name="status" value="${emprestimo.status}"/>
                                            <input type="hidden" name="opcao" value="confirmarAlterar"/>
                                            <button type="submit" class="btn-alterar">Alterar</button>
                                        </form>
                                    </td>
                                    <td>
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/EmprestimoControlador" class="form-tabela"> 
                                            <input type="hidden" name="codEmprestimo" value="${emprestimo.codEmprestimo}"/>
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