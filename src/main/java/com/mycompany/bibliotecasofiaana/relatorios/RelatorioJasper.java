package com.mycompany.bibliotecasofiaana.relatorios;

import jakarta.servlet.http.HttpServletResponse;
import java.awt.Color;
import java.io.IOException;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.data.JRMapCollectionDataSource;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.design.JRDesignBand;
import net.sf.jasperreports.engine.design.JRDesignExpression;
import net.sf.jasperreports.engine.design.JRDesignField;
import net.sf.jasperreports.engine.design.JRDesignStaticText;
import net.sf.jasperreports.engine.design.JRDesignTextField;
import net.sf.jasperreports.engine.design.JRDesignSection;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.type.HorizontalTextAlignEnum;
import net.sf.jasperreports.engine.type.ModeEnum;
import net.sf.jasperreports.engine.type.WhenNoDataTypeEnum;

/**
 * Gera os relatórios 1 a 5 com JasperReports. O layout é criado pela API de
 * design do JasperReports e compilado em tempo de execução, sem depender de
 * arquivos .jasper serializados de outra versão.
 */
public class RelatorioJasper {

    private static final Color VERDE = new Color(46, 98, 78);
    private static final Color CINZA = new Color(90, 98, 95);
    private static final int LARGURA_PAGINA = 842;
    private static final int LARGURA_CONTEUDO = 782;

