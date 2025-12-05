package aula09;

public class ObjetoProduto {
	public static void main(String[] args) {
        Produto produto1 = new Produto("Chocolate", 5.99);

        produto1.exibirInformacoes();

        produto1.setPreco(6.50);
        produto1.setNome("Chocolate Amargo");

        System.out.println("\nApós alteração:");
        produto1.exibirInformacoes();
    }
}

