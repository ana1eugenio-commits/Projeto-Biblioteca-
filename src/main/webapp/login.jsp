<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Login</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <body>
        <jsp:include page="/menu.jsp" />
        <div class="container container-cadastro" style="max-width: 520px;">
            <h1 class="titulo-pagina">Login</h1>
            <div class="card-formulario">
                <form method="post" action="${pageContext.request.contextPath}${URL_BASE}/LoginControlador">
                    <input type="hidden" name="opcao" value="login"/>
                    <div class="mb-3">
                        <label class="form-label label-negrito">Usuário:</label>
                        <input type="text" class="form-control input-custom" name="username" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label label-negrito">Senha:</label>
                        <input type="password" class="form-control input-custom" name="password" required>
                    </div>
                    <div class="bloco-botoes">
                        <button type="submit" class="btn-salvar">Entrar</button>
                    </div>
                </form>
                <p class="mt-3 mb-1"><a href="${pageContext.request.contextPath}/EsqueciSenha.jsp">Esqueci minha senha</a></p>
                <p class="mb-0"><a href="${pageContext.request.contextPath}/CadastrarUsuario.jsp">Cadastrar usuário</a></p>
            </div>
            <c:if test="${param.saiu == '1'}">
                <div class="alerta-mensagem mt-3" role="alert">Sessão encerrada.</div>
            </c:if>
            <c:if test="${not empty mensagem}">
                <div class="alerta-mensagem mt-3" role="alert">${mensagem}</div>
            </c:if>
        </div>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>
