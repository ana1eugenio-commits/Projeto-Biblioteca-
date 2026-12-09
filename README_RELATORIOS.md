# Relatórios funcionais — Biblioteca Sofia Ana

## Visão geral

O projeto contém **10 relatórios, todos exportados exclusivamente em Excel (.xlsx)** com a biblioteca Apache POI. Cada relatório consulta o banco MySQL, organiza os resultados em uma planilha e disponibiliza o download pelo navegador. Não há geração de PDF nem dependência do JasperReports nesta versão.

As planilhas incluem título, identificação da biblioteca, data/hora de geração, cabeçalhos destacados, filtro automático, congelamento das linhas superiores e ajuste de largura das colunas. Datas e valores numéricos são escritos em células Excel, permitindo ordenação, filtros e cálculos.

## Os dez relatórios

1. **Catálogo geral de livros** — código, título, autor, categoria e quantidade em estoque. Ajuda a consultar o acervo.
2. **Livros por categoria** — total de títulos e exemplares em cada categoria. Ajuda a identificar categorias mais representadas e orientar aquisições.
3. **Acervo por autor** — títulos, exemplares e nacionalidade por autor. Ajuda a visualizar a composição do acervo.
4. **Situação do estoque** — classifica as quantidades como normal, estoque baixo, sem exemplares ou estoque negativo. Ajuda a priorizar reposições e corrigir inconsistências.
5. **Empréstimos por situação** — quantidade de empréstimos agrupados pelo status, com filtro opcional de data. Ajuda a acompanhar a circulação do acervo.
6. **Empréstimos em atraso** — cliente, livro, datas, dias de atraso e status. Ajuda a priorizar contatos e devoluções.
7. **Histórico de empréstimos** — retirada, devolução prevista e efetiva, situação e multa. Ajuda a auditar movimentações.
8. **Doações por período** — doador, data, itens detalhados e descrição. Ajuda a acompanhar contribuições ao acervo.
9. **Clientes e atividade de empréstimos** — cadastro resumido e total de empréstimos por cliente. Ajuda a identificar leitores frequentes.
10. **Agenda de eventos** — data, horário, capacidade, descrição e situação. Ajuda a planejar atividades.

## Arquivos principais

- `src/main/java/com/mycompany/bibliotecasofiaana/relatorios/DefinicaoRelatorio.java`: catálogo dos dez relatórios e consultas SQL.
- `ResultadoRelatorio.java`: estrutura tabular que transporta colunas e linhas.
- `RelatoriosDAO.java`: consulta ao MySQL por `PreparedStatement`, com filtros opcionais de período.
- `RelatorioExcel.java`: cria e exporta as planilhas `.xlsx` usando Apache POI.
- `src/main/java/com/mycompany/bibliotecasofiaana/controlador/RelatoriosControlador.java`: recebe o pedido, valida os filtros e chama o exportador Excel.
- `src/main/webapp/Relatorios.jsp`: página com os dez relatórios e os filtros de período.
- `src/main/webapp/menu.jsp`: link **RELATÓRIOS** no menu da aplicação.

## Configuração e execução

1. Extraia o ZIP e abra a pasta que contém o `pom.xml` como projeto Maven no NetBeans.
2. Aguarde o Maven baixar as dependências. O projeto usa Apache POI `5.3.0` (`poi-ooxml`) para criar arquivos Excel e MySQL Connector/J `8.2.0` para acessar o banco.
3. Importe `sql/banco_biblioteca_atualizado.sql` no MySQL. O banco criado pelo script chama-se `bliblioteca_infog_sofiaeana` (com essa grafia).
4. Confira usuário e senha em `src/main/java/com/mycompany/bibliotecasofiaana/modelo/dao/ConnectionFactory.java`. O ZIP está configurado com usuário `root` e senha `1234`; ajuste para a sua instalação.
5. Clique com o botão direito no projeto e selecione **Reload POM**. Depois execute **Clean and Build**.
6. Execute a aplicação em um servidor compatível com Jakarta EE 10, faça login e abra **RELATÓRIOS** no menu.
7. Clique em **Baixar Excel (.xlsx)** no relatório desejado. Os arquivos são baixados diretamente pelo navegador.

### Filtros de período

Nos relatórios que exibem os campos de data, as datas são opcionais. É possível informar somente a data inicial, somente a final ou as duas. A data inicial não pode ser posterior à final. Os valores são enviados ao MySQL por `PreparedStatement`.

## Validação e cuidados com os dados

- As dez consultas são fixas no catálogo; o navegador não envia nomes de tabelas, colunas ou trechos SQL.
- Os filtros de data usam parâmetros preparados.
- O controlador valida o formato das datas e a ordem do intervalo.
- Quando a consulta não retorna linhas, a planilha informa que não há registros para os filtros.
- O relatório de estoque destaca quantidades negativas em vez de ocultá-las.
- Os relatórios de empréstimos usam `emprestimo.livro_codLivro`, campo presente no banco fornecido.
- O relatório de doações apresenta “Itens não detalhados” quando não existem registros na tabela `itensdoacoes` para aquela doação.

### Inconsistências identificadas no banco de exemplo

O SQL enviado contém dados provisórios que devem ser revisados antes de uma apresentação com dados reais: há livro com estoque `-2`, datas previstas de devolução anteriores à retirada, registros marcados como atrasados mesmo com data de devolução preenchida, cadastros duplicados e campos com valores de teste. Os relatórios exibem os dados armazenados; eles não alteram o banco.

## Testes recomendados

1. Gere o catálogo e compare os títulos com a tabela `livro`.
2. Gere a situação do estoque e confira o registro com estoque negativo.
3. Gere empréstimos por situação sem datas e depois com um intervalo de datas.
4. Gere empréstimos em atraso e teste os filtros automáticos da planilha.
5. Gere doações por período e verifique as doações sem itens detalhados.
6. Informe uma data inicial posterior à final e confirme que o sistema rejeita o intervalo.

## Dependências

- Apache POI `5.3.0` — `org.apache.poi:poi-ooxml`.
- MySQL Connector/J `8.2.0` — `com.mysql:mysql-connector-j`.
- Jakarta EE API `10.0.0` — fornecida pelo servidor de aplicação.

Nesta versão, JasperReports foi removido do `pom.xml` e dos códigos de geração. Todos os dez relatórios utilizam o mesmo caminho de exportação Excel para evitar diferenças de formato.
