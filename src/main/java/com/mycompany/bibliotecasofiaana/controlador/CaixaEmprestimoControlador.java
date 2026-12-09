package com.mycompany.bibliotecasofiaana.controlador;

import com.mycompany.bibliotecasofiaana.modelo.dao.ClienteDAO;
import com.mycompany.bibliotecasofiaana.modelo.dao.EmprestimoDAO;
import com.mycompany.bibliotecasofiaana.modelo.dao.ItensEmprestimoDAO;
import com.mycompany.bibliotecasofiaana.modelo.dao.LivroDAO;
import com.mycompany.bibliotecasofiaana.modelo.entidade.Emprestimo;
import com.mycompany.bibliotecasofiaana.modelo.entidade.ItensEmprestimo;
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

/**
 * CADASTRO EM DUAS TABELAS AO MESMO TEMPO (MESTRE-DETALHE).
 *
 * Grava primeiro o EMPRÉSTIMO (tabela principal "emprestimo") e depois os
 * livros emprestados (tabela relacionada "itensemprestimo"), tudo dentro do
 * mesmo processo de cadastro — igual ao exemplo Venda / ItensVenda.
 */
@WebServlet(WebConstante.BASE_PATH + "/CaixaEmprestimoControlador")
public class CaixaEmprestimoControlador extends HttpServlet {

    String codEmprestimo, clienteCodCliente, dataEmprestimo, dataPrevistaDevolucao, codLivro, codLivroAntigo, dataDevolucao, status;

    Emprestimo objEmprestimo;
    EmprestimoDAO objEmprestimoDAO;
    ItensEmprestimo objItensEmprestimo;
    ItensEmprestimoDAO objItensEmprestimoDAO;
    ClienteDAO objClienteDAO;
    LivroDAO objLivroDAO;

    @Override
    public void init() throws ServletException {
        objEmprestimo = new Emprestimo();
        objEmprestimoDAO = new EmprestimoDAO();
        objItensEmprestimo = new ItensEmprestimo();
        objItensEmprestimoDAO = new ItensEmprestimoDAO();
        objClienteDAO = new ClienteDAO();
        objLivroDAO = new LivroDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "iniciar";
            }

            codEmprestimo = request.getParameter("codEmprestimo");
            clienteCodCliente = request.getParameter("clienteCodCliente");
            dataEmprestimo = request.getParameter("dataEmprestimo");
            dataPrevistaDevolucao = request.getParameter("dataPrevistaDevolucao");
            codLivro = request.getParameter("codLivro");
            codLivroAntigo = request.getParameter("codLivroAntigo");
            dataDevolucao = request.getParameter("dataDevolucao");
            status = request.getParameter("status");

            switch (opcao) {
                case "iniciar":
                    iniciar(request, response);
                    break;
                case "cadastrar":       // 1º passo: grava o EMPRÉSTIMO (tabela principal)
                    cadastrar(request, response);
                    break;
                case "adicionarItem":   // 2º passo: grava os LIVROS do empréstimo (tabela relacionada)
                    adicionarItem(request, response);
                    break;
                case "alterarItem":       // ALTERAR um livro já lançado no empréstimo
                    alterarItem(request, response);
                    break;
                case "removerItem":
                    removerItem(request, response);
                    break;
                case "finalizar":
                    finalizar(request, response);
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

    protected void iniciar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        codEmprestimo = "0";
        request.setAttribute("mensagem", "Cadastre o empréstimo para depois lançar os livros.");
        encaminharPagina(request, response);
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        if (dataEmprestimo != null && !dataEmprestimo.isEmpty()) {
            objEmprestimo.setDataEmprestimo(Date.valueOf(dataEmprestimo));
        }
        if (dataPrevistaDevolucao != null && !dataPrevistaDevolucao.isEmpty()) {
            objEmprestimo.setDataPrevistaDevolucao(Date.valueOf(dataPrevistaDevolucao));
        }
        objEmprestimo.setDataDevolucao(null);
        objEmprestimo.setMulta(BigDecimal.ZERO);
        objEmprestimo.setStatus("emprestado");
        if (clienteCodCliente != null && !clienteCodCliente.isEmpty()) {
            objEmprestimo.setClienteCodCliente(Integer.parseInt(clienteCodCliente));
        }

        objEmprestimoDAO.salvar(objEmprestimo);
        codEmprestimo = String.valueOf(objEmprestimoDAO.getLastId()); // chave gerada do principal

        request.setAttribute("mensagem", "Empréstimo cadastrado com sucesso! Agora informe os livros.");
        encaminharPagina(request, response);
    }

