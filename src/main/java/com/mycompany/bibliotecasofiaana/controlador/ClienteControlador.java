package com.mycompany.bibliotecasofiaana.controlador;

import com.mycompany.bibliotecasofiaana.modelo.dao.ClienteDAO;
import com.mycompany.bibliotecasofiaana.modelo.entidade.Cliente;
import com.mycompany.bibliotecasofiaana.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/ClienteControlador")
public class ClienteControlador extends HttpServlet {

    String codCliente, nomeCliente, cpf, email, telefone, endereco, cidade, estado;
    Cliente objCliente;
    ClienteDAO objClienteDAO;

    @Override
    public void init() throws ServletException {
        objCliente = new Cliente();
        objClienteDAO = new ClienteDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            
            codCliente = request.getParameter("codCliente");
            nomeCliente = request.getParameter("nomeCliente");
            cpf = request.getParameter("cpf");
            email = request.getParameter("email");
            telefone = request.getParameter("telefone");
            endereco = request.getParameter("endereco");
            cidade = request.getParameter("cidade");
            estado = request.getParameter("estado");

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
        objClienteDAO.salvar(objCliente);
        request.setAttribute("mensagem", "Cliente cadastrado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarAlterar");
        setAttributes(request);
        request.setAttribute("mensagem", "Edite os dados do cliente e clique em salvar");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objCliente.setCodCliente(Integer.parseInt(codCliente));
        popularObjeto();
        objClienteDAO.alterar(objCliente);
        request.setAttribute("mensagem", "Cliente alterado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarExcluir");
        setAttributes(request);
        request.setAttribute("mensagem", "Tem certeza que deseja excluir este cliente?");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objCliente.setCodCliente(Integer.parseInt(codCliente));
        objClienteDAO.excluir(objCliente);
        request.setAttribute("mensagem", "Cliente excluído com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "cadastrar");
        request.setAttribute("codCliente", "0");
        encaminharPagina(request, response);
    }

    private void popularObjeto() {
        objCliente.setNomeCliente(nomeCliente);
        objCliente.setCpf(cpf);
        objCliente.setEmail(email);
        objCliente.setTelefone(telefone);
        objCliente.setEndereco(endereco);
        objCliente.setCidade(cidade);
        objCliente.setEstado(estado);
    }

    private void setAttributes(HttpServletRequest request) {
        request.setAttribute("codCliente", codCliente);
        request.setAttribute("nomeCliente", nomeCliente);
        request.setAttribute("cpf", cpf);
        request.setAttribute("email", email);
        request.setAttribute("telefone", telefone);
        request.setAttribute("endereco", endereco);
        request.setAttribute("cidade", cidade);
        request.setAttribute("estado", estado);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Cliente> listaCliente = objClienteDAO.buscarTodos();
        request.setAttribute("listaCliente", listaCliente);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroCliente.jsp");
        dispatcher.forward(request, response);
    }
}
