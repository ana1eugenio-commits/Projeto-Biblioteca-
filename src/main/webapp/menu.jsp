<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>

<c:set var="uriAtual" value="${pageContext.request.requestURI}" />

<nav class="navbar navbar-expand-lg navbar-custom">
    <div class="container-fluid">
        <a class="navbar-brand" href="${pageContext.request.contextPath}/index.jsp">
            📚 Biblioteca Sofia Ana
        </a>

        <button class="navbar-toggler" type="button" data-bs-toggle="collapse"
                data-bs-target="#menuPrincipal" aria-controls="menuPrincipal"
                aria-expanded="false" aria-label="Alternar navegação">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="menuPrincipal">
            <ul class="navbar-nav ms-auto">
                <c:choose>
                    <c:when test="${empty sessionScope.user}">
                        <li class="nav-item">
                            <a class="nav-link ${fn:endsWith(uriAtual, 'login.jsp') ? 'active' : ''}"
                               href="${pageContext.request.contextPath}/login.jsp">Login</a>
                        </li>
                    </c:when>
                    <c:otherwise>
                        <li class="nav-item">
                            <span class="nav-link">👤 ${sessionScope.user}</span>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="${pageContext.request.contextPath}${URL_BASE}/LoginControlador">Logout</a>
                        </li>
                    </c:otherwise>
                </c:choose>
                <li class="nav-item">
                    <a class="nav-link ${fn:endsWith(uriAtual, 'index.jsp') ? 'active' : ''}"
                       href="${pageContext.request.contextPath}/index.jsp">HOME</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${fn:contains(uriAtual, 'AutorControlador') ? 'active' : ''}"
                       href="${pageContext.request.contextPath}${URL_BASE}/AutorControlador?opcao=cancelar">AUTOR</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${fn:contains(uriAtual, 'CategoriaControlador') ? 'active' : ''}"
                       href="${pageContext.request.contextPath}${URL_BASE}/CategoriaControlador?opcao=cancelar">CATEGORIA</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${fn:contains(uriAtual, 'ClienteControlador') ? 'active' : ''}"
                       href="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador?opcao=cancelar">CLIENTE</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${fn:contains(uriAtual, 'EventoControlador') ? 'active' : ''}"
                       href="${pageContext.request.contextPath}${URL_BASE}/EventoControlador?opcao=cancelar">EVENTO</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${fn:contains(uriAtual, 'FornecedorControlador') ? 'active' : ''}"
                       href="${pageContext.request.contextPath}${URL_BASE}/FornecedorControlador?opcao=cancelar">FORNECEDOR</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${fn:contains(uriAtual, 'FuncionarioControlador') ? 'active' : ''}"
                       href="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador?opcao=cancelar">FUNCIONARIO</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${fn:contains(uriAtual, 'LivroControlador') ? 'active' : ''}"
                       href="${pageContext.request.contextPath}${URL_BASE}/LivroControlador?opcao=cancelar">LIVRO</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${fn:contains(uriAtual, 'DoacaoControlador') ? 'active' : ''}"
                       href="${pageContext.request.contextPath}${URL_BASE}/DoacaoControlador?opcao=cancelar">DOACAO</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${fn:contains(uriAtual, 'EmprestimoControlador') ? 'active' : ''}"
                       href="${pageContext.request.contextPath}${URL_BASE}/EmprestimoControlador?opcao=cancelar">EMPRESTIMO</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${fn:contains(uriAtual, 'CaixaDoacaoControlador') ? 'active' : ''}"
                       href="${pageContext.request.contextPath}${URL_BASE}/CaixaDoacaoControlador?opcao=iniciar">DOAR LIVROS</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${fn:contains(uriAtual, 'CaixaEmprestimoControlador') ? 'active' : ''}"
                       href="${pageContext.request.contextPath}${URL_BASE}/CaixaEmprestimoControlador?opcao=iniciar">EMPRESTAR LIVROS</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${fn:contains(uriAtual, 'RelatoriosControlador') ? 'active' : ''}"
                       href="${pageContext.request.contextPath}${URL_BASE}/RelatoriosControlador">RELATÓRIOS</a>
                </li>
            </ul>
        </div>
    </div>
</nav>
