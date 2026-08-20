import java.util.Scanner;

public class Usuario {
    protected String nome;
    protected String cpf;
    protected String senha;
    Scanner sc = new Scanner(System.in);

    public Usuario(String nome, String cpf, String senha) {
        this.nome = nome;
        this.cpf = cpf;
        this.senha = senha;
    }

    public void cadastrarUsuario() {

        System.out.print("Digite seu nome: ");
        this.nome = sc.nextLine();
        while (true){
            System.out.print("Digite seu CPF: ");
            String cpf = sc.nextLine();
            if (cpf.length() == 11){
                this.cpf = cpf;
                break;
            }else{
                System.out.println("CPF INVALIDO!!!");
            }
        }

        while (true){
            System.out.print("Digite sua senha: ");
            String senha = sc.nextLine();

            if (senha.length() >= 8){
                this.senha = senha;
                break;
            } else {
                System.out.println("A senha digitada deve possuir pelo menos 8 caracteres!!!");
            }
        }


    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public String getSenha() {
        return senha;
    }
}
