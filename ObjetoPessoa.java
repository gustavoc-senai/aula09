package aula09;

public class ObjetoPessoa {
	public static void main(String[] args) {
		Pessoa p = new Pessoa("Maria Oliveira", "118888888");
		PessoaFisica pf = new PessoaFisica("João Silva", "119999999", "123.456.789-00", "12.345.678-9");
        PessoaJuridica pj = new PessoaJuridica("Empresa X", "113333333", "12.345.678/0001-99");

        System.out.println("Pessoa:");
        System.out.println(p);
        
        System.out.println("\nPessoa Física:");
        System.out.println(pf);

        System.out.println("\nPessoa Jurídica:");
        System.out.println(pj);
   }
}

