import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Locadora {
    Scanner sc = new Scanner(System.in);
    List<Filme> filmes = new ArrayList<>();
    List<Usuario> usuarios = new ArrayList<>();
    List<Usuario> admins = new ArrayList<>();


    public void cadastrarFilme() {
        System.out.print("Digite o nome do filme: ");
        String nome = sc.nextLine();

        System.out.print("Digite o gênero do filme: ");
        String genero = sc.nextLine();

        System.out.print("Digite o ano do filme: ");
        int ano = sc.nextInt();
        sc.nextLine();

        Filme filme = new Filme(nome, genero, ano);
        filmes.add(filme);
        System.out.println("Cadastrando filme...");
        System.out.println("Filme cadastrado com sucesso!!!");
    }

    public void exibirFilmes() {
        for (Filme filmeEncontrado : filmes) {
            System.out.println("Nome: " + filmeEncontrado.getNome());
            System.out.println("Gênero: " + filmeEncontrado.getGenero());
            System.out.println("Ano: " + filmeEncontrado.getAno());
            System.out.println("Quantidade de filmes cadastrados: " + getFilmes().size());
        }
    }

    public void removerUsuario() {
        if (getUsuarios().isEmpty()) {
            System.out.println("Nenhum usuário cadastrado!!!");
        } else {
            for (Usuario usuarioEncontrado : getUsuarios()){
                System.out.println("Usuários encontrados:");
                System.out.println("Nome: " + usuarioEncontrado.getNome());
                System.out.println("CPF: " + usuarioEncontrado.getCpf());
                System.out.println("Senha do Usuário: " + usuarioEncontrado.getSenha());
                System.out.println("Quantidade de Usuários cadastrados: " + getUsuarios().size());

            }

            System.out.println("Digite o CPF do usuário que deseja excluir: ");
            String cpf = sc.nextLine();
            sc.nextLine();

           Usuario usuarioExcluido = null;

            for (Usuario usuario : usuarios) {
                if (usuario.getCpf() == cpf) {
                    usuarioExcluido = usuario;
                    break;
                }
            }
            if (usuarioExcluido != null){
                System.out.println("Removendo Usuário...");
                usuarios.remove(usuarioExcluido);
                System.out.println("Usuário excluido com sucesso!!!");
                System.out.println("Quantidade de Usuários cadastrados: " + getUsuarios().size());
            } else {
                System.out.println("Nenhum Usuário encontrando com o CPF informado!!!");
            }
        }
    }

    public void removerFilmes(){
        if (getFilmes().isEmpty()){
            System.out.println("Nenhum filme cadastrado!!!");
        } else {
            for (Filme filmes : getFilmes()){
                System.out.println("Filmes encontrados:");
                System.out.println("Nome: " + filmes.getNome());
                System.out.println("Gênero: " + filmes.getGenero());
                System.out.println("Ano: " + filmes.getAno());
            }
            System.out.println("Digite o nome do filme que deseja remover: ");
            String filme = sc.nextLine();

            Filme filmeExcluido = null;

            for (Filme filmeRemover : getFilmes()){
                if (filmeRemover.getNome().equals(filme)){
                    filmeExcluido = filmeRemover;
                    break;
                }
            }
            if (filmeExcluido != null){
                System.out.println("Excluindo filme...");
                filmes.remove(filmeExcluido);
                System.out.println("Filme excluido com sucesso!!!");
            } else {
                System.out.println("Nenhum filme encontrado com esse nome!!!");
            }
        }
    }

    public List<Filme> getFilmes() {
        return filmes;
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    public List<Usuario> getAdmins() {
        return admins;
    }
}
