
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Doação de Livros</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <body>

        <jsp:include page="/menu.jsp" />

        <div class="container container-cadastro">
            <h1 class="titulo-pagina">DOAÇÃO Nº: ${codDoacao}</h1>

            <div class="card-formulario">
                
                <c:if test="${codDoacao == '0'}">
                    <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/CaixaDoacaoControlador">
                        <input type="hidden" name="opcao" value="cadastrar"/>
                        <div class="row g-3">
                            <div class="col-md-4">
                                <label class="form-label label-negrito">Cliente (recebedor da doação):</label>
                                <select name="codCliente" class="form-select input-custom" required>
                                    <option value="">-- Selecione --</option>
                                    <c:forEach var="cliente" items="${listaCliente}">
                                        <option value="${cliente.codCliente}">${cliente.nomeCliente}</option>
                                    </c:forEach>
                                </select>
                            </div>
                            <div class="col-md-4">
                                <label class="form-label label-negrito">Data da Doação:</label>
                                <input type="date" class="form-control input-custom" name="dataDoacao" required>
                            </div>
                            <div class="col-md-4">
                                <label class="form-label label-negrito">Descrição:</label>
                                <input type="text" class="form-control input-custom" name="descricao" maxlength="500">
                            </div>
                        </div>
                        <div class="bloco-botoes">
                            <button type="submit" class="btn-salvar">Cadastrar</button>
                        </div>
                    </form>
                </c:if>

                
                <c:if test="${codDoacao != '0'}">
                    <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/CaixaDoacaoControlador">
                        <input type="hidden" name="opcao" value="adicionarItem"/>
                        <input type="hidden" name="codDoacao" value="${codDoacao}"/>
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
                            <div class="col-md-3">
                                <label class="form-label label-negrito">Quantidade:</label>
                                <input type="number" min="1" value="1" class="form-control input-custom" name="quantidade" required>
                            </div>
                        </div>
                        <div class="bloco-botoes">
                            <button type="submit" class="btn-salvar">Doar</button>
                        </div>
                    </form>

                    <div class="bloco-botoes">
                        <a class="btn-salvar" href="${pageContext.request.contextPath}${URL_BASE}/CaixaDoacaoControlador?opcao=finalizar">Finalizar</a>
                        <a class="btn-cancelar" href="${pageContext.request.contextPath}${URL_BASE}/CaixaDoacaoControlador?opcao=cancelar&codDoacao=${codDoacao}">Cancelar</a>
                    </div>
                </c:if>
            </div>

            <c:if test="${not empty mensagem}">
                <div class="alerta-mensagem" role="alert">${mensagem}</div>
            </c:if>

            
            <c:if test="${not empty doacao}">
                <div class="table-responsive tabela-container">
                    <table class="table">
                        <thead>
                            <tr>
                                <th>Nº DOAÇÃO</th>
                                <th>CÓD. CLIENTE</th>
                                <th>CLIENTE RECEBEDOR</th>
                                <th>DATA DA DOAÇÃO</th>
                                <th>DESCRIÇÃO</th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td>${doacao.codDoacao}</td>
                                <td>${doacao.codCliente}</td>
                                <td>${doacao.nomeCliente}</td>
                                <td>${doacao.dataDoacao}</td>
                                <td>${doacao.descricao}</td>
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
                                <th>Nº DOAÇÃO</th>
                                <th>CÓD. LIVRO</th>
                                <th>LIVRO DOADO</th>
                                <th>QUANTIDADE</th>
                                <th>CLIENTE RECEBEDOR</th>
                                <th>ALTERAR</th>
                                <th>REMOVER</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="item" items="${listaItens}">
                                <tr>
                                    <td>${item.codDoacao}</td>
                                    <td>${item.codLivro}</td>
                                    <td>${item.nomeLivro}</td>
                                    <td>${item.quantidade}</td>
                                    <td>${doacao.nomeCliente}</td>
                                    <td>
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/CaixaDoacaoControlador" class="form-tabela">
                                            <input type="hidden" name="opcao" value="alterarItem"/>
                                            <input type="hidden" name="codDoacao" value="${item.codDoacao}"/>
                                            <input type="hidden" name="codLivroAntigo" value="${item.codLivro}"/>
                                            <select name="codLivro" class="form-select input-custom">
                                                <c:forEach var="livro" items="${listaLivro}">
                                                    <option value="${livro.codLivro}"
                                                        ${livro.codLivro == item.codLivro ? 'selected' : ''}>${livro.nomeLivro}</option>
                                                </c:forEach>
                                            </select>
                                            <input type="number" min="1" name="quantidade" class="form-control input-custom" value="${item.quantidade}"/>
                                            <button type="submit" class="btn-salvar">Alterar</button>
                                        </form>
                                    </td>
                                    <td>
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/CaixaDoacaoControlador" class="form-tabela">
                                            <input type="hidden" name="opcao" value="removerItem"/>
                                            <input type="hidden" name="codDoacao" value="${item.codDoacao}"/>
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
