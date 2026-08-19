package controllers;
import models.Produto;
import models.Carrinho;
import models.Caixa;
import models.Pagamento;

import javax.swing.*;
import java.util.Scanner;
import java.util.Map;
public class Sistema {
    private Produto[] produtos;
    private Caixa caixa;
    private Scanner sc;

    public Sistema(){
        produtos = new Produto[]{
                new Produto("Arroz 1kg", 5.00),
                new Produto( "Feijão 1kg", 7.50),
                new Produto("Leite 1l", 4.00),
                new Produto("Café 500g", 25.00)
        };
        caixa = new Caixa();
        sc = new Scanner(System.in);
    }
    public Scanner getScanner(){
        return sc;
    }
    // Exibe os produtos e opções
    public void exibirProdutos(){
        System.out.println("### Produtos disponíveis ###");
        for (int i = 0; i < produtos.length; i++){
            System.out.println("[" + (i+1) + "]" + produtos[i]);
        }
        System.out.println("[0] Remover item do carrinho");
        System.out.println("[9] Finalizar compra");
    }
    // Retorna o produto escolhido ou null
    public Produto escolherProduto(int opcao){
        if (opcao >= 1 && opcao <= produtos.length){
            return produtos[opcao - 1];
        }
        return null;
    }
    // Processo completo da compra
    public void processoCompra(){
        Carrinho carrinho = new Carrinho();

        while (true){
            exibirProdutos();
            int opcao;
            try {
                System.out.println("Escolha a opção: ");
                opcao = Integer.parseInt(sc.nextLine());
            }catch (NumberFormatException e){
                System.out.println("Digite um número válido!");
                continue;
            }
            if (opcao == 9){
                if (carrinho.vazio()){
                    System.out.println("O carrinho está vazio! Adicione itens antes de finalizar");
                    continue;
                }else {
                    break;
                }
            }
            if (opcao == 0){
                removerDoCarrinho(carrinho);
                continue;
            }
            Produto produto = escolherProduto(opcao);
            if (produto != null){
                try {
                    System.out.println("Quantos " + produto.getNome() + " deseja adicionar: ");
                    int qtd = Integer.parseInt(sc.nextLine());
                    carrinho.adicionar(produto, qtd);
                    System.out.println(qtd + "x" + produto.getNome() + " adicionado ao carrinho");
                }catch (NumberFormatException e){
                    System.out.println("Digite um número válido.");
                }catch (IllegalArgumentException e){
                    System.out.println(e.getMessage());
                }
            }else {
                System.out.println("Opção inválida!");
            }
        }
        finalizarCompra(carrinho);
    }
    // Remove itens do carrinho
    public void removerDoCarrinho(Carrinho carrinho){
        if (carrinho.vazio()){
            System.out.println("O carrinho está vazio");
            return;
        }
        System.out.println("## Itens no carrinho ##");
        int idx = 1;
        for (Map.Entry<Produto, Integer> entry : carrinho.getItens().entrySet()){
            Produto p = entry.getKey();
            int qtd = entry.getValue();
            System.out.println("[" + idx + "]" + p.getNome() + " - " + qtd + " unidade(s)");
            idx++;
        }
        try {
            System.out.println("Escolha o item que deseja remover: ");
            int escolha = Integer.parseInt(sc.nextLine());
            if (escolha >= 1 && escolha <= carrinho.getItens().size()){
                Produto produto = (Produto) carrinho.getItens().keySet().toArray()[escolha - 1];
                int qtdNoCarrinho = carrinho.getItens().get(produto);
                System.out.println("Quantas unidades deseja remover de " + produto.getNome() + ": ");
                int qtdRemover = Integer.parseInt(sc.nextLine());
                if (qtdRemover > 0){
                    carrinho.remover(produto, qtdRemover);
                    System.out.println(qtdRemover + "x " + produto.getNome() + " removidos do carrinho.");
                }else {
                    System.out.println("Quantidade inválida.");
                }
            }else {
                System.out.println("Opção inválido!");
            }
        }catch (NumberFormatException e){
            System.out.println("Digite um número válido.");
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }
    // Finaliza a compra e processa o pagamento
    public void finalizarCompra(Carrinho carrinho) {
        double total = carrinho.calcularTotal();
        System.out.println("### Forma de pagamento ###");
        System.out.println("[1] - Dinheiro ou PIX - 10% de desconto");
        System.out.println("[2] - Cartão de débito - 5% de desconto");
        System.out.println("[3] - Cartão de crédito 1x - mesmo valor");
        System.out.println("[4] - Cartão de crédito 2x - 5% de acréssimo");
        System.out.println("[5] - Cartão de crédito 3x - 10% de acréssimo");
        System.out.println("[6] - Cartão de crédito 4x - 15% de acréssimo");
        Pagamento pagamento = new Pagamento(total);

        while (true){
            try {
                System.out.println("Escolha uma forma de pagamento: ");
                int opcao = Integer.parseInt(sc.nextLine());
                pagamento.calcularPagamento(opcao);
                break;
            }catch (NumberFormatException e){
                System.out.println("Digite um número válido.");
            }catch (IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
        }
        System.out.println("### Resumo da compra ###");
        for (Map.Entry<Produto, Integer> entry : carrinho.getItens().entrySet()){
            Produto p = entry.getKey();
            int qtd = entry.getValue();
            System.out.println(qtd + "x " + p.getNome() + " - R$ " + String.format("%.2f", p.getPreco() * qtd));
        }
        System.out.println("Forma de pagamento: " + pagamento.getForma());
        System.out.println("Total a pagar R$ " + String.format("%.2f", pagamento.getValorFinal()));

        caixa.registrarVenda(pagamento.getValorFinal(), carrinho.totalItens());
    }
    // Fechamento do dia
    public void fechamentoDia(){
        System.out.println("### Fechamento do dia ###");
        caixa.fechamento();
    }
}