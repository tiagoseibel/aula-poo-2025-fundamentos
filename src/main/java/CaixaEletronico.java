import javax.swing.*;
import java.util.Scanner;

public class CaixaEletronico {
    public static void main(String[] args) {
        System.out.println("Caixa Eletronico");
        var itau = new ContaBancaria();

        itau.depositar(100);
        itau.depositar(100);
        try {
            itau.sacar(201);
            System.out.println("sacou com sucesso!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }

        System.out.println("Saldo Itau=" + itau.retornaSaldo());

        var sicredi = new ContaBancaria();
        sicredi.depositar(5);
        System.out.println("Saldo Sicredi=" + sicredi.retornaSaldo());

        var caixa = new ContaCorrente();
        caixa.depositar(1000);
        caixa.definirLimiteCredito(3000);
        caixa.sacar(1100);
        System.out.println("Saldo Caixa=" + caixa.retornaSaldo());

    }
}
