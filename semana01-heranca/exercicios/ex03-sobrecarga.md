Diferença entre sobrecarga e sobreposição: 
Sobrecarga (overloading) é ter vários métodos ou construtores com o mesmo nome na mesma classe, mas com parâmetros diferentes. Já a sobreposição é a sobre escrita de um método já existente da classe mãe.

Sobrecarga exemplo: É vários métodos ter o mesmo nome, porém com parâmetros diferentes, o compilador reconhecerá os métodos diferentes.

Sobreposição exemplo: A classe mãe Produto tem o método etiqueta, no qual concatena o nome e o preço do produto; a Classe ProdutoImportado também terá uma etiqueta com a divergência de que na etiqueta do importado terá taxa de alfândega, então se utiliza o @Override para mudar apenas esse atributo novo da classe.
