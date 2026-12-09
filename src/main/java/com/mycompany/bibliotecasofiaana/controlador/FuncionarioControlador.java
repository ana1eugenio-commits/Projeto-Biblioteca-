package com.mycompany.bibliotecasofiaana.controlador;

import com.mycompany.bibliotecasofiaana.modelo.dao.FuncionarioDAO;
import com.mycompany.bibliotecasofiaana.modelo.entidade.Funcionario;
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

@WebServlet(WebConstante.BASE_PATH + "/FuncionarioControlador")
public class FuncionarioControlador extends HttpServlet {

    String codFuncionario, nomeFuncionario,cpf,dataNascimento, email, telefone, cargo, dataContratacao,salario;
    Funcionario objFuncionario;
    FuncionarioDAO objFuncionarioDAO;

    @Override
    public void init() throws ServletException {
        objFuncionario = new Funcionario();
        objFuncionarioDAO = new FuncionarioDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }

            
            codFuncionario = request.getParameter("codFuncionario");
            nomeFuncionario = request.getParameter("nomeFuncionario");
            cpf = request.getParameter("cpf");
            dataNascimento= request.getParameter("dataNascimento");
            System.out.println("data nascimento: "+dataNascimento);
            email = request.getParameter("email");
            telefone = request.getParameter("telefone");
            cargo = request.getParameter("cargo");
            dataContratacao = request.getParameter("dataContratacao");
            salario = request.getParameter("salario");

            System.out.println("cheguei 1");
            

            switch (opcao) {
                case "cadastrar":
                    System.out.println("cheguei 2");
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
        objFuncionario.setNomeFuncionario(nomeFuncionario);
         System.out.println("cheguei 3");
        objFuncionario.setCpf(cpf);
        System.out.println("cheguei 4");
        objFuncionario.setDataNascimento(Date.valueOf(dataNascimento));
        System.out.println("cheguei 5");
        objFuncionario.setEmail(email);
        System.out.println("cheguei 6");
        objFuncionario.setTelefone(telefone);
         System.out.println("cheguei 7");
        objFuncionario.setCargo(cargo);
        System.out.println("cheguei 8");
        objFuncionario.setDataContratacao(Date.valueOf(dataContratacao));
         System.out.println("cheguei 9");
        objFuncionario.setSalario(Double.valueOf(salario));
       System.out.println("cheguei 10");
        objFuncionarioDAO.salvar(objFuncionario);

        request.setAttribute("mensagem", "Funcionário cadastrado com sucesso!");
        encaminharPagina(request, response);
    }

    
    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarAlterar");
        setAttributes(request);
        request.setAttribute("mensagem", "Edite os dados do funcionário e clique em salvar");
        encaminharPagina(request, response);
    }

   
    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objFuncionario.setCodFuncionario(Integer.parseInt(codFuncionario));
        objFuncionario.setNomeFuncionario(nomeFuncionario);
        objFuncionario.setCpf(cpf);
        objFuncionario.setDataNascimento(Date.valueOf(dataNascimento));
        objFuncionario.setEmail(email);
        objFuncionario.setTelefone(telefone);
        objFuncionario.setCargo(cargo);
        objFuncionario.setDataContratacao(Date.valueOf(dataContratacao));
        objFuncionario.setSalario(Double.parseDouble(salario));
        objFuncionarioDAO.alterar(objFuncionario);

        request.setAttribute("mensagem", "Funcionário alterado com sucesso!");
        encaminharPagina(request, response);
    }

    
    protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarExcluir");
        setAttributes(request);
        request.setAttribute("mensagem", "Tem certeza que deseja excluir este funcionário?");
        encaminharPagina(request, response);
    }

    
    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objFuncionario.setCodFuncionario(Integer.parseInt(codFuncionario));
        objFuncionarioDAO.excluir(objFuncionario);

        request.setAttribute("mensagem", "Funcionário excluído com sucesso!");
        encaminharPagina(request, response);
    }

    
    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "cadastrar");
        request.setAttribute("codFuncionario", "");
        request.setAttribute("nomeFuncionario", "");
        request.setAttribute("cpf", "");
        request.setAttribute("dataNascimento", "");
        request.setAttribute("email", "");
        request.setAttribute("telefone", "");
        request.setAttribute("cargo", "");
        request.setAttribute("dataContratacao", "");
        request.setAttribute("salario", "0");
        encaminharPagina(request, response);
    }

    private void setAttributes(HttpServletRequest request) {
        request.setAttribute("codFuncionario", codFuncionario);
        request.setAttribute("nomeFuncionario", nomeFuncionario);
        request.setAttribute("cpf", cpf);
        request.setAttribute("dataNascimento", dataNascimento);
        request.setAttribute("email", email);
        request.setAttribute("telefone", telefone);
        request.setAttribute("cargo", cargo);
        request.setAttribute("dataContratacao", dataContratacao);
        request.setAttribute("salario", salario);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Funcionario> listaFuncionario = objFuncionarioDAO.buscarTodos();
        request.setAttribute("listaFuncionario", listaFuncionario);

        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroFuncionario.jsp");
        dispatcher.forward(request, response);
    }
}