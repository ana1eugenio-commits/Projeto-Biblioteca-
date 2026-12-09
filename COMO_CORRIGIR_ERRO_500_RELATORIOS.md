# Como corrigir erro 500 ao gerar relatórios

## 1. Atualize as bibliotecas

1. Abra o projeto pela pasta que contém `pom.xml`.
2. No NetBeans, clique com o botão direito no projeto e selecione **Reload POM**.
3. Aguarde o Maven terminar de baixar as dependências.
4. Execute **Clean and Build**.
5. Faça deploy novamente no GlassFish/Payara.

O projeto inclui `jasperreports-jdt` na mesma versão do JasperReports para que `JasperCompileManager` consiga compilar os layouts em tempo de execução.

## 2. Confira o banco de dados

Abra `src/main/java/com/mycompany/bibliotecasofiaana/modelo/dao/ConnectionFactory.java` e confirme:

- Banco: `bliblioteca_infog_sofiaeana`
- Usuário: `root`
- Senha: `1234`

Ajuste usuário e senha para os valores configurados no MySQL local. Confirme também que o MySQL está iniciado e que o script `sql/banco_biblioteca_atualizado.sql` foi importado.

## 3. Se ainda aparecer erro 500

No NetBeans, abra **Window > Output** e selecione a saída do GlassFish/Payara. Gere novamente um relatório e localize a linha `Erro ao gerar o relatório`. Copie a exceção e todas as linhas seguintes até o último `Caused by:`. A mensagem `Caused by:` identifica a causa concreta.

- `Communications link failure`: MySQL não está ativo ou host/porta incorretos.
- `Access denied for user`: usuário ou senha do MySQL incorretos.
- `Table ... doesn't exist` / `Unknown column`: banco importado não corresponde ao script esperado.
- `JRJdtCompiler` / `ClassNotFoundException`: dependências Jasper não foram recarregadas; confira `jasperreports-jdt` no Maven Dependencies.
- `NoClassDefFoundError` relacionado a POI: dependências Apache POI não foram carregadas.

Não é necessário reinstalar o banco antes de conferir o erro do servidor.
