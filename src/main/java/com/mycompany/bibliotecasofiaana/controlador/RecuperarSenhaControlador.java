package com.mycompany.bibliotecasofiaana.controlador;

import com.mycompany.bibliotecasofiaana.modelo.dao.TokenRecuperacaoDAO;
import com.mycompany.bibliotecasofiaana.modelo.dao.UsuarioDAO;
import com.mycompany.bibliotecasofiaana.modelo.entidade.Usuario;
import com.mycompany.bibliotecasofiaana.servico.EmailServico;
import com.mycompany.bibliotecasofiaana.servico.WebConstante;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Fluxo "Esqueci minha senha":
 *  POST opcao=solicitar  -> recebe e-mail, gera token, envia link por e-mail
 *  GET  ?token=...       -> confere token e abre a página para nova senha
 *  POST opcao=redefinir  -> confere token, grava novo hash BCrypt e invalida o token
 */
@WebServlet(WebConstante.BASE_PATH + "/RecuperarSenhaControlador")
public class RecuperarSenhaControlador extends HttpServlet {

    private UsuarioDAO usuarioDAO;
    private TokenRecuperacaoDAO tokenDAO;

    @Override
    public void init() throws ServletException {
        usuarioDAO = new UsuarioDAO();
        tokenDAO = new TokenRecuperacaoDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String token = request.getParameter("token");
        if (tokenDAO.validarToken(token) == -1) {
            request.setAttribute("mensagem", "Link inválido, expirado ou já utilizado. Solicite novamente.");
            request.getRequestDispatcher("/EsqueciSenha.jsp").forward(request, response);
            return;
        }
        request.setAttribute("token", token);
        request.getRequestDispatcher("/RedefinirSenha.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String opcao = request.getParameter("opcao");
        if ("solicitar".equals(opcao)) {
            solicitar(request, response);
        } else if ("redefinir".equals(opcao)) {
            redefinir(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
        }
    }

    private void solicitar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("email");
        Usuario usuario = (email == null) ? null : usuarioDAO.buscarUsuarioPorEmail(email.trim());

        if (usuario == null) {
            request.setAttribute("mensagem", "Não existe usuário cadastrado com esse e-mail.");
            request.getRequestDispatcher("/EsqueciSenha.jsp").forward(request, response);
            return;
        }

        String token = tokenDAO.gerarToken(usuario.getId());
        if (token == null) {
            request.setAttribute("mensagem", "Erro ao gerar o link de recuperação: " + tokenDAO.getUltimoErro());
            request.getRequestDispatcher("/EsqueciSenha.jsp").forward(request, response);
            return;
        }

        // monta o link completo, ex.: http://localhost:8080/bibliotecaSofiaAna/.../RecuperarSenhaControlador?token=XYZ
        String link = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort()
                + request.getContextPath() + WebConstante.BASE_PATH + "/RecuperarSenhaControlador?token=" + token;

        System.out.println("[Recuperação de senha] Link gerado: " + link);
        boolean enviado;
        try {
            enviado = EmailServico.enviarLinkRecuperacao(usuario.getEmail(), usuario.getNomeUsuario(), link);
        } catch (Throwable t) { // ex.: biblioteca de e-mail ausente no servidor
            t.printStackTrace();
            enviado = false;
        }
        if (enviado) {
            request.setAttribute("mensagem", "Enviamos um link de recuperação para o seu e-mail. Ele vale "
                    + TokenRecuperacaoDAO.MINUTOS_VALIDADE + " minutos.");
        } else {
            // e-mail não configurado: mostra o link na própria tela para poder testar
            request.setAttribute("mensagem", "O e-mail não pôde ser enviado (configure o EmailServico.java). "
                    + "Para testar, use o link abaixo. Ele vale " + TokenRecuperacaoDAO.MINUTOS_VALIDADE + " minutos.");
            request.setAttribute("linkRecuperacao", link);
        }
        request.getRequestDispatcher("/EsqueciSenha.jsp").forward(request, response);
    }

    private void redefinir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String token = request.getParameter("token");
        String senha = request.getParameter("password");
        String confirmar = request.getParameter("confirmar");

        int idUsuario = tokenDAO.validarToken(token);
        if (idUsuario == -1) {
            request.setAttribute("mensagem", "Link inválido, expirado ou já utilizado. Solicite novamente.");
            request.getRequestDispatcher("/EsqueciSenha.jsp").forward(request, response);
            return;
        }
        if (senha == null || senha.length() < 6 || !senha.equals(confirmar)) {
            request.setAttribute("token", token);
            request.setAttribute("mensagem", "As senhas devem ser iguais e ter pelo menos 6 caracteres.");
            request.getRequestDispatcher("/RedefinirSenha.jsp").forward(request, response);
            return;
        }

        usuarioDAO.atualizarSenha(idUsuario, senha); // novo hash BCrypt
        tokenDAO.invalidarToken(token);              // token não pode ser usado de novo

        request.setAttribute("mensagem", "Senha alterada com sucesso! Faça o login com a nova senha.");
        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }
}
