Diferença entre sobrecarga e sobreposição: 
Sobrecarga (overloading) é ter vários métodos ou construtores com o mesmo nome na mesma classe, mas com parâmetros diferentes. Já a sobreposição é a sobre escrita de um método já existente da classe mãe.

Sobrecarga exemplo: public Produto() { }
                    public Produto(String nome, Double preco) { ... }.
Sobrecarga: mesmo nome, parâmetros diferentes, na mesma classe.

Sobreposição exemplo: class Conta {
     public double calcularTarifa() {
        return 15.0;
    }
}
class ContaEstudante extends Conta {
    @Override
    public double calcularTarifa() {
        return 0.0;
    }.
Sobreposição: mesmo nome e mesmos parâmetros, na subclasse, com @Override.
