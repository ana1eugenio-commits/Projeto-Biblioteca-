<%-- 
    Document   : cadastroEvento
    Created on : 2026
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro de Evento</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <body>

        <jsp:include page="/menu.jsp" />

        <div class="container container-cadastro">
            <h1 class="titulo-pagina">Cadastro de Evento</h1>
            
            <div class="card-formulario">
                <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/EventoControlador">
                    <input type="hidden" name="opcao" value="${opcao}"/>
                    <input type="hidden" name="codEvento" value="${codEvento}"/>
                    
                    <div class="row g-3">
                        <div class="col-md-6">
                            <label class="form-label label-negrito">Nome do Evento:</label>
                            <input type="text" class="form-control input-custom" name="nomeEvento" value="${nomeEvento}" maxlength="500" required>
                        </div>
                        <div class="col-md-6">
                            <label class="form-label label-negrito">Capacidade:</label>
                            <input type="number" class="form-control input-custom" name="capacidade" value="${capacidade}">
                        </div>
                        <div class="col-md-12">
                            <label class="form-label label-negrito">Descrição:</label>
                            <input type="text" class="form-control input-custom" name="descricao" value="${descricao}" maxlength="500">
                        </div>
                        <div class="col-md-6">
                            <label class="form-label label-negrito">Data:</label>
                            <input type="date" class="form-control input-custom" name="dataEvento" value="${dataEvento}">
                        </div>
                        <div class="col-md-6">
                            <label class="form-label label-negrito">Hora:</label>
                            <input type="time" class="form-control input-custom" name="horaEvento" value="${horaEvento}">
                        </div>
                    </div>

                    <div class="bloco-botoes">
                        <button type="submit" name="Salvar" class="btn-salvar">Salvar</button>
                        <a href="${pageContext.request.contextPath}${URL_BASE}/EventoControlador?opcao=cancelar" class="btn-cancelar">Cancelar</a>
                    </div>
                </form>
            </div>

            <c:if test="${not empty mensagem}">
                <div class="alerta-mensagem" role="alert">
                    ${mensagem}
                </div>
            </c:if>
            
            <c:if test="${not empty listaEvento}">
                <div class="table-responsive tabela-container">
                    <table class="table">
                        <thead>
                            <tr>
                                <th>CÓDIGO</th>
                                <th>EVENTO</th>
                                <th>DATA</th>
                                <th>HORA</th>
                                <th>CAPACIDADE</th>
                                <th>ALTERAR</th>
                                <th>EXCLUIR</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="evento" items="${listaEvento}">
                                <tr>
                                    <td>${evento.codEvento}</td>
                                    <td>${evento.nomeEvento}</td>
                                    <td>${evento.dataEvento}</td>
                                    <td>${evento.horaEvento}</td>
                                    <td>${evento.capacidade}</td>
                                    <td>
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/EventoControlador" class="form-tabela"> 
                                            <input type="hidden" name="codEvento" value="${evento.codEvento}"/>
                                            <input type="hidden" name="nomeEvento" value="${evento.nomeEvento}"/>
                                            <input type="hidden" name="descricao" value="${evento.descricao}"/>
                                            <input type="hidden" name="dataEvento" value="${evento.dataEvento}"/>
                                            <input type="hidden" name="horaEvento" value="${evento.horaEvento}"/>
                                            <input type="hidden" name="capacidade" value="${evento.capacidade}"/>
                                            <input type="hidden" name="opcao" value="confirmarAlterar"/>
                                            <button type="submit" class="btn-alterar">Alterar</button>
                                        </form>
                                    </td>
                                    <td>
                                         <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/EventoControlador" class="form-tabela"> 
                                            <input type="hidden" name="codEvento" value="${evento.codEvento}"/>
                                            <input type="hidden" name="nomeEvento" value="${evento.nomeEvento}"/>
                                            <input type="hidden" name="descricao" value="${evento.descricao}"/>
                                            <input type="hidden" name="dataEvento" value="${evento.dataEvento}"/>
                                            <input type="hidden" name="horaEvento" value="${evento.horaEvento}"/>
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