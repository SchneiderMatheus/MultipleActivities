1. Filtragem e Transformação (filter e map):
Gere uma nova lista (List<String>) contendo apenas os nomes em letras maiúsculas dos produtos da categoria "Eletrônicos" que custam mais de R$ 500,00.
2. Agregação Numérica (mapToDouble e sum):
Calcule o valor total da soma de todos os produtos da categoria "Livros".
3. Agrupamento (Collectors.groupingBy):
Crie um Map<String, List<Produto>> que agrupe todos os produtos por sua categoria.
4. Busca Segura (Optional):
Encontre o produto mais caro de toda a lista usando max(Comparator.comparing(...)) e imprima o nome dele. Caso a lista esteja vazia, exiba "Nenhum produto encontrado".
5. Desafio Extra (Desconto Funcional):
Use uma interface funcional Function<Produto, Produto> para aplicar 10% de desconto em todos os produtos e retorne uma nova lista com os preços atualizados (sem alterar os objetos originais).