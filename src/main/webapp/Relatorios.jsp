<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Relatórios | Biblioteca Sofia Ana</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    <style>
        .relatorios-intro { background: #fff0f5; border: 1px solid #f2d8e0; border-radius: 14px; padding: 1.25rem; margin-bottom: 1.5rem; }
        .relatorio-card { height: 100%; border: 1px solid #eadde1; border-radius: 12px; background: #fff; box-shadow: 0 4px 12px rgba(40,50,45,.05); }
        .relatorio-card h2 { color: #2e7d32; font-size: 1.08rem; font-weight: 700; }
        .relatorio-card p { color: #5c625e; min-height: 58px; }
        .relatorio-tecnologia { display: inline-block; border-radius: 20px; padding: .25rem .65rem; background: #e8f5e9; color: #2e6b38; font-size: .78rem; font-weight: 600; }
        .relatorio-finalidade { font-size: .88rem; color: #444; }
        .btn-relatorio { background: #2e7d32; color: white; border: 0; border-radius: 7px; padding: .55rem .9rem; font-weight: 600; }
        .btn-relatorio:hover { background: #1b5e20; color: white; }
        .filtros-relatorio { border-top: 1px solid #eee; padding-top: .85rem; margin-top: .85rem; }
        .filtros-relatorio label { font-size: .8rem; font-weight: 600; color: #555; }
    </style>
</head>
<body>
    <jsp:include page="/menu.jsp" />

    <main class="container container-cadastro pb-5">
        <h1 class="titulo-pagina">Relatórios da Biblioteca</h1>
        <section class="relatorios-intro">
            <h2 class="h5 mb-2">Informações organizadas para apoiar decisões</h2>
            <p class="mb-0">Escolha um relatório para consultar o acervo, acompanhar empréstimos, verificar doações, conhecer a atividade dos clientes ou planejar eventos. Os relatórios 1 a 5 são gerados em PDF com JasperReports; os relatórios 6 a 10 são exportados para Excel com Apache POI.</p>
        </section>

        <div class="row g-3">
            <c:forEach var="relatorio" items="${relatorios}">
                <div class="col-12 col-md-6 col-xl-4">
                    <article class="relatorio-card p-3 d-flex flex-column">
                        <div class="mb-2"><span class="relatorio-tecnologia">${relatorio.nomeTecnologia}</span></div>
                        <h2>${relatorio.titulo}</h2>
                        <p>${relatorio.descricao}</p>
                        <div class="relatorio-finalidade mb-2"><strong>Utilidade:</strong> ${relatorio.finalidade}</div>
                        <form class="filtros-relatorio mt-auto" method="get"
                              action="${pageContext.request.contextPath}${URL_BASE}/RelatoriosControlador">
                            <input type="hidden" name="tipo" value="${relatorio.id}">
                            <input type="hidden" name="formato" value="${relatorio.formato}">
                            <c:if test="${relatorio.permitePeriodo}">
                                <div class="row g-2 mb-3">
                                    <div class="col-6">
                                        <label for="inicio-${relatorio.id}">Data inicial</label>
                                        <input class="form-control form-control-sm" type="date" id="inicio-${relatorio.id}" name="dataInicio">
                                    </div>
                                    <div class="col-6">
                                        <label for="fim-${relatorio.id}">Data final</label>
                                        <input class="form-control form-control-sm" type="date" id="fim-${relatorio.id}" name="dataFim">
                                    </div>
                                </div>
                            </c:if>
                            <button class="btn-relatorio w-100" type="submit">
                                Gerar ${relatorio.formato == 'pdf' ? 'PDF' : 'Excel'}
                            </button>
                        </form>
                    </article>
                </div>
            </c:forEach>
        </div>
    </main>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
