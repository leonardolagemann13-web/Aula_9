package models;

public class Caixa {
    private double totalDia;
    private int itensVendidos;

    public Caixa(){
        totalDia = 0;
        itensVendidos = 0;
    }
    // Registra uma venda
    public void registrarVenda(double totalCompra, int itensVendidos){
        totalDia += totalCompra;
        this.itensVendidos += itensVendidos;
    }
    // Fecha o dia e exibe o relatório
    public void fechamento(){
        System.out.println("### Fechamento do caixa ###");
        System.out.println("Total arrecadado no dia R$ " + String.format("%.2f", totalDia));
        System.out.println("Total de itens vendidos: " + itensVendidos);
        System.out.println("###########################");
    }
}






