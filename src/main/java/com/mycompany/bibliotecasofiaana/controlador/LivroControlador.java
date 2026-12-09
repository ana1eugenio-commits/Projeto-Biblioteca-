package com.mycompany.bibliotecasofiaana.controlador;

import com.mycompany.bibliotecasofiaana.modelo.dao.AutorDAO;
import com.mycompany.bibliotecasofiaana.modelo.dao.CategoriaDAO;
import com.mycompany.bibliotecasofiaana.modelo.dao.FornecedorDAO;
import com.mycompany.bibliotecasofiaana.modelo.dao.LivroDAO;
import com.mycompany.bibliotecasofiaana.modelo.entidade.Livro;
import com.mycompany.bibliotecasofiaana.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/LivroControlador")
public class LivroControlador extends HttpServlet {

    String codLivro, nomeLivro, anoPublicacao, editora, edicao, estoque, autorCodAutor, categoriaCodCategoria, fornecedorCodFonecedor;
    Livro objLivro;
    LivroDAO objLivroDAO;
    AutorDAO objAutorDAO;
    CategoriaDAO objCategoriaDAO;
    FornecedorDAO objFornecedorDAO;

    @Override
    public void init() throws ServletException {
        objLivro = new Livro();
        objLivroDAO = new LivroDAO();
        objAutorDAO = new AutorDAO();
        objCategoriaDAO = new CategoriaDAO();
        objFornecedorDAO = new FornecedorDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }

            codLivro = request.getParameter("codLivro");
            nomeLivro = request.getParameter("nomeLivro");
            anoPublicacao = request.getParameter("anoPublicacao");
            editora = request.getParameter("editora");
            edicao = request.getParameter("edicao");
            estoque = request.getParameter("estoque");
            autorCodAutor = request.getParameter("autorCodAutor");
            categoriaCodCategoria = request.getParameter("categoriaCodCategoria");
            fornecedorCodFonecedor = request.getParameter("fornecedorCodFonecedor");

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
        popularObjeto();
        if (objLivro.getAutorCodAutor() == null || objLivro.getCategoriaCodCategoria() == null || objLivro.getFornecedorCodFonecedor() == null) {
            request.setAttribute("mensagem", "Erro: selecione Autor, Categoria e Fornecedor antes de salvar.");
        } else {
            boolean sucesso = objLivroDAO.salvar(objLivro);
            request.setAttribute("mensagem", sucesso ? "Livro cadastrado com sucesso!" : "Erro ao cadastrar o livro. Verifique o console do servidor para detalhes.");
        }
        encaminharPagina(request, response);
    }

    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarAlterar");
        setAttributes(request);
        request.setAttribute("mensagem", "Edite os dados e clique no botão salvar");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objLivro.setCodLivro(Integer.parseInt(codLivro));
        popularObjeto();
        boolean sucesso = objLivroDAO.alterar(objLivro);
        request.setAttribute("mensagem", sucesso ? "Cadastro do livro alterado com sucesso!" : "Erro ao alterar o livro. Verifique o console do servidor para detalhes.");
        encaminharPagina(request, response);
    }

    protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarExcluir");
        setAttributes(request);
        request.setAttribute("mensagem", "Tem certeza que deseja excluir este livro?");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objLivro.setCodLivro(Integer.parseInt(codLivro));
        objLivroDAO.excluir(objLivro);
        request.setAttribute("mensagem", "Livro excluído com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "cadastrar");
        request.setAttribute("codLivro", "0");
        encaminharPagina(request, response);
    }

    private void popularObjeto() {
        objLivro.setNomeLivro(nomeLivro);
        if (anoPublicacao != null && !anoPublicacao.isEmpty()) {
            objLivro.setAnoPublicacao(Integer.parseInt(anoPublicacao));
        }
        objLivro.setEditora(editora);
        if (edicao != null && !edicao.isEmpty()) {
            objLivro.setEdicao(Integer.parseInt(edicao));
        }
        if (estoque != null && !estoque.isEmpty()) {
            objLivro.setEstoque(Integer.parseInt(estoque));
        }
        if (autorCodAutor != null && !autorCodAutor.isEmpty()) {
            objLivro.setAutorCodAutor(Integer.parseInt(autorCodAutor));
        }
        if (categoriaCodCategoria != null && !categoriaCodCategoria.isEmpty()) {
            objLivro.setCategoriaCodCategoria(Integer.parseInt(categoriaCodCategoria));
        }
        if (fornecedorCodFonecedor != null && !fornecedorCodFonecedor.isEmpty()) {
            objLivro.setFornecedorCodFonecedor(Integer.parseInt(fornecedorCodFonecedor));
        }
    }

    private void setAttributes(HttpServletRequest request) {
        request.setAttribute("codLivro", codLivro);
        request.setAttribute("nomeLivro", nomeLivro);
        request.setAttribute("anoPublicacao", anoPublicacao);
        request.setAttribute("editora", editora);
        request.setAttribute("edicao", edicao);
        request.setAttribute("estoque", estoque);
        request.setAttribute("autorCodAutor", autorCodAutor);
        request.setAttribute("categoriaCodCategoria", categoriaCodCategoria);
        request.setAttribute("fornecedorCodFonecedor", fornecedorCodFonecedor);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Livro> listaLivro = objLivroDAO.buscarTodos();
        request.setAttribute("listaLivro", listaLivro);
        // Listas para preencher os combos (select) das chaves estrangeiras
        request.setAttribute("listaAutor", objAutorDAO.buscarTodos());
        request.setAttribute("listaCategoria", objCategoriaDAO.buscarTodos());
        request.setAttribute("listaFornecedor", objFornecedorDAO.buscarTodos());
        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroLivro.jsp");
        dispatcher.forward(request, response);
    }
}
