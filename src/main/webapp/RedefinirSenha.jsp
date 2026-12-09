<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Nova senha</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <body>
        <jsp:include page="/menu.jsp" />
        <div class="container container-cadastro" style="max-width: 520px;">
            <h1 class="titulo-pagina">Nova senha</h1>
            <div class="card-formulario">
                <c:if test="${empty token}">
                    <p>Acesse esta página pelo link enviado ao seu e-mail.</p>
                </c:if>
                <c:if test="${not empty token}">
                <form method="post" action="${pageContext.request.contextPath}${URL_BASE}/RecuperarSenhaControlador">
                    <input type="hidden" name="opcao" value="redefinir"/>
                    <input type="hidden" name="token" value="<c:out value='${token}'/>"/>
                    <div class="mb-3">
                        <label class="form-label label-negrito">Nova senha:</label>
                        <input type="password" class="form-control input-custom" name="password" required minlength="6">
                    </div>
                    <div class="mb-3">
                        <label class="form-label label-negrito">Confirmar nova senha:</label>
                        <input type="password" class="form-control input-custom" name="confirmar" required minlength="6">
                    </div>
                    <div class="bloco-botoes">
                        <button type="submit" class="btn-salvar">Salvar nova senha</button>
                    </div>
                </form>
                </c:if>
            </div>
            <c:if test="${not empty mensagem}">
                <div class="alerta-mensagem mt-3" role="alert">${mensagem}</div>
            </c:if>
        </div>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>
