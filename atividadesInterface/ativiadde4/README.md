
Nível 4: Interfaces Funcionais e Expressões Lambda

Objetivo: Usar a anotação @FunctionalInterface e aplicar interfaces junto com listas e Stream / forEach.
Enunciado:
Você tem uma lista de produtos e precisa aplicar regras de negócio dinâmicas.
1. Crie uma classe Produto com nome (String) e preco (double).
2. Crie uma interface funcional:java
@FunctionalInterface
public interface RegraDesconto {
    double aplicar(Produto p);
}
Use code with caution.
3. No Main, crie uma lista com pelo menos 4 produtos de preços variados.
4. Crie um método estático no Main: public static void exibirComDesconto(List<Produto> produtos, RegraDesconto regra).
5. Chame esse método duas vezes usando expressões lambda (sem criar classes separadas):
	• Chamada 1: Aplicar 15% de desconto em todos os produtos.
	• Chamada 2: Aplicar 20% de desconto apenas se o produto custar mais de R$ 500,00 (caso contrário, manter o preço original).
