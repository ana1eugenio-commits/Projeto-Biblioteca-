# Correção do JasperReports no NetBeans

O projeto foi ajustado para usar a classe de fonte de dados no pacote correto:

```java
import net.sf.jasperreports.engine.data.JRMapCollectionDataSource;
```

O pacote `net.sf.jasperreports.engine` não é o pacote dessa classe. As classes `JasperCompileManager`, `JasperFillManager`, `JasperPrint` e `JasperReport` continuam no pacote `net.sf.jasperreports.engine`.

## Atualizar as bibliotecas no NetBeans

1. Abra o projeto pela pasta que contém o arquivo `pom.xml`.
2. Clique com o botão direito no projeto e escolha **Reload POM** / **Recarregar projeto** (o nome pode variar conforme a versão do NetBeans).
3. Expanda **Dependencies** e confira se aparecem `jasperreports`, `jasperreports-pdf` e `poi-ooxml`.
4. Clique com o botão direito no projeto e escolha **Clean and Build**.
5. Se as dependências ainda aparecerem com erro, confira a conexão com a internet e abra a janela **Output** para ver a mensagem Maven completa. Depois tente **Reload POM** novamente.

## Dependências declaradas no pom.xml

- JasperReports Library `7.1.1`.
- Módulo de exportação PDF `jasperreports-pdf` `7.1.1`.
- Apache POI `5.3.0`.
- MySQL Connector/J `8.2.0` (mesma versão do JAR fornecido com os arquivos do trabalho).
- Jakarta EE API `10.0.0` (fornecida pelo servidor de aplicação).

Não importe JARs de outra versão do JasperReports manualmente para o mesmo projeto Maven. Isso pode misturar versões e causar erros de compilação ou execução.

## Importante

O código foi corrigido e o arquivo ZIP foi verificado quanto à integridade e à estrutura do Maven. A compilação final precisa ser executada no NetBeans com as dependências Maven disponíveis e com um servidor compatível com Jakarta EE 10; este ambiente de edição não possui Maven nem acesso à rede para baixar as bibliotecas e executar o build completo.
