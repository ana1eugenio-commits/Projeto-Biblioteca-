package com.mycompany.bibliotecasofiaana.controlador;

import com.mycompany.bibliotecasofiaana.modelo.dao.UsuarioDAO;
import com.mycompany.bibliotecasofiaana.modelo.entidade.Usuario;
import com.mycompany.bibliotecasofiaana.servico.WebConstante;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import org.mindrot.jbcrypt.BCrypt;

/**
 * POST opcao=cadastrar -> cadastra usuário (senha vira hash BCrypt)
 * POST opcao=login     -> confere a senha com BCrypt e cria a sessão
 * GET                  -> logout (encerra a sessão)
 */
@WebServlet(WebConstante.BASE_PATH + "/LoginControlador")
public class LoginControlador extends HttpServlet {

    private UsuarioDAO usuarioDAO;

    @Override
    public void init() throws ServletException {
        usuarioDAO = new UsuarioDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String opcao = request.getParameter("opcao");
        if ("cadastrar".equals(opcao)) {
            cadastrar(request, response);
        } else if ("login".equals(opcao)) {
            login(request, response);
        } else {
            request.setAttribute("mensagem", "Opção inválida.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }
    }

    private void login(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        if (username != null) username = username.trim();
        String password = request.getParameter("password");
        Usuario usuario = usuarioDAO.buscarUsuarioPorNomeUsuario(username);

        // BCrypt.checkpw pega o "salt" que está dentro do hash salvo, gera o hash da senha digitada
        // e compara os dois. A senha original nunca é recuperada.
        if (usuario != null && password != null && senhaConfere(password, usuario.getSenhaHash())) {
            HttpSession antiga = request.getSession(false);
            if (antiga != null) {
                antiga.invalidate(); // evita reaproveitar sessão antiga (session fixation)
            }
            HttpSession sessao = request.getSession(true);
            sessao.setAttribute("user", usuario.getNomeUsuario());
            sessao.setAttribute("idUsuario", usuario.getId());
            response.sendRedirect(request.getContextPath() + "/index.jsp");
        } else {
            request.setAttribute("mensagem", "Usuário ou senha inválidos.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }
    }

    private void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");
        if (username != null) username = username.trim();

        if (username == null || username.isBlank() || password == null || password.length() < 6) {
            request.setAttribute("mensagem", "Informe o usuário e uma senha com pelo menos 6 caracteres.");
            request.getRequestDispatcher("/CadastrarUsuario.jsp").forward(request, response);
            return;
        }
        if (usuarioDAO.buscarUsuarioPorNomeUsuario(username) != null) {
            request.setAttribute("mensagem", "Esse nome de usuário já existe.");
            request.getRequestDispatcher("/CadastrarUsuario.jsp").forward(request, response);
            return;
        }
        if (usuarioDAO.registrarUsuario(username, password, email)) {
            request.setAttribute("mensagem", "Usuário cadastrado com sucesso! Faça o login.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        } else {
            request.setAttribute("mensagem", "Não foi possível cadastrar o usuário. Erro do banco: " + usuarioDAO.getUltimoErro());
            request.getRequestDispatcher("/CadastrarUsuario.jsp").forward(request, response);
        }
    }

    /** Evita erro 500 se o hash salvo no banco estiver vazio ou inválido. */
    private boolean senhaConfere(String senha, String hash) {
        try {
            return hash != null && BCrypt.checkpw(senha, hash);
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        logout(request, response);
    }

    private void logout(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false); // pega a sessão sem criar uma nova
        if (session != null) {
            session.invalidate(); // encerra a sessão: "user" deixa de existir
        }
        // redireciona (em vez de forward) para a URL do navegador ficar em /login.jsp
        response.sendRedirect(request.getContextPath() + "/login.jsp?saiu=1");
    }
}
