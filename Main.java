import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        ArrayList<Funcionario> lista = new ArrayList<>();
        int opcao = 0;

        while (opcao != 3) {
            Object[] menu = { "Cadastrar", "Buscar por Nome", "Sair" };
            opcao = JOptionPane.showOptionDialog(null, 
                "GESTÃO DE EQUIPE - ITAÚ EMPRESAS\nTotal de colaboradores: " + lista.size(), 
                "Sistema RH", 
                JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, menu, menu[0]);

            if (opcao == 0) { // CADASTRAR
                String nome = JOptionPane.showInputDialog("Nome do Funcionário:");
                String cargo = JOptionPane.showInputDialog("Cargo:");
                double salario = Double.parseDouble(JOptionPane.showInputDialog("Salário (R$):").replace(",", "."));
                
                lista.add(new Funcionario(nome, cargo, salario));
                JOptionPane.showMessageDialog(null, "Funcionário salvo com sucesso!");

            } else if (opcao == 1) { // BUSCAR
                String busca = JOptionPane.showInputDialog("Digite o nome para buscar:");
                boolean encontrado = false;
                String resultado = "--- RESULTADO DA BUSCA ---\n";

                for (Funcionario f : lista) {
                    // .equalsIgnoreCase ignora se é maiúsculo ou minúsculo
                    if (f.getNome().equalsIgnoreCase(busca)) {
                        resultado += "\nNome: " + f.getNome() +
                                     "\nCargo: " + f.getCargo() +
                                     "\nSalário: R$ " + String.format("%.2f", f.getSalario());
                        encontrado = true;
                    }
                }

                if (encontrado) {
                    JOptionPane.showMessageDialog(null, resultado);
                } else {
                    JOptionPane.showMessageDialog(null, "Funcionário não encontrado.", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }
}