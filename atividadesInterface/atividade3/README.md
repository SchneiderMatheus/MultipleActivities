
Nível 3: Desacoplamento (Injeção de Dependência via Interface)

Objetivo: Aplicar o conceito real de "programar voltado para interfaces, e não para implementações" (muito comum em sistemas de pagamento).
Enunciado:
Crie um sistema de checkout de uma loja virtual.
1. Crie a interface MetodoPagamento com o método boolean processarPagamento(double valor);.
2. Crie três implementações:
	• CartaoCredito: imprime o valor cobrado com uma taxa de 5% e retorna true.
	• Pix: imprime o valor cobrado com 10% de desconto e retorna true.
	• Boleto: imprime o valor integral e retorna true.

3. Crie uma classe CarrinhoDeCompras com um atributo private double valorTotal; e um método:java
public void finalizarCompra(MetodoPagamento metodo)
Use code with caution.
Esse método deve chamar metodo.processarPagamento(valorTotal) e confirmar se a compra foi aprovada.

4. No Main, crie um carrinho com valor de R$ 200,00 e finalize a compra passando diferentes formas de pagamento sem alterar o código da classe CarrinhoDeCompras.