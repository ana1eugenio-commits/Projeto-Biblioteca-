<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Esqueci minha senha</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <body>
        <jsp:include page="/menu.jsp" />
        <div class="container container-cadastro" style="max-width: 520px;">
            <h1 class="titulo-pagina">Esqueci minha senha</h1>
            <div class="card-formulario">
                <p>Informe o e-mail cadastrado. Enviaremos um link para criar uma nova senha.</p>
                <form method="post" action="${pageContext.request.contextPath}${URL_BASE}/RecuperarSenhaControlador">
                    <input type="hidden" name="opcao" value="solicitar"/>
                    <div class="mb-3">
                        <label class="form-label label-negrito">E-mail:</label>
                        <input type="email" class="form-control input-custom" name="email" required>
                    </div>
                    <div class="bloco-botoes">
                        <button type="submit" class="btn-salvar">Enviar link</button>
                        <a href="${pageContext.request.contextPath}/login.jsp" class="btn-cancelar">Voltar</a>
                    </div>
                </form>
            </div>
            <c:if test="${not empty mensagem}">
                <div class="alerta-mensagem mt-3" role="alert">${mensagem}</div>
            </c:if>
            <c:if test="${not empty linkRecuperacao}">
                <div class="mt-2" style="word-break: break-all;">
                    <a href="${linkRecuperacao}" class="btn-salvar" style="display:inline-block;text-decoration:none;">Redefinir minha senha</a>
                    <p class="mt-2"><small>${linkRecuperacao}</small></p>
                </div>
            </c:if>
        </div>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>
