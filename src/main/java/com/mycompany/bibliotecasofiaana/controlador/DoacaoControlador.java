package com.mycompany.bibliotecasofiaana.controlador;

import com.mycompany.bibliotecasofiaana.modelo.dao.ClienteDAO;
import com.mycompany.bibliotecasofiaana.modelo.dao.DoacaoDAO;
import com.mycompany.bibliotecasofiaana.modelo.entidade.Doacao;
import com.mycompany.bibliotecasofiaana.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/DoacaoControlador")
public class DoacaoControlador extends HttpServlet {

    String codDoacao, codCliente, dataDoacao, descricao;
    Doacao objDoacao;
    DoacaoDAO objDoacaoDAO;
    ClienteDAO objClienteDAO;

    @Override
    public void init() throws ServletException {
        objDoacao = new Doacao();
        objDoacaoDAO = new DoacaoDAO();
        objClienteDAO = new ClienteDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }

            codDoacao = request.getParameter("codDoacao");
            codCliente = request.getParameter("codCliente");
            dataDoacao = request.getParameter("dataDoacao");
            descricao = request.getParameter("descricao");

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
        objDoacaoDAO.salvar(objDoacao);
        request.setAttribute("mensagem", "Doação cadastrada com sucesso!");
        encaminharPagina(request, response);
    }

    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarAlterar");
        setAttributes(request);
        request.setAttribute("mensagem", "Edite os dados e clique no botão salvar");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objDoacao.setCodDoacao(Integer.parseInt(codDoacao));
        popularObjeto();
        objDoacaoDAO.alterar(objDoacao);
        request.setAttribute("mensagem", "Cadastro da doação alterado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarExcluir");
        setAttributes(request);
        request.setAttribute("mensagem", "Tem certeza que deseja excluir esta doação?");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objDoacao.setCodDoacao(Integer.parseInt(codDoacao));
        objDoacaoDAO.excluir(objDoacao);
        request.setAttribute("mensagem", "Doação excluída com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "cadastrar");
        request.setAttribute("codDoacao", "0");
        encaminharPagina(request, response);
    }

    private void popularObjeto() {
        if (codCliente != null && !codCliente.isEmpty()) {
            objDoacao.setCodCliente(Integer.parseInt(codCliente));
        }
        if (dataDoacao != null && !dataDoacao.isEmpty()) {
            objDoacao.setDataDoacao(Date.valueOf(dataDoacao));
        }
        objDoacao.setDescricao(descricao);
    }

    private void setAttributes(HttpServletRequest request) {
        request.setAttribute("codDoacao", codDoacao);
        request.setAttribute("codCliente", codCliente);
        request.setAttribute("dataDoacao", dataDoacao);
        request.setAttribute("descricao", descricao);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Doacao> listaDoacao = objDoacaoDAO.buscarTodos();
        request.setAttribute("listaDoacao", listaDoacao);
        request.setAttribute("listaCliente", objClienteDAO.buscarTodos());
        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroDoacao.jsp");
        dispatcher.forward(request, response);
    }
}
