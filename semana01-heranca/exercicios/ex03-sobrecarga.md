Diferença entre sobrecarga e sobreposição: 
A sobrecarga é a reutilização dos atributos de uma classe mãe dentro de um construtor. Já a sobreposição é a sobre escrita de um método já existente da classe mãe.

Sobrecarga exemplo: Uma classe mãe Produto que possui o construtor com name e price, e para que não crie os mesmos atributos em uma classe ProdutosImportados se reutiliza com a chamada do super() chamando o construtor da classe Produto.

Sobreposição exemplo: A classe mãeProduto tem o método etiqueta, no qual concatena o nome e o preço do produto; a Classe ProdutoImportado também terá uma etiqueta com a divergência de que na etiqueta do importado terá taxa de alfândega, então se utiliza o @Override para mudar apenas esse atributo novo da classe.