    public void gerarPdf(DefinicaoRelatorio definicao, ResultadoRelatorio resultado,
            HttpServletResponse response) throws JRException, IOException {
        JasperDesign desenho = criarDesenho(definicao, resultado);
        JasperReport relatorioCompilado = JasperCompileManager.compileReport(desenho);
        JRMapCollectionDataSource fonte = new JRMapCollectionDataSource(criarRegistros(resultado));
        JasperPrint impressao = JasperFillManager.fillReport(relatorioCompilado,
                java.util.Collections.<String, Object>emptyMap(), fonte);
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=\"" + definicao.getId() + ".pdf\"");
        response.setHeader("Cache-Control", "no-store");
        JasperExportManager.exportReportToPdfStream(impressao, response.getOutputStream());
        response.getOutputStream().flush();
    }

    private JasperDesign criarDesenho(DefinicaoRelatorio definicao, ResultadoRelatorio resultado)
            throws JRException {
        JasperDesign desenho = new JasperDesign();
        desenho.setName("relatorioBiblioteca");
        desenho.setPageWidth(LARGURA_PAGINA);
        desenho.setPageHeight(595);
        desenho.setColumnWidth(LARGURA_CONTEUDO);
        desenho.setLeftMargin(30);
        desenho.setRightMargin(30);
        desenho.setTopMargin(25);
        desenho.setBottomMargin(25);
        desenho.setWhenNoDataType(WhenNoDataTypeEnum.ALL_SECTIONS_NO_DETAIL);

        int quantidadeColunas = Math.max(1, resultado.getColunas().size());
        int[] larguras = calcularLarguras(resultado.getColunas());

        for (int i = 0; i < quantidadeColunas; i++) {
            JRDesignField campo = new JRDesignField();
            campo.setName("c" + i);
            campo.setValueClass(String.class);
            desenho.addField(campo);
        }

        JRDesignBand titulo = new JRDesignBand();
        titulo.setHeight(62);
        titulo.addElement(textoEstatico(0, 2, LARGURA_CONTEUDO, 29,
                definicao.getTitulo(), VERDE, Color.WHITE, 17f, true,
                HorizontalTextAlignEnum.LEFT));
        titulo.addElement(textoEstatico(0, 34, LARGURA_CONTEUDO, 18,
                "Biblioteca Sofia Ana  |  Gerado em "
                + new SimpleDateFormat("dd/MM/yyyy HH:mm").format(new Date()),
                Color.WHITE, CINZA, 9f, false, HorizontalTextAlignEnum.LEFT));
        desenho.setTitle(titulo);

        JRDesignBand cabecalho = new JRDesignBand();
        cabecalho.setHeight(28);
        int x = 0;
        for (int i = 0; i < quantidadeColunas; i++) {
            cabecalho.addElement(textoEstatico(x, 0, larguras[i], 27,
                    resultado.getColunas().get(i), VERDE, Color.WHITE, 8.5f, true,
                    HorizontalTextAlignEnum.CENTER));
            x += larguras[i];
        }
        desenho.setColumnHeader(cabecalho);

        JRDesignBand detalhe = new JRDesignBand();
        detalhe.setHeight(25);
        x = 0;
        for (int i = 0; i < quantidadeColunas; i++) {
            JRDesignTextField campo = new JRDesignTextField();
            campo.setX(x);
            campo.setY(0);
            campo.setWidth(larguras[i]);
            campo.setHeight(24);
            campo.setFontName("SansSerif");
            campo.setFontSize(8f);
            campo.setForecolor(new Color(45, 50, 48));
            campo.setBlankWhenNull(true);
            campo.setExpression(new JRDesignExpression("$F{c" + i + "}"));
            detalhe.addElement(campo);
            x += larguras[i];
        }
        ((JRDesignSection) desenho.getDetailSection()).addBand(detalhe);

        JRDesignBand rodape = new JRDesignBand();
        rodape.setHeight(20);
        JRDesignTextField pagina = new JRDesignTextField();
        pagina.setX(0);
        pagina.setY(1);
        pagina.setWidth(LARGURA_CONTEUDO);
        pagina.setHeight(16);
        pagina.setFontName("SansSerif");
        pagina.setFontSize(8f);
        pagina.setForecolor(CINZA);
        pagina.setHorizontalTextAlign(HorizontalTextAlignEnum.RIGHT);
        pagina.setExpression(new JRDesignExpression("\"Página \" + $V{PAGE_NUMBER}"));
        rodape.addElement(pagina);
        desenho.setPageFooter(rodape);

        return desenho;
    }

    private JRDesignStaticText textoEstatico(int x, int y, int largura, int altura,
            String texto, Color fundo, Color frente, float tamanho, boolean negrito,
            HorizontalTextAlignEnum alinhamento) {
        JRDesignStaticText elemento = new JRDesignStaticText();
        elemento.setX(x);
        elemento.setY(y);
        elemento.setWidth(largura);
        elemento.setHeight(altura);
        elemento.setText(texto == null ? "" : texto);
        elemento.setMode(ModeEnum.OPAQUE);
        elemento.setBackcolor(fundo);
        elemento.setForecolor(frente);
        elemento.setFontName("SansSerif");
        elemento.setFontSize(tamanho);
        elemento.setBold(negrito);
        elemento.setHorizontalTextAlign(alinhamento);
        return elemento;
    }

    private int[] calcularLarguras(List<String> cabecalhos) {
        int quantidade = Math.max(1, cabecalhos.size());
        int[] larguras = new int[quantidade];
        int[] pesos = new int[quantidade];
        int somaPesos = 0;
        for (int i = 0; i < quantidade; i++) {
            String rotulo = cabecalhos.get(i) == null ? "" : cabecalhos.get(i);
            pesos[i] = Math.max(1, Math.min(4, (rotulo.length() + 11) / 12));
            somaPesos += pesos[i];
        }
        int distribuidos = 0;
        for (int i = 0; i < quantidade; i++) {
            larguras[i] = (LARGURA_CONTEUDO * pesos[i]) / somaPesos;
            distribuidos += larguras[i];
        }
        larguras[quantidade - 1] += LARGURA_CONTEUDO - distribuidos;
        return larguras;
    }

    private List<Map<String, ?>> criarRegistros(ResultadoRelatorio resultado) {
        List<Map<String, ?>> registros = new ArrayList<>();
        if (resultado.getLinhas().isEmpty()) {
            Map<String, Object> vazio = new HashMap<>();
            for (int i = 0; i < resultado.getColunas().size(); i++) {
                vazio.put("c" + i, i == 0 ? "Nenhum registro encontrado para os filtros informados." : "");
            }
            registros.add(vazio);
            return registros;
        }

        for (List<Object> linha : resultado.getLinhas()) {
            Map<String, Object> registro = new HashMap<>();
            for (int i = 0; i < resultado.getColunas().size(); i++) {
                Object valor = i < linha.size() ? linha.get(i) : null;
                registro.put("c" + i, formatar(valor));
            }
            registros.add(registro);
        }
        return registros;
    }

    private String formatar(Object valor) {
        if (valor == null) return "";
        if (valor instanceof java.sql.Date) {
            return new SimpleDateFormat("dd/MM/yyyy").format((java.sql.Date) valor);
        }
        if (valor instanceof java.sql.Time) {
            return valor.toString();
        }
        if (valor instanceof java.sql.Timestamp) {
            return new SimpleDateFormat("dd/MM/yyyy HH:mm").format((java.sql.Timestamp) valor);
        }
        if (valor instanceof java.math.BigDecimal) {
            return NumberFormat.getNumberInstance(new Locale("pt", "BR"))
                    .format(((java.math.BigDecimal) valor).doubleValue());
        }
        return String.valueOf(valor);
    }
}
