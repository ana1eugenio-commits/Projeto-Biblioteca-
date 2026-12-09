package com.mycompany.bibliotecasofiaana.controlador;

import com.mycompany.bibliotecasofiaana.modelo.dao.CategoriaDAO;
import com.mycompany.bibliotecasofiaana.modelo.entidade.Categoria;
import com.mycompany.bibliotecasofiaana.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/CategoriaControlador")
public class CategoriaControlador extends HttpServlet {

    String codCategoria, nomeCategoria;
    Categoria objCategoria;
    CategoriaDAO objCategoriaDAO;

    @Override
    public void init() throws ServletException {
        objCategoria = new Categoria();
        objCategoriaDAO = new CategoriaDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            
            codCategoria = request.getParameter("codCategoria");
            nomeCategoria = request.getParameter("nomeCategoria");

            switch (opcao) {
                case "cadastrar":
                    cadastrar(request, response);
                    break;
                case "confirmarAlterar":
                    confirmarAlterar(request, response);
                    break;
                case "executarAlterar":
                    executarAlterar(request, response);
                    break;
                case "confirmarExcluir":
                    confirmarExcluir(request, response);
                    break;
                case "executarExcluir":
                    executarExcluir(request, response);
                    break;
                case "cancelar":
                    cancelar(request, response);
                    break;
                default:
                    throw new IllegalArgumentException("Opção Inválida: " + opcao);
            }
        } catch (Exception ex) {
            response.getWriter().println("Erro: " + ex.getMessage());
        }
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objCategoria.setNomeCategoria(nomeCategoria);
        objCategoriaDAO.salvar(objCategoria);
        request.setAttribute("mensagem", "Categoria cadastrada com sucesso!");
        encaminharPagina(request, response);
    }

    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarAlterar");
        setAttributes(request);
        request.setAttribute("mensagem", "Edite o nome da categoria e clique em salvar");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objCategoria.setCodCategoria(Integer.parseInt(codCategoria));
        objCategoria.setNomeCategoria(nomeCategoria);
        objCategoriaDAO.alterar(objCategoria);
        request.setAttribute("mensagem", "Categoria alterada com sucesso!");
        encaminharPagina(request, response);
    }

    protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarExcluir");
        setAttributes(request);
        request.setAttribute("mensagem", "Tem certeza que deseja excluir esta categoria?");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objCategoria.setCodCategoria(Integer.parseInt(codCategoria));
        objCategoriaDAO.excluir(objCategoria);
        request.setAttribute("mensagem", "Categoria excluída com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "cadastrar");
        request.setAttribute("codCategoria", "0");
        request.setAttribute("nomeCategoria", "");
        encaminharPagina(request, response);
    }

    private void setAttributes(HttpServletRequest request) {
        request.setAttribute("codCategoria", codCategoria);
        request.setAttribute("nomeCategoria", nomeCategoria);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Categoria> listaCategoria = objCategoriaDAO.buscarTodos();
        request.setAttribute("listaCategoria", listaCategoria);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroCategoria.jsp");
        dispatcher.forward(request, response);
    }
}
