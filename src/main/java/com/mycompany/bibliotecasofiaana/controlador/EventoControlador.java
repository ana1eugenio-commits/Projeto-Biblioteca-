package com.mycompany.bibliotecasofiaana.controlador;

import com.mycompany.bibliotecasofiaana.modelo.dao.EventoDAO;
import com.mycompany.bibliotecasofiaana.modelo.entidade.Evento;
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
import java.sql.Time;

@WebServlet(WebConstante.BASE_PATH + "/EventoControlador")
public class EventoControlador extends HttpServlet {

    String codEvento, nomeEvento, descricao, dataEvento, horaEvento, capacidade;
    Evento objEvento;
    EventoDAO objEventoDAO;

    @Override
    public void init() throws ServletException {
        objEvento = new Evento();
        objEventoDAO = new EventoDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            
            // Pegando os parâmetros do formulário
            codEvento = request.getParameter("codEvento");
            nomeEvento = request.getParameter("nomeEvento");
            descricao = request.getParameter("descricao");
            dataEvento = request.getParameter("dataEvento");
            horaEvento = request.getParameter("horaEvento");
            capacidade = request.getParameter("capacidade");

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
        objEventoDAO.salvar(objEvento);
        request.setAttribute("mensagem", "Evento cadastrado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarAlterar");
        setAttributes(request);
        request.setAttribute("mensagem", "Edite os dados do evento e clique em salvar");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objEvento.setCodEvento(Integer.parseInt(codEvento));
        popularObjeto();
        objEventoDAO.alterar(objEvento);
        request.setAttribute("mensagem", "Evento alterado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarExcluir");
        setAttributes(request);
        request.setAttribute("mensagem", "Deseja realmente excluir este evento?");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objEvento.setCodEvento(Integer.parseInt(codEvento));
        objEventoDAO.excluir(objEvento);
        request.setAttribute("mensagem", "Evento excluído com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "cadastrar");
        request.setAttribute("codEvento", "0");
        encaminharPagina(request, response);
    }

    private void popularObjeto() {
        objEvento.setNomeEvento(nomeEvento);
        objEvento.setDescricao(descricao);
        
        if (dataEvento != null && !dataEvento.isEmpty()) 
            objEvento.setDataEvento(Date.valueOf(dataEvento));
        
        if (horaEvento != null && !horaEvento.isEmpty()) {
            // Garante o formato HH:mm:ss para o SQL Time
            String horaFormatada = horaEvento.length() == 5 ? horaEvento + ":00" : horaEvento;
            objEvento.setHoraEvento(Time.valueOf(horaFormatada));
        }
            
        if (capacidade != null && !capacidade.isEmpty())
            objEvento.setCapacidade(Integer.parseInt(capacidade));
    }

    private void setAttributes(HttpServletRequest request) {
        request.setAttribute("codEvento", codEvento);
        request.setAttribute("nomeEvento", nomeEvento);
        request.setAttribute("descricao", descricao);
        request.setAttribute("dataEvento", dataEvento);
        request.setAttribute("horaEvento", horaEvento);
        request.setAttribute("capacidade", capacidade);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Evento> listaEvento = objEventoDAO.buscarTodos();
        request.setAttribute("listaEvento", listaEvento);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroEvento.jsp");
        dispatcher.forward(request, response);
    }
}
