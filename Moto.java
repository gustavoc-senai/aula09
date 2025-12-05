package aula09;

public class Moto extends Veiculo {
    private int cilindrada;

    public Moto(String marca, String modelo, int ano, String cor, int cilindrada) {
        super(marca, modelo, ano, cor);
        this.cilindrada = cilindrada;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    @Override
    public String toString() {
        return super.toString() + "\nCilindrada: " + cilindrada + " cc";
    }
}
