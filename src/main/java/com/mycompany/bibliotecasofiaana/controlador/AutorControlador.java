/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.bibliotecasofiaana.controlador;

import com.mycompany.bibliotecasofiaana.modelo.dao.AutorDAO;
import com.mycompany.bibliotecasofiaana.modelo.entidade.Autor;
import com.mycompany.bibliotecasofiaana.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.sql.Date; 

@WebServlet(WebConstante.BASE_PATH + "/AutorControlador")
public class AutorControlador extends HttpServlet {

    String codAutor, nomeAutor, dataNascimento, nacionalidade, dataFalecimento;
    Autor objAutor;
    AutorDAO objAutorDAO;

    @Override
    public void init() throws ServletException {
        objAutor = new Autor();
        objAutorDAO = new AutorDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "exibirFormulario";
            }
            
            
            codAutor = request.getParameter("codAutor");
            nomeAutor = request.getParameter("nomeAutor");
            dataNascimento = request.getParameter("dataNascimento");
            nacionalidade = request.getParameter("nacionalidade");
            dataFalecimento = request.getParameter("dataFalecimento");

            switch (opcao) {
                case "exibirFormulario":
                    encaminharPagina(request, response);
                    break;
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
        objAutorDAO.salvar(objAutor);
        request.setAttribute("mensagem", "Autor cadastrado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarAlterar");
        setAttributes(request);
        request.setAttribute("mensagem", "Edite os dados e clique no botão salvar");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objAutor.setCodAutor(Integer.parseInt(codAutor));
        popularObjeto();
        objAutorDAO.alterar(objAutor);
        request.setAttribute("mensagem", "Cadastro do autor alterado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarExcluir");
        setAttributes(request);
        request.setAttribute("mensagem", "Tem certeza que deseja excluir este autor?");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objAutor.setCodAutor(Integer.parseInt(codAutor));
        objAutorDAO.excluir(objAutor);
        request.setAttribute("mensagem", "Autor excluído com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "cadastrar");
        request.setAttribute("codAutor", "0");
        encaminharPagina(request, response);
    }

    private void popularObjeto() {
        objAutor.setNomeAutor(nomeAutor);
        objAutor.setNacionalidade(nacionalidade);
        if (dataNascimento != null && !dataNascimento.isEmpty()) 
            objAutor.setDataNascimento(Date.valueOf(dataNascimento));
        if (dataFalecimento != null && !dataFalecimento.isEmpty()) 
            objAutor.setDataFalecimento(Date.valueOf(dataFalecimento));
    }

    private void setAttributes(HttpServletRequest request) {
        request.setAttribute("codAutor", codAutor);
        request.setAttribute("nomeAutor", nomeAutor);
        request.setAttribute("dataNascimento", dataNascimento);
        request.setAttribute("nacionalidade", nacionalidade);
        request.setAttribute("dataFalecimento", dataFalecimento);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Autor> listaAutor = objAutorDAO.buscarTodos();
        request.setAttribute("listaAutor", listaAutor);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroAutor.jsp");
        dispatcher.forward(request, response);
    }
}