    protected void adicionarItem(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objItensEmprestimo.setCodEmprestimo(Integer.parseInt(codEmprestimo));
        objItensEmprestimo.setCodLivro(Integer.parseInt(codLivro));
        if (dataPrevistaDevolucao != null && !dataPrevistaDevolucao.isEmpty()) {
            objItensEmprestimo.setDataPrevistaDevolucao(Date.valueOf(dataPrevistaDevolucao));
        }
        objItensEmprestimo.setDataDevolucao(null);
        objItensEmprestimo.setStatus("emprestado");
        objItensEmprestimoDAO.salvar(objItensEmprestimo);

        request.setAttribute("mensagem", "Item de empréstimo cadastrado com sucesso!");
        encaminharPagina(request, response);
    }

    /* ALTERAR - atualiza livro, data prevista, devolução e status de um item */
    protected void alterarItem(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objItensEmprestimo.setCodEmprestimo(Integer.parseInt(codEmprestimo));
        objItensEmprestimo.setCodLivro(Integer.parseInt(codLivro));
        objItensEmprestimo.setDataPrevistaDevolucao(
                (dataPrevistaDevolucao == null || dataPrevistaDevolucao.isEmpty()) ? null : Date.valueOf(dataPrevistaDevolucao));
        objItensEmprestimo.setDataDevolucao(
                (dataDevolucao == null || dataDevolucao.isEmpty()) ? null : Date.valueOf(dataDevolucao));
        objItensEmprestimo.setStatus((status == null || status.isEmpty()) ? "emprestado" : status);
        int livroAntigo = (codLivroAntigo == null || codLivroAntigo.isEmpty())
                ? objItensEmprestimo.getCodLivro() : Integer.parseInt(codLivroAntigo);
        objItensEmprestimoDAO.alterar(objItensEmprestimo, livroAntigo);

        request.setAttribute("mensagem", "Item do empréstimo alterado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void removerItem(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objItensEmprestimo.setCodEmprestimo(Integer.parseInt(codEmprestimo));
        objItensEmprestimo.setCodLivro(Integer.parseInt(codLivro));
        objItensEmprestimoDAO.excluir(objItensEmprestimo);

        request.setAttribute("mensagem", "Item removido do empréstimo!");
        encaminharPagina(request, response);
    }

    protected void finalizar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        codEmprestimo = "0";
        request.setAttribute("mensagem", "Empréstimo finalizado!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        if (codEmprestimo != null && !codEmprestimo.isEmpty() && !codEmprestimo.equals("0")) {
            int cod = Integer.parseInt(codEmprestimo);
            objItensEmprestimoDAO.excluirPorEmprestimo(cod);
            objEmprestimo.setCodEmprestimo(cod);
            objEmprestimoDAO.excluir(objEmprestimo);
            request.setAttribute("mensagem", "Empréstimo cancelado!");
        }
        codEmprestimo = "0";
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        if (codEmprestimo == null || codEmprestimo.isEmpty()) {
            codEmprestimo = "0";
        }
        request.setAttribute("codEmprestimo", codEmprestimo);
        request.setAttribute("clienteCodCliente", clienteCodCliente);
        request.setAttribute("dataEmprestimo", dataEmprestimo);
        request.setAttribute("dataPrevistaDevolucao", dataPrevistaDevolucao);
        request.setAttribute("listaCliente", objClienteDAO.buscarTodos());
        request.setAttribute("listaLivro", objLivroDAO.buscarTodos());
        if (!codEmprestimo.equals("0")) {
            request.setAttribute("emprestimo", objEmprestimoDAO.buscarPorIdComCliente(Integer.parseInt(codEmprestimo)));
            request.setAttribute("listaItens", objItensEmprestimoDAO.buscarPorEmprestimo(Integer.parseInt(codEmprestimo)));
        }
        RequestDispatcher dispatcher = request.getRequestDispatcher("/CaixaEmprestimo.jsp");
        dispatcher.forward(request, response);
    }
}
