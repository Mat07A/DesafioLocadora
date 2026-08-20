import java.util.Scanner;

public class Principal1 {
    public static void main(String[] args) {
        Locadora locadora = new Locadora();
        Scanner sc = new Scanner(System.in);
        int opc = 0, tipoCadastro = 0, opcSec = 0, tipoLogin = 0;

        while (opc != 3) {
            System.out.println("---------------------");
            System.out.println(" ---  Locadora  --- ");
            System.out.println(" [1] - Fazer Login");
            System.out.println(" [2] - Fazer Cadastro");
            System.out.println(" [3] - Sair");
            System.out.println("---------------------");
            opc = sc.nextInt();
            sc.nextLine();

            switch (opc) {
                case 1:
                    while (tipoLogin != 3) {
                        tipoLogin = 0;
                        System.out.println("Escolha uma das opções abaixo: ");
                        System.out.println("[1] - Entrar como Admin");
                        System.out.println("[2] - Entrar como Usuário");
                        System.out.println("[3] - Voltar");
                        tipoLogin = sc.nextInt();
                        sc.nextLine();

                        if (tipoLogin == 1) {
                            System.out.print("\nDigite seu CPF: ");
                            String cpf = sc.nextLine();
                            System.out.print("Digite sua senha: ");
                            String senha = sc.nextLine();

                            boolean logado = false;

                            for (Usuario adminEncontrado : locadora.getAdmins()) {
                                if (adminEncontrado.getCpf().equals(cpf) && adminEncontrado.getSenha().equals(senha)) {
                                    logado = true;
                                    System.out.println("Entrando como Administrador...\n");
                                    opcSec = 0;
                                    while (opcSec != 7) {
                                        System.out.println("----------------------------------");
                                        System.out.println("   -------- Menu Admin --------   ");
                                        System.out.println("[1] - Cadastrar novo filme");
                                        System.out.println("[2] - Exibir filmes cadastrados");
                                        System.out.println("[3] - Pesquisar filmes cadastrados");
                                        System.out.println("[4] - Remover filmes cadastrados");
                                        System.out.println("[5] - Exibir usuários cadastrados");
                                        System.out.println("[6] - Remover usuários cadastrados");
                                        System.out.println("[7] - Sair");
                                        System.out.println("----------------------------------");
                                        opcSec = sc.nextInt();
                                        sc.nextLine();

                                        switch (opcSec) {
                                            case 1:
                                                locadora.cadastrarFilme();
                                                break;

                                            case 2:
                                                if (locadora.getFilmes().isEmpty()) {
                                                    System.out.println("Ainda não tem nenhum filme cadastrado!!!");
                                                } else {
                                                    locadora.exibirFilmes();
                                                }
                                                break;

                                            case 3:
                                                if (locadora.getFilmes().isEmpty()) {
                                                    System.out.println("Ainda não tem filmes cadastrados!!!");
                                                } else {
                                                    System.out.print("Digite o nome do filme: ");
                                                    String filme = sc.nextLine();
                                                    boolean encotrado = false;
                                                    for (Filme filmeEncotrado : locadora.getFilmes()) {
                                                        if (filmeEncotrado.getNome().equalsIgnoreCase(filme)) {
                                                            System.out.println("\nFilmes encontrados:");
                                                            System.out.println("Nome: " + filmeEncotrado.getNome());
                                                            System.out.println("Gênero: " + filmeEncotrado.getGenero());
                                                            System.out.println("Ano de lançamento " + filmeEncotrado.getAno() + "\n");
                                                            encotrado = true;
                                                        } else if (filmeEncotrado.getNome() != filme) {
                                                            System.out.println("Filme não encontrado no sistema!!!");
                                                        }
                                                    }
                                                }
                                                break;

                                            case 4:
                                                locadora.removerFilmes();
                                                break;

                                            case 5:
                                                if (locadora.getUsuarios().isEmpty() && locadora.getAdmins().isEmpty()) {
                                                    System.out.println("Nenhum usuário cadastrado!!!");
                                                } else {
                                                    opcSec = 0;
                                                    while (opcSec != 3) {
                                                        System.out.println("-------------------------");
                                                        System.out.println("[1] - Visualizar Admins");
                                                        System.out.println("[2] - Visualizar Usuários");
                                                        System.out.println("[3] - Voltar");
                                                        System.out.println("-------------------------");
                                                        opcSec = sc.nextInt();
                                                        sc.nextLine();
                                                        switch (opcSec) {
                                                            case 1:
                                                                System.out.println("Admins encontrados:");
                                                                for (Usuario adminEcontrado : locadora.getAdmins()) {
                                                                    System.out.println("\nnNome " + adminEcontrado.getNome());
                                                                    System.out.println("CPF: " + adminEcontrado.getCpf());
                                                                    System.out.println("Senha do Admin: " + adminEcontrado.getSenha());
                                                                    System.out.println("Quantidade de Admins encontrados: " + locadora.getAdmins().size() + "\n");

                                                                }
                                                                break;

                                                            case 2:
                                                                System.out.println("Usuários encontrados:");
                                                                for (Usuario usuarioEncontrado : locadora.getUsuarios()) {
                                                                    System.out.println("\nNome: " + usuarioEncontrado.getNome());
                                                                    System.out.println("CPF: " + usuarioEncontrado.getCpf());
                                                                    System.out.println("Senha do Usuário: " + usuarioEncontrado.getSenha());
                                                                    System.out.println("Quantidade de Usuários cadastrados: " + locadora.getUsuarios().size());
                                                                }
                                                                break;

                                                            case 3:
                                                                System.out.println("Voltando ao menu de Admin...");
                                                                break;
                                                        }
                                                    }

                                                }
                                                break;

                                            case 6:
                                                locadora.removerUsuario();
                                                break;

                                            case 7:
                                                System.out.println("Saindo do menu de Admin...");
                                                break;
                                        }
                                    }
                                    break;

                                }
                            }
                            if (!logado) {
                                System.out.println("Admin não encontrado ou senha incorreta!!");
                            }

                        } else if (tipoLogin == 2) {
                            System.out.print("\nDigite seu CPF: ");
                            String cpf = sc.nextLine();
                            System.out.print("Digite sua senha: ");
                            String senha = sc.nextLine();

                            boolean logado = false;

                            for (Usuario usuarioComum : locadora.getUsuarios()) {
                                if (usuarioComum.getCpf().equals(cpf) && usuarioComum.getSenha().equals(senha)) {
                                    logado = true;
                                    System.out.println("Entrando...\n");
                                    opcSec = 0;
                                    while (tipoLogin != 3) {
                                        System.out.println("----------------------------------");
                                        System.out.println("  ------- Menu Locadora --------  ");
                                        System.out.println("      [1] - Exibir filmes");
                                        System.out.println("      [2] - Pesquisar filmes");
                                        System.out.println("      [3] - Sair");
                                        System.out.println("----------------------------------");
                                        opcSec = sc.nextInt();
                                        sc.nextLine();

                                        switch (opcSec) {
                                            case 1:
                                                if (locadora.getFilmes().isEmpty()) {
                                                    System.out.println("Ainda não tem filmes cadastrados!!!");
                                                } else {
                                                    locadora.exibirFilmes();
                                                }
                                                break;

                                            case 2:
                                                if (locadora.getFilmes().isEmpty()) {
                                                    System.out.println("Ainda não tem filmes cadastrados!!!");
                                                } else {
                                                    System.out.print("Digite o nome do filme: ");
                                                    String filme = sc.nextLine();
                                                    boolean encontrado = false;
                                                    for (Filme filmeEncontrado : locadora.getFilmes()) {
                                                        if (filmeEncontrado.getNome().equalsIgnoreCase(filme)) {
                                                            System.out.println("Filmes encontrados:");
                                                            System.out.println("Nome: " + filmeEncontrado.getNome());
                                                            System.out.println("Gênero: " + filmeEncontrado.getGenero());
                                                            System.out.println("Ano de lançamento: " + filmeEncontrado.getAno() + "\n");
                                                            encontrado = true;

                                                        } else if (filmeEncontrado.getNome() != filme) {
                                                            System.out.println("Filme não encontrado no sistema!!!");
                                                        }
                                                    }
                                                }
                                                break;

                                            case 3:
                                                System.out.println("Saindo do menu de Usuário...");
                                                break;
                                        }
                                    }
                                    break;
                                }
                            }
                            if (!logado) {
                                System.out.println("Usuário não encontrado ou senha incorreta!!!");
                            }

                        } else if (tipoLogin == 2) {
                            System.out.print("\nDigite seu CPF: ");
                            String cpf = sc.nextLine();
                            System.out.print("Digite sua senha: ");
                            String senha = sc.nextLine();

                            boolean logado = false;

                            for (Usuario adminComum : locadora.getAdmins()) {
                                if (adminComum.getCpf().equals(cpf) && adminComum.getSenha().equals(senha)) {
                                    System.out.println("Entrando como Usuário...\n");
                                    logado = true;
                                    opcSec = 0;
                                    while (tipoLogin != 3) {
                                        System.out.println("----------------------------------");
                                        System.out.println("  ------- Menu Locadora --------  ");
                                        System.out.println("      [1] - Exibir filmes");
                                        System.out.println("      [2] - Pesquisar filmes");
                                        System.out.println("      [3] - Sair");
                                        System.out.println("----------------------------------");
                                        opcSec = sc.nextInt();
                                        sc.nextLine();

                                        switch (opcSec) {
                                            case 1:
                                                if (locadora.getFilmes().isEmpty()) {
                                                    System.out.println("Ainda não tem filmes cadastrados!!!");
                                                } else {
                                                    locadora.exibirFilmes();
                                                }
                                                break;
                                            case 2:
                                                if (locadora.getFilmes().isEmpty()) {
                                                    System.out.println("Ainda não tem filmes cadastrados!!!");
                                                } else {
                                                    System.out.print("Digite o nome do filme: ");
                                                    String filme = sc.nextLine();
                                                    boolean encontrado = false;
                                                    for (Filme filmeEncontrado : locadora.getFilmes()) {
                                                        if (filmeEncontrado.getNome().equalsIgnoreCase(filme)) {
                                                            System.out.println("Filmes encontrados:");
                                                            System.out.println("Nome: " + filmeEncontrado.getNome());
                                                            System.out.println("Gênero: " + filmeEncontrado.getGenero());
                                                            System.out.println("Ano de lançamento: " + filmeEncontrado.getAno() + "\n");
                                                            encontrado = true;

                                                        } else if (filmeEncontrado.getNome() != filme) {
                                                            System.out.println("Filme não encontrado no sistema!!!");
                                                        }
                                                    }
                                                }
                                                break;

                                            case 3:
                                                System.out.println("Saindo do menu de Usuário...");
                                                break;
                                        }
                                    }
                                    break;
                                }
                            }
                            if (!logado) {
                                System.out.println("Admin não encontrado ou senha incorreta!!!");
                            }
                        } else if (tipoLogin == 3) {
                            System.out.println("Voltando ao menu incial");
                        }
                    }

                    break;

                case 2:
                    System.out.println(" --- Menu de Cadastro ---");
                    System.out.println("[1] - Cadastrar Admin");
                    System.out.println("[2] - Cadastrar Usuário");
                    System.out.println("[3] - Voltar");
                    tipoCadastro = sc.nextInt();
                    sc.nextLine();

                    if (tipoCadastro == 1) {
                        Admin admin = new Admin("", "", "");
                        admin.cadastrarUsuario();
                        locadora.admins.add(admin);
                        System.out.println("\nCadastrando Admin...");
                        System.out.println("Admin cadastrado com sucesso!!!\n");
                        break;

                    } else if (tipoCadastro == 2) {
                        UsuarioComum usuario = new UsuarioComum("", "", "");
                        usuario.cadastrarUsuario();
                        locadora.usuarios.add(usuario);
                        System.out.println("\nCadastrando usuário...");
                        System.out.println("Usuário cadastrado com sucesso!!!\n");
                        break;
                    }
                    break;

                case 3:
                    System.out.println("Saindo do sistema...");
                    break;
            }
        }
    }
}