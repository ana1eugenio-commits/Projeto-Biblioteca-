# Autenticação e recuperação de senha

1. Rode `sql/usuario_e_recuperacao.sql` no MySQL/MariaDB (cria `usuario` e `token_recuperacao`).
2. Em `servico/EmailServico.java`, coloque seu e-mail e a "senha de app" do Gmail.
   (Se o e-mail não sair, o link aparece no Output do GlassFish para teste.)
3. Clean and Build e rode o projeto.

Fluxo:
- Cadastro: CadastrarUsuario.jsp -> LoginControlador (senha vira hash BCrypt) -> tabela usuario.
- Login: login.jsp -> BCrypt.checkpw -> sessão recebe "user".
- AuthFilter: páginas protegidas sem "user" na sessão -> redireciona para login.jsp.
- Logout: menu "Logout" -> session.invalidate().
- Esqueci minha senha: EsqueciSenha.jsp -> RecuperarSenhaControlador gera token (30 min) e envia link
  -> RedefinirSenha.jsp -> novo hash BCrypt -> token marcado como usado (não reutilizável).
