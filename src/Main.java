import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria();

        String titular = JOptionPane.showInputDialog("Olá! Digite seu nome de titular da conta:");
        conta.setTitular(titular);

        int opcao = 0;

        while (opcao != 4) {
            String menu = "Digite o número da operação desejada:\n" +
                    "1 - Consultar saldo\n" +
                    "2 - Depositar valor\n" +
                    "3 - Sacar valor\n" +
                    "4 - Sair da conta";

            String input = JOptionPane.showInputDialog(menu);
            if (input == null) break; // se fechar a janela, sai
            opcao = Integer.parseInt(input);

            if (opcao == 1) {
                JOptionPane.showMessageDialog(null,
                        "Titular: " + conta.getTitular() + "\nSaldo: R$ " + conta.getSaldo());

            } else if (opcao == 2) {
                String valorStr = JOptionPane.showInputDialog("Digite o valor a ser depositado:");
                conta.setDepositar(Double.parseDouble(valorStr));
                conta.setSaldo(conta.getSaldo() + conta.getDepositar());
                JOptionPane.showMessageDialog(null, "Depósito realizado!\nSaldo: R$ " + conta.getSaldo());

            } else if (opcao == 3) {
                String valorStr = JOptionPane.showInputDialog("Digite o valor a ser sacado:");
                double valor = Double.parseDouble(valorStr);

                if (conta.getSaldo() < valor) {
                    JOptionPane.showMessageDialog(null,
                            "Saldo insuficiente! Seu saldo é de R$ " + conta.getSaldo(),
                            "Erro", JOptionPane.ERROR_MESSAGE);
                } else {
                    conta.setSaldo(conta.getSaldo() - valor);
                    JOptionPane.showMessageDialog(null, "Saque realizado!\nSaldo: R$ " + conta.getSaldo());
                }
            }
        }

        JOptionPane.showMessageDialog(null, "Conta encerrada. Obrigado por utilizar o sistema!");
    }
}