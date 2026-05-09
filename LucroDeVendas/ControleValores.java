package LucroDeVendas;
import javax.swing.JOptionPane;
public class ControleValores {
public static void main(String[] args) {
        String nome;
        double lucro, valorBruto, valorLiquido;
     
        Valores valor = new Valores();
        valor.setNome(JOptionPane.showInputDialog("Digite o nome do produto:"));
        valor.setValorBruto(Double.parseDouble(JOptionPane.showInputDialog("Digite o valor bruto:")));
        valor.setValorLiquido(Double.parseDouble(JOptionPane.showInputDialog("Digite o valor líquido:")));
        nome = valor.getNome();
        valorBruto = valor.getValorBruto();
        valorLiquido = valor.getValorLiquido();
        lucro = (valor.getValorBruto() - valor.getValorLiquido());
        JOptionPane.showMessageDialog(null, "Produto: " + nome + "\nValor pago: R$" + valorLiquido + "\nValor de venda: R$" + valorBruto + "\nLucro: R$" + lucro);
    }
}