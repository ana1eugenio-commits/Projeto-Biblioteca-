<%-- 
    Document   : cadastroAutor
    Created on : 24 de abr de 2026, 08:43:39
    Author     : 16387412633
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro de Autor</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <body>

        <jsp:include page="/menu.jsp" />

        <div class="container container-cadastro">
            <h1 class="titulo-pagina">Cadastro de Autor</h1>
            
            <div class="card-formulario">
                <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/AutorControlador">
                    <input type="hidden" name="opcao" value="${empty opcao ? 'cadastrar' : opcao}"/>
                    <input type="hidden" name="codAutor" value="${codAutor}"/>
                    
                    <div class="row g-3">
                        <div class="col-md-6">
                            <label class="form-label label-negrito">Nome:</label>
                            <input type="text" class="form-control input-custom" name="nomeAutor" value="${nomeAutor}" maxlength="500">
                        </div>
                        <div class="col-md-6">
                            <label class="form-label label-negrito">Nacionalidade:</label>
                            <input type="text" class="form-control input-custom" name="nacionalidade" value="${nacionalidade}" maxlength="100">
                        </div>
                        <div class="col-md-6">
                            <label class="form-label label-negrito">Data de Nascimento:</label>
                            <input type="date" class="form-control input-custom" name="dataNascimento" value="${dataNascimento}">
                        </div>
                        <div class="col-md-6">
                            <label class="form-label label-negrito">Data de Falecimento:</label>
                            <input type="date" class="form-control input-custom" name="dataFalecimento" value="${dataFalecimento}">
                        </div>
                    </div>

                    <div class="bloco-botoes">
                        <button type="submit" name="Salvar" class="btn-salvar">Salvar</button>
                        <a href="${pageContext.request.contextPath}${URL_BASE}/AutorControlador?opcao=cancelar" class="btn-cancelar">Cancelar</a>
                    </div>
                </form>
            </div>

            <c:if test="${not empty mensagem}">
                <div class="alerta-mensagem" role="alert">
                    ${mensagem}
                </div>
            </c:if>
            
            <c:if test="${not empty listaAutor}">
                <div class="table-responsive tabela-container">
                    <table class="table">
                        <thead>
                            <tr>
                                <th>codAutor</th>
                                <th>NOME</th>
                                <th>DATA NASC.</th>
                                <th>NACIONALIDADE</th>
                                <th>DATA FALEC.</th>
                                <th>ALTERAR</th>
                                <th>EXCLUIR</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="autor" items="${listaAutor}">
                                <tr>
                                    <td>${autor.codAutor}</td>
                                    <td>${autor.nomeAutor}</td>
                                    <td>${autor.dataNascimento}</td>
                                    <td>${autor.nacionalidade}</td>
                                    <td>${autor.dataFalecimento}</td>
                                    <td>
                                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/AutorControlador" class="form-tabela">
                                            <input type="hidden" name="codAutor" value="${autor.codAutor}"/>
                                            <input type="hidden" name="nomeAutor" value="${autor.nomeAutor}"/>
                                            <input type="hidden" name="dataNascimento" value="${autor.dataNascimento}"/>
                                            <input type="hidden" name="nacionalidade" value="${autor.nacionalidade}"/>
                                            <input type="hidden" name="dataFalecimento" value="${autor.dataFalecimento}"/>
                                            <input type="hidden" name="opcao" value="confirmarAlterar"/>
                                            <button type="submit" class="btn-alterar">Alterar</button>
                                        </form>
                                    </td>
                                    <td>
                                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/AutorControlador" class="form-tabela">
                                            <input type="hidden" name="codAutor" value="${autor.codAutor}"/>
                                            <input type="hidden" name="nomeAutor" value="${autor.nomeAutor}"/>
                                            <input type="hidden" name="dataNascimento" value="${autor.dataNascimento}"/>
                                            <input type="hidden" name="nacionalidade" value="${autor.nacionalidade}"/>
                                            <input type="hidden" name="dataFalecimento" value="${autor.dataFalecimento}"/>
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