package com.mycompany.bibliotecasofiaana.servico;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Filtro que intercepta TODAS as requisições (/*) antes de chegarem
 * aos Servlets/JSPs. Se a página for protegida e não houver "user"
 * na sessão, redireciona para o login.
 */
@WebFilter(urlPatterns = {"/*"})
public class AuthFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        String path = httpRequest.getRequestURI().substring(httpRequest.getContextPath().length());

        boolean publica = path.equals("/") || path.isEmpty()
                || path.equalsIgnoreCase("/menu.jsp")
                || path.equalsIgnoreCase("/login.jsp")
                || path.equalsIgnoreCase("/CadastrarUsuario.jsp")
                || path.equalsIgnoreCase("/EsqueciSenha.jsp")
                || path.equalsIgnoreCase("/RedefinirSenha.jsp")
                || path.equalsIgnoreCase(WebConstante.BASE_PATH + "/LoginControlador")
                || path.equalsIgnoreCase(WebConstante.BASE_PATH + "/RecuperarSenhaControlador")
                || path.startsWith("/css/");

        if (publica) {
            chain.doFilter(request, response);
            return;
        }

        HttpSession sessao = httpRequest.getSession(false); // não cria sessão nova
        if (sessao != null && sessao.getAttribute("user") != null) {
            // impede que o botão "voltar" mostre páginas protegidas depois do logout
            httpResponse.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
            httpResponse.setHeader("Pragma", "no-cache");
            httpResponse.setDateHeader("Expires", 0);
            chain.doFilter(request, response); // autenticado: segue
        } else {
            httpResponse.sendRedirect(httpRequest.getContextPath() + "/login.jsp");
        }
    }

    @Override
    public void destroy() {
    }
}
