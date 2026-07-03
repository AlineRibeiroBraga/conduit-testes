# Relatório Resumido de Técnicas de Teste

Inicialmente, foram realizados **testes estruturais**, com a execução e análise dos testes unitários e de integração já disponíveis no projeto.
Após a validação de que estavam funcionando corretamente, foi analisada a cobertura de linhas e ramos, permitindo a inclusão de cenários ainda não contemplados.

Os testes adicionados foram:

- `UserRestControllerTest.when_put_user_expect_status_ok_when_with_all_data_request`
- `ArticleTest.when_article_has_not_same_author_should_throw_exception`
- `ArticleTest.when_not_article_user_try_remove_comment_should_throw_exception`
- `UserTest.when_not_user_owner_try_changing_update_article`

Também foram criados três testes automatizados de ponta a ponta com **Playwright**, contemplando os seguintes fluxos: cadastro de usuário,
autenticação de usuário e criação de artigo.

- `realworld-springboot-java\src\test\java\io\github\raeperd\realworld\playright`

Em seguida, foram conduzidos **testes funcionais exploratórios**. No *Tour dos Pontos de Referência*, foram avaliados
os fluxos de cadastro, login, publicação de artigo, criação de comentário e edição de comentário. Durante esse processo,
foi identificado um defeito: ao selecionar a opção de edição de comentário, a aplicação recarregava a página e não permitia a alteração do conteúdo.

Para validar a funcionalidade **Meu Feed**, foi criado um segundo usuário, que passou a seguir o primeiro perfil. Dessa forma,
foi possível confirmar o carregamento de conteúdo no feed.

Por fim, foi aplicado o *Tour do Viajante Arrogante*, com entradas inválidas e tentativas de autenticação com usuário inexistente.
Esse procedimento permitiu identificar uma inconsistência de interface: em determinados campos, a mensagem de validação
apresentada não correspondia adequadamente ao campo com erro.

![img.png](img.png)
