package com.mycompany.bibliotecasofiaana.relatorios;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.List;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/** Exportação de planilhas .xlsx usando Apache POI (abordagem 3 do roteiro). */
public class RelatorioExcel {

    public void gerar(DefinicaoRelatorio definicao, ResultadoRelatorio resultado,
            HttpServletResponse response) throws IOException {
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet planilha = workbook.createSheet("Relatório");
            planilha.setDisplayGridlines(false);

            CellStyle estiloTitulo = workbook.createCellStyle();
            Font fonteTitulo = workbook.createFont();
            fonteTitulo.setBold(true);
            fonteTitulo.setFontHeightInPoints((short) 16);
            fonteTitulo.setColor(IndexedColors.WHITE.getIndex());
            estiloTitulo.setFont(fonteTitulo);
            estiloTitulo.setFillForegroundColor(IndexedColors.DARK_GREEN.getIndex());
            estiloTitulo.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            estiloTitulo.setAlignment(HorizontalAlignment.LEFT);

            CellStyle estiloSubtitulo = workbook.createCellStyle();
            Font fonteSubtitulo = workbook.createFont();
            fonteSubtitulo.setItalic(true);
            fonteSubtitulo.setColor(IndexedColors.GREY_50_PERCENT.getIndex());
            estiloSubtitulo.setFont(fonteSubtitulo);

            CellStyle estiloCabecalho = workbook.createCellStyle();
            Font fonteCabecalho = workbook.createFont();
            fonteCabecalho.setBold(true);
            fonteCabecalho.setColor(IndexedColors.WHITE.getIndex());
            estiloCabecalho.setFont(fonteCabecalho);
            estiloCabecalho.setFillForegroundColor(IndexedColors.DARK_GREEN.getIndex());
            estiloCabecalho.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            estiloCabecalho.setAlignment(HorizontalAlignment.CENTER);
            estiloCabecalho.setBorderBottom(BorderStyle.THIN);

            CellStyle estiloData = workbook.createCellStyle();
            estiloData.setDataFormat(workbook.getCreationHelper().createDataFormat().getFormat("dd/mm/yyyy"));

            CellStyle estiloMoeda = workbook.createCellStyle();
            estiloMoeda.setDataFormat(workbook.getCreationHelper().createDataFormat().getFormat("R$ #,##0.00"));

            int quantidadeColunas = Math.max(1, resultado.getColunas().size());
            Row titulo = planilha.createRow(0);
            titulo.setHeightInPoints(28);
            Cell celulaTitulo = titulo.createCell(0);
            celulaTitulo.setCellValue(definicao.getTitulo());
            celulaTitulo.setCellStyle(estiloTitulo);
            if (quantidadeColunas > 1) {
                planilha.addMergedRegion(new CellRangeAddress(0, 0, 0, quantidadeColunas - 1));
            }

            Row subtitulo = planilha.createRow(1);
            Cell celulaSubtitulo = subtitulo.createCell(0);
            celulaSubtitulo.setCellValue("Biblioteca Sofia Ana | Gerado em "
                    + new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm").format(new java.util.Date()));
            celulaSubtitulo.setCellStyle(estiloSubtitulo);
            if (quantidadeColunas > 1) {
                planilha.addMergedRegion(new CellRangeAddress(1, 1, 0, quantidadeColunas - 1));
            }

            Row cabecalho = planilha.createRow(3);
            for (int coluna = 0; coluna < quantidadeColunas; coluna++) {
                Cell celula = cabecalho.createCell(coluna);
                String nome = coluna < resultado.getColunas().size()
                        ? resultado.getColunas().get(coluna) : "Coluna " + (coluna + 1);
                celula.setCellValue(nome);
                celula.setCellStyle(estiloCabecalho);
            }

            int numeroLinha = 4;
            List<List<Object>> linhas = resultado.getLinhas();
            if (linhas.isEmpty()) {
                Row linhaVazia = planilha.createRow(numeroLinha);
                linhaVazia.createCell(0).setCellValue("Nenhum registro encontrado para os filtros informados.");
            } else {
                for (List<Object> dados : linhas) {
                    Row linha = planilha.createRow(numeroLinha++);
                    for (int coluna = 0; coluna < quantidadeColunas; coluna++) {
                        Object valor = coluna < dados.size() ? dados.get(coluna) : null;
                        Cell celula = linha.createCell(coluna);
                        preencherCelula(celula, valor, estiloData, estiloMoeda);
                    }
                }
            }

            int ultimaLinha = Math.max(3, numeroLinha - 1);
            planilha.setAutoFilter(new CellRangeAddress(3, ultimaLinha, 0, quantidadeColunas - 1));
            planilha.createFreezePane(0, 4);

            for (int coluna = 0; coluna < quantidadeColunas; coluna++) {
                planilha.autoSizeColumn(coluna);
                int largura = planilha.getColumnWidth(coluna);
                planilha.setColumnWidth(coluna, Math.min(Math.max(largura + 700, 3000), 14000));
            }

            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setHeader("Content-Disposition", "attachment; filename=\"" + definicao.getId() + ".xlsx\"");
            response.setHeader("Cache-Control", "no-store");
            workbook.write(response.getOutputStream());
            response.getOutputStream().flush();
        }
    }

    private void preencherCelula(Cell celula, Object valor, CellStyle estiloData,
            CellStyle estiloMoeda) {
        if (valor == null) {
            celula.setBlank();
        } else if (valor instanceof Date || valor instanceof Timestamp) {
            celula.setCellValue((java.util.Date) valor);
            celula.setCellStyle(estiloData);
        } else if (valor instanceof Time) {
            celula.setCellValue(valor.toString());
        } else if (valor instanceof BigDecimal) {
            celula.setCellValue(((BigDecimal) valor).doubleValue());
            celula.setCellStyle(estiloMoeda);
        } else if (valor instanceof Number) {
            celula.setCellValue(((Number) valor).doubleValue());
        } else if (valor instanceof Boolean) {
            celula.setCellValue((Boolean) valor);
        } else {
            celula.setCellValue(String.valueOf(valor));
        }
    }
}
