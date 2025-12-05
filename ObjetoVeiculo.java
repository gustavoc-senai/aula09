package aula09;

public class ObjetoVeiculo {
	public static void main(String[] args) {
        Automovel carro = new Automovel("Toyota", "Corolla", 2022, "Preto", 4, "2.0 Flex");
        Moto moto = new Moto("Honda", "CB500", 2021, "Vermelha", 500);
        Veiculo veiculo = new Veiculo("Ford", "Ka", 2015, "Branco");

        System.out.println("Automóvel:");
        System.out.println(carro);

        System.out.println("\nMoto:");
        System.out.println(moto);
        
        System.out.println("\nVeículo:");
        System.out.println(veiculo);
    }
}	
