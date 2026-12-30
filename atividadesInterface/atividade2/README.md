Exercício 2: Dispositivos Inteligentes (Smart Home)
Modele aparelhos eletrônicos que possuem capacidades diferentes.
• Interface Conectavel: Deve ter os métodos void conectarWifi() e void desconectarWifi().
• Interface Atualizavel: Deve ter um método abstrato String getVersaoFirmware() e um método padrão (default void verificarAtualizacao()) que imprime "Verificando atualizações para a versão " + getVersaoFirmware().
• Classes concretas:
	• LampadaInteligente: Implementa apenas Conectavel.
	• SmartTV: Implementa Conectavel e Atualizavel.
• Desafio: Instancie ambos os objetos e teste a chamada de todos os métodos disponíveis.

