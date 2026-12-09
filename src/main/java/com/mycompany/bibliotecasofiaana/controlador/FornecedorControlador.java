package com.mycompany.bibliotecasofiaana.controlador;

import com.mycompany.bibliotecasofiaana.modelo.dao.FornecedorDAO;
import com.mycompany.bibliotecasofiaana.modelo.entidade.Fornecedor;
import com.mycompany.bibliotecasofiaana.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/FornecedorControlador")
public class FornecedorControlador extends HttpServlet {

    String codFornecedor, nomeFornecedor,cnpj,cpf,email,telefone,endereco,cidade,estado;
    Fornecedor objFornecedor;
    FornecedorDAO objFornecedorDAO;

    @Override
    public void init() throws ServletException {
        objFornecedor = new Fornecedor();
        objFornecedorDAO = new FornecedorDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) opcao = "cadastrar";

            codFornecedor = request.getParameter("codFornecedor");
            nomeFornecedor = request.getParameter("nomeFornecedor");
            cnpj = request.getParameter("cnpj");
            cpf = request.getParameter("cpf");
            email = request.getParameter("email");
            telefone = request.getParameter("telefone");
            endereco = request.getParameter("endereco");
            cidade = request.getParameter("cidade");
            estado = request.getParameter("estado");

            switch (opcao) {
                case "cadastrar": cadastrar(request,response); break;
                case "confirmarAlterar": confirmarAlterar(request,response); break;
                case "executarAlterar": executarAlterar(request,response); break;
                case "confirmarExcluir": confirmarExcluir(request,response); break;
                case "executarExcluir": executarExcluir(request,response); break;
                case "cancelar": cancelar(request,response); break;
            }
        } catch (Exception ex) {
            response.getWriter().println("Erro: " + ex.getMessage());
        }
    }

    protected void cadastrar(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        objFornecedor.setNomeFornecedor(nomeFornecedor);
        objFornecedor.setCnpj(cnpj);
        objFornecedor.setCpf(cpf);
        objFornecedor.setEmail(email);
        objFornecedor.setTelefone(telefone);
        objFornecedor.setEndereco(endereco);
        objFornecedor.setCidade(cidade);
        objFornecedor.setEstado(estado);
        objFornecedorDAO.salvar(objFornecedor);
        
        req.setAttribute("mensagem","Fornecedor cadastrado com sucesso!");
        encaminharPagina(req,res);
    }

    protected void executarAlterar(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        objFornecedor.setCodFornecedor(Integer.parseInt(codFornecedor));
        objFornecedor.setNomeFornecedor(nomeFornecedor);
        objFornecedor.setCnpj(cnpj);
        objFornecedor.setCpf(cpf);
        objFornecedor.setEmail(email);
        objFornecedor.setTelefone(telefone);
        objFornecedor.setEndereco(endereco);
        objFornecedor.setCidade(cidade);
        objFornecedor.setEstado(estado);
        objFornecedorDAO.alterar(objFornecedor);
        req.setAttribute("mensagem","Fornecedor alterado com sucesso!");
        encaminharPagina(req,res);
    }

    protected void executarExcluir(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        objFornecedor.setCodFornecedor(Integer.parseInt(codFornecedor));
        objFornecedor.setNomeFornecedor(nomeFornecedor);
        objFornecedor.setCnpj(cnpj);
        objFornecedor.setCpf(cpf);
        objFornecedor.setEmail(email);
        objFornecedor.setTelefone(telefone);
        objFornecedor.setEndereco(endereco);
        objFornecedor.setCidade(cidade);
        objFornecedor.setEstado(estado);
        objFornecedorDAO.excluir(objFornecedor);
        req.setAttribute("mensagem","Fornecedor excluído com sucesso!");
        encaminharPagina(req,res);
    }

    protected void confirmarAlterar(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        req.setAttribute("opcao","executarAlterar");
        setAttributes(req);
        encaminharPagina(req,res);
    }

    protected void confirmarExcluir(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        req.setAttribute("opcao","executarExcluir");
        setAttributes(req);
        encaminharPagina(req,res);
    }

    protected void cancelar(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        req.setAttribute("opcao","cadastrar");
        req.setAttribute("codFornecedor","0");
        req.setAttribute("nomeFornecedor","");
        req.setAttribute("cnpj","");
        req.setAttribute("cpf","");
        req.setAttribute("email","");
        req.setAttribute("telefone","");
        req.setAttribute("endereco","");
        req.setAttribute("cidade","");
        req.setAttribute("estado","");
        encaminharPagina(req,res);
    }

    private void setAttributes(HttpServletRequest req){
        req.setAttribute("codFornecedor",codFornecedor);
        req.setAttribute("nomeFornecedor",nomeFornecedor);
        req.setAttribute("cnpj",cnpj);
        req.setAttribute("cpf",cpf);
        req.setAttribute("email",email);
        req.setAttribute("telefone",telefone);
        req.setAttribute("endereco",endereco);
        req.setAttribute("cidade",cidade);
        req.setAttribute("estado",estado);
    }

    protected void encaminharPagina(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        List<Fornecedor> lista = objFornecedorDAO.buscarTodos();
        req.setAttribute("listaFornecedor", lista);
        RequestDispatcher dispatcher = req.getRequestDispatcher("/CadastroFornecedor.jsp");
        dispatcher.forward(req, res);
    }
}