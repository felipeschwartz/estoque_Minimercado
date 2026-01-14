import java.util.ArrayList;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);




        int opcao = 0;
        int proximoID = 1;

        do {
            System.out.println("=========MENÚ==========");
            System.out.println("1 - Cadastrar novo Produto");
            System.out.println("2 - Listar Produtos cadastrados");
            System.out.println("3 - Repor Estoque");
            System.out.println("4 - Registrar Venda");
            System.out.println("5 - Mostrar Valor total em R$ do Estoque");
            System.out.println("6 - Consultar estoque de produto");
            System.out.println("7 - Sair");
            System.out.print("Digite a opção desejada: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao){
                case 1:
                    System.out.println("Descrição do Produto: ");
                    String descricao = sc.nextLine();

                    int geradorID = proximoID++;

                    System.out.println("Preço: ");
                    double preco = sc.nextDouble();

                    System.out.println("Quantidade em Estoque: ");
                    int quantEstoque = sc.nextInt();

                    Produtos novoProduto = new Produtos(geradorID, descricao, preco, quantEstoque);
                    Estoque.insereProduto(novoProduto);

                    System.out.println("Produto cadastrado com ID: " + geradorID);

                    break;

                case 2:
                    if (Estoque.produto.isEmpty()){
                        System.out.println("Não há produtos cadastrados!");

                    } else{
                        System.out.println("==========Lista de Produtos Cadastrados========== ");
                        for (Produtos pro : Estoque.produto){
                            System.out.println(pro);
                        }
                    }
                    break;

                case 3:
                    if (Estoque.produto.isEmpty()){
                        System.out.println("Não há produtos cadastrados!");

                    } else {
                        System.out.println("Digite o código do produto para repor: ");
                        int codigo = sc.nextInt();


                        Produtos escolhido = null;

                        for (Produtos p : Estoque.produto){
                            if (p.getCodigo() == codigo){
                                escolhido = p;
                                break;
                            }
                        }
                        if (escolhido == null){
                            System.out.println("Nenhum produto encontrado com este código!");
                        } else {
                            System.out.println("Informe a quantidade a inserir no estoque:");
                            int q = sc.nextInt();


                            escolhido.repor(q);  // cria esse método na classe Produtos
                            System.out.println("Estoque atualizado!");
                        }                        }


                        break;

                case 4:
                    if (Estoque.produto.isEmpty()){
                        System.out.println("Não há produtos cadastrados!");

                    } else {
                        System.out.println("Digite o código do produto vendido: ");
                        int codigo = sc.nextInt();


                        Produtos escolhido = null;

                        for (Produtos p : Estoque.produto){
                            if (p.getCodigo() == codigo){
                                escolhido = p;
                                break;
                            }
                        }
                        if (escolhido == null){
                            System.out.println("Nenhum produto encontrado com este código!");
                        } else {
                            System.out.println("Informe a quantidade do produto vendido:");

                            int q = sc.nextInt();


                            escolhido.vender(q);
                            System.out.println("Venda registrada com Sucesso!");
                        }                        }


                    break;

                case 5:
                    if (Estoque.produto.isEmpty()){
                        System.out.println("Não há produtos cadastrados!");

                    } else {
                        double total = 0;
                        for (Produtos p : Estoque.produto){
                            total += p.getPreco() * p.getQuantidadeEstoque();
                        }
                        System.out.println("O valor total é: R$ " + total);
                    }


                    break;

                case 6:
                    int opcao2 = 0;
                    do {
                        System.out.println("=========MENÚ==========");
                        System.out.println("1 - Pesquisar pelo ID");
                        System.out.println("2 - Pesquisar pelo nome");
                        System.out.println("3 - Sair");
                        System.out.print("Digite a opção desejada: ");
                        opcao2 = sc.nextInt();
                        sc.nextLine();


                        switch (opcao2) {
                            case 1:
                                System.out.println("Digite o nº do ID do produto: ");
                                int cod = sc.nextInt();

                                if (Estoque.produto.isEmpty()) {
                                    System.out.println("Não há produtos cadastrados!");

                                } else {
                                    System.out.println("==========Informações sobre o Produto Pesquisado========== ");
                                    for (Produtos prod : Estoque.produto) {
                                        if (prod.getCodigo() == cod) {
                                            System.out.println("Quantidade em estoque: " + prod.getQuantidadeEstoque());
                                        }
                                    }
                                }


                                break;

                            case 2:
                                if (Estoque.produto.isEmpty()){
                                    System.out.println("Não há produtos cadastrados!");

                                } else {
                                    System.out.println("Digite a descrição do produto para pesquisar: ");
                                    String nome = sc.nextLine().trim().toLowerCase();

                                    boolean achou = false;

                                    for (Produtos p : Estoque.produto){
                                        String desc = p.getDescricao();

                                        if (desc != null && desc.toLowerCase().contains(nome)){
                                            System.out.println(p);
                                            achou = true;

                                        }
                                    }
                                    if (!achou){
                                        System.out.println("Nenhum produto encontrado com este nome!!");
                                    }
                                }


                                break;


                            case 3:
                                System.out.println("Encerrando...");
                                break;

                            default:
                                System.out.println("Opção inválida!");


                        }




                    } while (opcao2 != 3);
                    break;

                case 7:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Opção inválida!");





        }
    }while (opcao != 7);
        sc.close();
}}