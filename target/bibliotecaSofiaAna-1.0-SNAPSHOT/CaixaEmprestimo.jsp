
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Empréstimo de Livros</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <body>

        <jsp:include page="/menu.jsp" />

        <div class="container container-cadastro">
            <h1 class="titulo-pagina">EMPRÉSTIMO Nº: ${codEmprestimo}</h1>

            <div class="card-formulario">
                
                <c:if test="${codEmprestimo == '0'}">
                    <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/CaixaEmprestimoControlador">
                        <input type="hidden" name="opcao" value="cadastrar"/>
                        <div class="row g-3">
                            <div class="col-md-4">
                                <label class="form-label label-negrito">Cliente:</label>
                                <select name="clienteCodCliente" class="form-select input-custom" required>
                                    <option value="">-- Selecione --</option>
                                    <c:forEach var="cliente" items="${listaCliente}">
                                        <option value="${cliente.codCliente}">${cliente.nomeCliente}</option>
                                    </c:forEach>
                                </select>
                            </div>
                            <div class="col-md-4">
                                <label class="form-label label-negrito">Data do Empréstimo:</label>
                                <input type="date" class="form-control input-custom" name="dataEmprestimo" required>
                            </div>
                            <div class="col-md-4">
                                <label class="form-label label-negrito">Prevista Devolução:</label>
                                <input type="date" class="form-control input-custom" name="dataPrevistaDevolucao" required>
                            </div>
                        </div>
                        <div class="bloco-botoes">
                            <button type="submit" class="btn-salvar">Cadastrar</button>
                        </div>
                    </form>
                </c:if>

                
                <c:if test="${codEmprestimo != '0'}">
                    <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/CaixaEmprestimoControlador">
                        <input type="hidden" name="opcao" value="adicionarItem"/>
                        <input type="hidden" name="codEmprestimo" value="${codEmprestimo}"/>
                        <div class="row g-3">
                            <div class="col-md-6">
                                <label class="form-label label-negrito">Livro:</label>
                                <select name="codLivro" class="form-select input-custom" required>
                                    <option value="">-- Selecione --</option>
                                    <c:forEach var="livro" items="${listaLivro}">
                                        <option value="${livro.codLivro}">${livro.nomeLivro}</option>
                                    </c:forEach>
                                </select>
                            </div>
                            <div class="col-md-4">
                                <label class="form-label label-negrito">Prevista Devolução:</label>
                                <input type="date" class="form-control input-custom" name="dataPrevistaDevolucao"
                                       value="${dataPrevistaDevolucao}" required>
                            </div>
                        </div>
                        <div class="bloco-botoes">
                            <button type="submit" class="btn-salvar">Emprestar</button>
                        </div>
                    </form>

                    <div class="bloco-botoes">
                        <a class="btn-salvar" href="${pageContext.request.contextPath}${URL_BASE}/CaixaEmprestimoControlador?opcao=finalizar">Finalizar</a>
                        <a class="btn-cancelar" href="${pageContext.request.contextPath}${URL_BASE}/CaixaEmprestimoControlador?opcao=cancelar&codEmprestimo=${codEmprestimo}">Cancelar</a>
                    </div>
                </c:if>
            </div>

            <c:if test="${not empty mensagem}">
                <div class="alerta-mensagem" role="alert">${mensagem}</div>
            </c:if>

            
            <c:if test="${not empty emprestimo}">
                <div class="table-responsive tabela-container">
                    <table class="table">
                        <thead>
                            <tr>
                                <th>Nº EMPRÉSTIMO</th>
                                <th>CÓD. CLIENTE</th>
                                <th>CLIENTE</th>
                                <th>DATA EMPRÉSTIMO</th>
                                <th>PREVISTA DEVOLUÇÃO</th>
                                <th>DEVOLUÇÃO</th>
                                <th>MULTA</th>
                                <th>STATUS</th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td>${emprestimo.codEmprestimo}</td>
                                <td>${emprestimo.clienteCodCliente}</td>
                                <td>${emprestimo.nomeCliente}</td>
                                <td>${emprestimo.dataEmprestimo}</td>
                                <td>${emprestimo.dataPrevistaDevolucao}</td>
                                <td>${emprestimo.dataDevolucao}</td>
                                <td>${emprestimo.multa}</td>
                                <td>${emprestimo.status}</td>
                            </tr>
                        </tbody>
                    </table>
                </div>
            </c:if>

           
            <c:if test="${not empty listaItens}">
                <div class="table-responsive tabela-container">
                    <table class="table">
                        <thead>
                            <tr>
                                <th>Nº EMPRÉSTIMO</th>
                                <th>CÓD. LIVRO</th>
                                <th>LIVRO EMPRESTADO</th>
                                <th>CLIENTE</th>
                                <th>PREVISTA DEVOLUÇÃO</th>
                                <th>DEVOLUÇÃO</th>
                                <th>STATUS</th>
                                <th>ALTERAR</th>
                                <th>REMOVER</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="item" items="${listaItens}">
                                <tr>
                                    <td>${item.codEmprestimo}</td>
                                    <td>${item.codLivro}</td>
                                    <td>${item.nomeLivro}</td>
                                    <td>${emprestimo.nomeCliente}</td>
                                    <td>${item.dataPrevistaDevolucao}</td>
                                    <td>${item.dataDevolucao}</td>
                                    <td>${item.status}</td>
                                    <td>
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/CaixaEmprestimoControlador" class="form-tabela">
                                            <input type="hidden" name="opcao" value="alterarItem"/>
                                            <input type="hidden" name="codEmprestimo" value="${item.codEmprestimo}"/>
                                            <input type="hidden" name="codLivroAntigo" value="${item.codLivro}"/>
                                            <select name="codLivro" class="form-select input-custom">
                                                <c:forEach var="livro" items="${listaLivro}">
                                                    <option value="${livro.codLivro}"
                                                        ${livro.codLivro == item.codLivro ? 'selected' : ''}>${livro.nomeLivro}</option>
                                                </c:forEach>
                                            </select>
                                            <input type="date" name="dataPrevistaDevolucao" class="form-control input-custom" value="${item.dataPrevistaDevolucao}"/>
                                            <input type="date" name="dataDevolucao" class="form-control input-custom" value="${item.dataDevolucao}"/>
                                            <select name="status" class="form-select input-custom">
                                                <option value="emprestado" ${item.status == 'emprestado' ? 'selected' : ''}>emprestado</option>
                                                <option value="devolvido" ${item.status == 'devolvido' ? 'selected' : ''}>devolvido</option>
                                                <option value="atrasado" ${item.status == 'atrasado' ? 'selected' : ''}>atrasado</option>
                                            </select>
                                            <button type="submit" class="btn-salvar">Alterar</button>
                                        </form>
                                    </td>
                                    <td>
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/CaixaEmprestimoControlador" class="form-tabela">
                                            <input type="hidden" name="opcao" value="removerItem"/>
                                            <input type="hidden" name="codEmprestimo" value="${item.codEmprestimo}"/>
                                            <input type="hidden" name="codLivro" value="${item.codLivro}"/>
                                            <button type="submit" class="btn-excluir">Remover</button>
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
