package com.mycompany.bibliotecasofiaana.controlador;

import com.mycompany.bibliotecasofiaana.modelo.dao.ClienteDAO;
import com.mycompany.bibliotecasofiaana.modelo.dao.EmprestimoDAO;
import com.mycompany.bibliotecasofiaana.modelo.dao.LivroDAO;
import com.mycompany.bibliotecasofiaana.modelo.entidade.Emprestimo;
import com.mycompany.bibliotecasofiaana.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/EmprestimoControlador")
public class EmprestimoControlador extends HttpServlet {

    String codEmprestimo, dataEmprestimo, dataPrevistaDevolucao, dataDevolucao, multa, status, clienteCodCliente;
    Emprestimo objEmprestimo;
    EmprestimoDAO objEmprestimoDAO;
    LivroDAO objLivroDAO;
    ClienteDAO objClienteDAO;

    @Override
    public void init() throws ServletException {
        objEmprestimo = new Emprestimo();
        objEmprestimoDAO = new EmprestimoDAO();
        objLivroDAO = new LivroDAO();
        objClienteDAO = new ClienteDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }

            codEmprestimo = request.getParameter("codEmprestimo");
            dataEmprestimo = request.getParameter("dataEmprestimo");
            dataPrevistaDevolucao = request.getParameter("dataPrevistaDevolucao");
            dataDevolucao = request.getParameter("dataDevolucao");
            multa = request.getParameter("multa");
            status = request.getParameter("status");
            clienteCodCliente = request.getParameter("clienteCodCliente");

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
        objEmprestimoDAO.salvar(objEmprestimo);
        request.setAttribute("mensagem", "Empréstimo cadastrado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarAlterar");
        setAttributes(request);
        request.setAttribute("mensagem", "Edite os dados e clique no botão salvar");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objEmprestimo.setCodEmprestimo(Integer.parseInt(codEmprestimo));
        popularObjeto();
        objEmprestimoDAO.alterar(objEmprestimo);
        request.setAttribute("mensagem", "Cadastro do empréstimo alterado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarExcluir");
        setAttributes(request);
        request.setAttribute("mensagem", "Tem certeza que deseja excluir este empréstimo?");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objEmprestimo.setCodEmprestimo(Integer.parseInt(codEmprestimo));
        objEmprestimoDAO.excluir(objEmprestimo);
        request.setAttribute("mensagem", "Empréstimo excluído com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "cadastrar");
        request.setAttribute("codEmprestimo", "0");
        encaminharPagina(request, response);
    }

    private void popularObjeto() {
        if (dataEmprestimo != null && !dataEmprestimo.isEmpty()) {
            objEmprestimo.setDataEmprestimo(Date.valueOf(dataEmprestimo));
        }
        if (dataPrevistaDevolucao != null && !dataPrevistaDevolucao.isEmpty()) {
            objEmprestimo.setDataPrevistaDevolucao(Date.valueOf(dataPrevistaDevolucao));
        }
        if (dataDevolucao != null && !dataDevolucao.isEmpty()) {
            objEmprestimo.setDataDevolucao(Date.valueOf(dataDevolucao));
        }
        if (multa != null && !multa.isEmpty()) {
            objEmprestimo.setMulta(new BigDecimal(multa));
        } else {
            objEmprestimo.setMulta(BigDecimal.ZERO);
        }
        objEmprestimo.setStatus(status);
        if (clienteCodCliente != null && !clienteCodCliente.isEmpty()) {
            objEmprestimo.setClienteCodCliente(Integer.parseInt(clienteCodCliente));
        }
    }

    private void setAttributes(HttpServletRequest request) {
        request.setAttribute("codEmprestimo", codEmprestimo);
        request.setAttribute("dataEmprestimo", dataEmprestimo);
        request.setAttribute("dataPrevistaDevolucao", dataPrevistaDevolucao);
        request.setAttribute("dataDevolucao", dataDevolucao);
        request.setAttribute("multa", multa);
        request.setAttribute("status", status);
        request.setAttribute("clienteCodCliente", clienteCodCliente);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Emprestimo> listaEmprestimo = objEmprestimoDAO.buscarTodos();
        request.setAttribute("listaEmprestimo", listaEmprestimo);
        request.setAttribute("listaLivro", objLivroDAO.buscarTodos());
        request.setAttribute("listaCliente", objClienteDAO.buscarTodos());
        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroEmprestimo.jsp");
        dispatcher.forward(request, response);
    }
}
