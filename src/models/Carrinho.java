package models;
import java.util.LinkedHashMap;       //
import java.util.Map;                // Organizar os elemento
public class Carrinho {
    // Mapeia o produto -> quantidade
    private Map<Produto, Integer> itens;

    public Carrinho(){
        itens = new LinkedHashMap<>();
    }
    // Adicionar produto ao carrinho
    public void adicionar(Produto produto, int quantidade){
        if (quantidade <= 0){
            throw new IllegalArgumentException("Quantidade deve ser maior que zero.");
        }
        if (quantidade > produto.getEstoque()){
            throw new IllegalArgumentException("Estoque insuficiente! Disponível: " + produto.getEstoque());
        }
        produto.reduzirEstoque(quantidade);

        // Atualiza o carrinho
        itens.put(produto, itens.getOrDefault(produto, 0) + quantidade);
    }
    // Remove o produto do carrinho
    public void remover(Produto produto, int quantidade){
        if (!itens.containsKey(produto)){
            throw new IllegalArgumentException("Produto não está no carrinho.");
        }
        int qtdAtual = itens.get(produto);
        if (quantidade >= qtdAtual){
            // Remove o produto do carrinho e devolve ao estoque
            produto.aumentarEstoque(qtdAtual);
            itens.remove(produto);
        }else {
            // Remove parcialmente e devolve ao estoque
            itens.put(produto, qtdAtual = quantidade);
            produto.aumentarEstoque(quantidade);
        }
    }
    // Retorna os itens do carrinho
    public Map<Produto, Integer> getItens(){
        return itens;
    }
    // Calcula o total da compra
    public double calcularTotal(){
        double total = 0;
        for (Map.Entry<Produto, Integer> entry : itens.entrySet()){
            total += entry.getKey().getPreco() * entry.getValue();
        }
        return total;
    }
    // Total de unidades
    public int totalItens(){
        int total = 0;
        for (int qtd: itens.values()){
            total += qtd;
        }
        return total;
    }
    // Verifica se o carrinho está vazio
    public boolean vazio(){
        return itens.isEmpty();
    }
}
