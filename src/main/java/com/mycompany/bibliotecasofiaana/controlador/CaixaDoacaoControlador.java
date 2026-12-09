package com.mycompany.bibliotecasofiaana.controlador;

import com.mycompany.bibliotecasofiaana.modelo.dao.ClienteDAO;
import com.mycompany.bibliotecasofiaana.modelo.dao.DoacaoDAO;
import com.mycompany.bibliotecasofiaana.modelo.dao.ItensDoacaoDAO;
import com.mycompany.bibliotecasofiaana.modelo.dao.LivroDAO;
import com.mycompany.bibliotecasofiaana.modelo.entidade.Doacao;
import com.mycompany.bibliotecasofiaana.modelo.entidade.ItensDoacao;
import com.mycompany.bibliotecasofiaana.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;

/**
 * CADASTRO EM DUAS TABELAS AO MESMO TEMPO (MESTRE-DETALHE).
 *
 * Primeiro grava-se a entidade PRINCIPAL (doacoes) e, em seguida, dentro do
 * mesmo processo de cadastro, gravam-se os registros RELACIONADOS (itensdoacoes).
 * É o mesmo raciocínio do exemplo Venda / ItensVenda.
 */
@WebServlet(WebConstante.BASE_PATH + "/CaixaDoacaoControlador")
public class CaixaDoacaoControlador extends HttpServlet {

    String codDoacao, codCliente, dataDoacao, descricao, codLivro, quantidade, codLivroAntigo;

    Doacao objDoacao;
    DoacaoDAO objDoacaoDAO;
    ItensDoacao objItensDoacao;
    ItensDoacaoDAO objItensDoacaoDAO;
    ClienteDAO objClienteDAO;
    LivroDAO objLivroDAO;

    @Override
    public void init() throws ServletException {
        objDoacao = new Doacao();
        objDoacaoDAO = new DoacaoDAO();
        objItensDoacao = new ItensDoacao();
        objItensDoacaoDAO = new ItensDoacaoDAO();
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

            codDoacao = request.getParameter("codDoacao");
            codCliente = request.getParameter("codCliente");
            dataDoacao = request.getParameter("dataDoacao");
            descricao = request.getParameter("descricao");
            codLivro = request.getParameter("codLivro");
            quantidade = request.getParameter("quantidade");
            codLivroAntigo = request.getParameter("codLivroAntigo");

            switch (opcao) {
                case "iniciar":
                    iniciar(request, response);
                    break;
                case "cadastrar":          // 1º passo: grava a DOAÇÃO (tabela principal)
                    cadastrar(request, response);
                    break;
                case "adicionarItem":      // 2º passo: grava os ITENS (tabela relacionada)
                    adicionarItem(request, response);
                    break;
                case "alterarItem":       // ALTERAR um livro já lançado na doação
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
        codDoacao = "0";
        request.setAttribute("mensagem", "Cadastre a doação (selecione o cliente que vai RECEBER os livros) para depois lançar os livros doados pela biblioteca.");
        encaminharPagina(request, response);
    }

    /* 1º passo - grava o registro PRINCIPAL e recupera o código gerado */
    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        if (codCliente != null && !codCliente.isEmpty()) {
            objDoacao.setCodCliente(Integer.parseInt(codCliente));
        }
        if (dataDoacao != null && !dataDoacao.isEmpty()) {
            objDoacao.setDataDoacao(Date.valueOf(dataDoacao));
        }
        objDoacao.setDescricao(descricao);

        objDoacaoDAO.salvar(objDoacao);
        codDoacao = String.valueOf(objDoacaoDAO.getLastId()); // último id gerado (chave da doação)

        request.setAttribute("mensagem", "Doação cadastrada com sucesso! Agora informe os livros doados.");
        encaminharPagina(request, response);
    }

    /* 2º passo - grava os registros RELACIONADOS (itens) usando a chave do principal */
    protected void adicionarItem(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objItensDoacao.setCodDoacao(Integer.parseInt(codDoacao));
        objItensDoacao.setCodLivro(Integer.parseInt(codLivro));
        objItensDoacao.setQuantidade((quantidade == null || quantidade.isEmpty()) ? 1 : Integer.parseInt(quantidade));
        objItensDoacaoDAO.salvar(objItensDoacao);

        request.setAttribute("mensagem", "Item da doação cadastrado com sucesso!");
        encaminharPagina(request, response);
    }

    /* ALTERAR - atualiza o livro/quantidade de um item já lançado */
    protected void alterarItem(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objItensDoacao.setCodDoacao(Integer.parseInt(codDoacao));
        objItensDoacao.setCodLivro(Integer.parseInt(codLivro));
        objItensDoacao.setQuantidade((quantidade == null || quantidade.isEmpty()) ? 1 : Integer.parseInt(quantidade));
        int livroAntigo = (codLivroAntigo == null || codLivroAntigo.isEmpty())
                ? objItensDoacao.getCodLivro() : Integer.parseInt(codLivroAntigo);
        objItensDoacaoDAO.alterar(objItensDoacao, livroAntigo);

        request.setAttribute("mensagem", "Item da doação alterado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void removerItem(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objItensDoacao.setCodDoacao(Integer.parseInt(codDoacao));
        objItensDoacao.setCodLivro(Integer.parseInt(codLivro));
        objItensDoacaoDAO.excluir(objItensDoacao);

        request.setAttribute("mensagem", "Item removido da doação!");
        encaminharPagina(request, response);
    }

    protected void finalizar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        codDoacao = "0";
        request.setAttribute("mensagem", "Doação finalizada!");
        encaminharPagina(request, response);
    }

    /* Cancelar: apaga os itens e a doação principal (desfaz o cadastro inteiro) */
    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        if (codDoacao != null && !codDoacao.isEmpty() && !codDoacao.equals("0")) {
            int cod = Integer.parseInt(codDoacao);
            objItensDoacaoDAO.excluirPorDoacao(cod);
            objDoacao.setCodDoacao(cod);
            objDoacaoDAO.excluir(objDoacao);
            request.setAttribute("mensagem", "Doação cancelada!");
        }
        codDoacao = "0";
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        if (codDoacao == null || codDoacao.isEmpty()) {
            codDoacao = "0";
        }
        request.setAttribute("codDoacao", codDoacao);
        request.setAttribute("codCliente", codCliente);
        request.setAttribute("dataDoacao", dataDoacao);
        request.setAttribute("descricao", descricao);
        request.setAttribute("listaCliente", objClienteDAO.buscarTodos());
        request.setAttribute("listaLivro", objLivroDAO.buscarTodos());
        if (!codDoacao.equals("0")) {
            request.setAttribute("doacao", objDoacaoDAO.buscarPorIdComCliente(Integer.parseInt(codDoacao)));
            request.setAttribute("listaItens", objItensDoacaoDAO.buscarPorDoacao(Integer.parseInt(codDoacao)));
        }
        RequestDispatcher dispatcher = request.getRequestDispatcher("/CaixaDoacao.jsp");
        dispatcher.forward(request, response);
    }
}
