<%-- 
    Document   : CadastroLivro
    Created on : 2026
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro de Livro</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <body>

        <jsp:include page="/menu.jsp" />

        <div class="container container-cadastro">
            <h1 class="titulo-pagina">Cadastro de Livro</h1>
            
            <div class="card-formulario">
                <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/LivroControlador">
                    <input type="hidden" name="opcao" value="${empty opcao ? 'cadastrar' : opcao}"/>
                    <input type="hidden" name="codLivro" value="${codLivro}"/>
                    
                    <div class="row g-3">
                        <div class="col-md-6">
                            <label class="form-label label-negrito">Nome do Livro:</label>
                            <input type="text" class="form-control input-custom" name="nomeLivro" value="${nomeLivro}" maxlength="500">
                        </div>
                        <div class="col-md-3">
                            <label class="form-label label-negrito">Ano de Publicação:</label>
                            <input type="number" class="form-control input-custom" name="anoPublicacao" value="${anoPublicacao}" min="0" max="9999">
                        </div>
                        <div class="col-md-3">
                            <label class="form-label label-negrito">Edição:</label>
                            <input type="number" class="form-control input-custom" name="edicao" value="${edicao}">
                        </div>
                        <div class="col-md-9">
                            <label class="form-label label-negrito">Editora:</label>
                            <input type="text" class="form-control input-custom" name="editora" value="${editora}" maxlength="50">
                        </div>
                        <div class="col-md-3">
                            <label class="form-label label-negrito">Estoque:</label>
                            <input type="number" class="form-control input-custom" name="estoque" value="${estoque}">
                        </div>
                        
                        <div class="col-md-4">
                            <label class="form-label label-negrito">Autor:</label>
                            <select name="autorCodAutor" class="form-select input-custom" required>
                                <option value="">-- Selecione --</option>
                                <c:forEach var="autor" items="${listaAutor}">
                                    <option value="${autor.codAutor}" ${autor.codAutor == autorCodAutor ? 'selected' : ''}>${autor.nomeAutor}</option>
                                </c:forEach>
                            </select>
                        </div>
                        <div class="col-md-4">
                            <label class="form-label label-negrito">Categoria:</label>
                            <select name="categoriaCodCategoria" class="form-select input-custom" required>
                                <option value="">-- Selecione --</option>
                                <c:forEach var="categoria" items="${listaCategoria}">
                                    <option value="${categoria.codCategoria}" ${categoria.codCategoria == categoriaCodCategoria ? 'selected' : ''}>${categoria.nomeCategoria}</option>
                                </c:forEach>
                            </select>
                        </div>
                        <div class="col-md-4">
                            <label class="form-label label-negrito">Fornecedor:</label>
                            <select name="fornecedorCodFonecedor" class="form-select input-custom" required>
                                <option value="">-- Selecione --</option>
                                <c:forEach var="fornecedor" items="${listaFornecedor}">
                                    <option value="${fornecedor.codFornecedor}" ${fornecedor.codFornecedor == fornecedorCodFonecedor ? 'selected' : ''}>${fornecedor.nomeFornecedor}</option>
                                </c:forEach>
                            </select>
                        </div>
                    </div>

                    <div class="bloco-botoes">
                        <button type="submit" name="Salvar" class="btn-salvar">Salvar</button>
                        <a href="${pageContext.request.contextPath}${URL_BASE}/LivroControlador?opcao=cancelar" class="btn-cancelar">Cancelar</a>
                    </div>
                </form>
            </div>

            <c:if test="${not empty mensagem}">
                <div class="alerta-mensagem" role="alert">
                    ${mensagem}
                </div>
            </c:if>
            
            <c:if test="${not empty listaLivro}">
                <div class="table-responsive tabela-container">
                    <table class="table">
                        <thead>
                            <tr>
                                <th>CÓDIGO</th>
                                <th>NOME</th>
                                <th>ANO</th>
                                <th>EDITORA</th>
                                <th>EDIÇÃO</th>
                                <th>ESTOQUE</th>
                                <th>AUTOR</th>
                                <th>CATEGORIA</th>
                                <th>FORNECEDOR</th>
                                <th>ALTERAR</th>
                                <th>EXCLUIR</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="livro" items="${listaLivro}">
                                <tr>
                                    <td>${livro.codLivro}</td>
                                    <td>${livro.nomeLivro}</td>
                                    <td>${livro.anoPublicacao}</td>
                                    <td>${livro.editora}</td>
                                    <td>${livro.edicao}</td>
                                    <td>${livro.estoque}</td>
                                    <td>${livro.autorCodAutor}</td>
                                    <td>${livro.categoriaCodCategoria}</td>
                                    <td>${livro.fornecedorCodFonecedor}</td>
                                    <td>
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/LivroControlador" class="form-tabela"> 
                                            <input type="hidden" name="codLivro" value="${livro.codLivro}"/>
                                            <input type="hidden" name="nomeLivro" value="${livro.nomeLivro}"/>
                                            <input type="hidden" name="anoPublicacao" value="${livro.anoPublicacao}"/>
                                            <input type="hidden" name="editora" value="${livro.editora}"/>
                                            <input type="hidden" name="edicao" value="${livro.edicao}"/>
                                            <input type="hidden" name="estoque" value="${livro.estoque}"/>
                                            <input type="hidden" name="autorCodAutor" value="${livro.autorCodAutor}"/>
                                            <input type="hidden" name="categoriaCodCategoria" value="${livro.categoriaCodCategoria}"/>
                                            <input type="hidden" name="fornecedorCodFonecedor" value="${livro.fornecedorCodFonecedor}"/>
                                            <input type="hidden" name="opcao" value="confirmarAlterar"/>
                                            <button type="submit" class="btn-alterar">Alterar</button>
                                        </form>
                                    </td>
                                    <td>
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/LivroControlador" class="form-tabela"> 
                                            <input type="hidden" name="codLivro" value="${livro.codLivro}"/>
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