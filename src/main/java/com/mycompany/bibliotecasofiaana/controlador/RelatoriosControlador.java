package com.mycompany.bibliotecasofiaana.controlador;

import com.mycompany.bibliotecasofiaana.relatorios.DefinicaoRelatorio;
import com.mycompany.bibliotecasofiaana.relatorios.RelatorioExcel;
import com.mycompany.bibliotecasofiaana.relatorios.RelatoriosDAO;
import com.mycompany.bibliotecasofiaana.relatorios.ResultadoRelatorio;
import com.mycompany.bibliotecasofiaana.servico.WebConstante;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

/** Página de relatórios e ponto único para executar/exportar os dez relatórios. */
@WebServlet(WebConstante.BASE_PATH + "/RelatoriosControlador")
public class RelatoriosControlador extends HttpServlet {

    private final RelatoriosDAO dao = new RelatoriosDAO();
    private final RelatorioExcel excel = new RelatorioExcel();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String tipo = request.getParameter("tipo");

        if (tipo == null || tipo.trim().isEmpty()) {
            request.setAttribute("relatorios", DefinicaoRelatorio.todos());
            request.getRequestDispatcher("/Relatorios.jsp").forward(request, response);
            return;
        }

        DefinicaoRelatorio definicao = DefinicaoRelatorio.buscar(tipo);
        if (definicao == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Relatório não encontrado.");
            return;
        }

        try {
            Date dataInicio = converterData(request.getParameter("dataInicio"));
            Date dataFim = converterData(request.getParameter("dataFim"));

            if (dataInicio != null && dataFim != null && dataInicio.after(dataFim)) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                        "A data inicial não pode ser posterior à data final.");
                return;
            }
            if (!definicao.isPermitePeriodo() && (dataInicio != null || dataFim != null)) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                        "Este relatório não utiliza filtro por período.");
                return;
            }

            String formato = request.getParameter("formato");
            if (formato == null || !definicao.getFormato().equalsIgnoreCase(formato)) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                        "Formato inválido. Todos os relatórios são exportados em Excel (.xlsx). Use " + definicao.getFormato() + ".");
                return;
            }

            ResultadoRelatorio resultado = dao.executar(definicao, dataInicio, dataFim);
            // Todos os dez relatórios são exportados exclusivamente para Excel (.xlsx).
            excel.gerar(definicao, resultado, response);
        } catch (DateTimeParseException ex) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Data inválida. Informe as datas no formato AAAA-MM-DD.");
        } catch (Exception ex) {
            getServletContext().log("Erro ao gerar o relatório " + tipo, ex);
            if (!response.isCommitted()) {
                response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                        "Não foi possível gerar o relatório. Confira a conexão com o banco de dados e os logs do servidor.");
            }
        }
    }

    private Date converterData(String valor) {
        if (valor == null || valor.trim().isEmpty()) return null;
        return Date.valueOf(LocalDate.parse(valor));
    }
}
