package models;

public class Pagamento {
    private double total;
    private double valorFinal;
    private String forma;

    public Pagamento(double total){
        this.total = total;
    }
    // Calcula o valor final e forma com base na opção
    public void calcularPagamento(int opcao){
        switch (opcao){
            case 1:
                valorFinal = total * 0.9;
                forma = "Dinheiro ou PIX - 10% de desconto";
                break;
            case 2:
                valorFinal = total * 0.95;
                forma = "Cartão de débito - 5% de desconto";
                break;
            case 3:
                valorFinal = total;
                forma = "Cartão de crédito a vista - sem desconto ou acréssimo";
                break;
            case 4:
                valorFinal = total * 1.05;
                forma = "Cartão de crédito em 2x - 5% de acréssimo";
                break;
            case 5:
                valorFinal = total * 1.10;
                forma = "Cartão de crédito em 3x - 10% de acréssimo";
                break;
            case 6:
                valorFinal = total * 1.15;
                forma = "Cartão de crédito em 4x - 15% de desconto";
                break;
            default:
                throw new IllegalArgumentException("Opção inválida de pagamento");
        }
    }
    public double getValorFinal(){
        return valorFinal;
    }

    public String getForma(){
        return forma;
    }
}


















