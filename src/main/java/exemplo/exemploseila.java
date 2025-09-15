package exemplo;

/**
 * @author lidia
 * Primeiro passo importar as Bibliotecas
 */

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class exemploseila extends JFrame {  // exemplo herança
    // modificadores de acesso
    private JButton mensagem;
    private JButton fechar;
    private JButton entrada;   // novo botão para input

    public exemploseila() {
        super("Teste do Componente OptionPane");   // título do frame/janela

        mensagem = new JButton("Mensagem");   // instancia o objeto mensagem
        fechar = new JButton("Fechar");       // instancia o objeto fechar
        entrada = new JButton("Entrada");     // novo botão para showInputDialog

        Container pane = this.getContentPane(); // método herdado da classe JFrame

        pane.setLayout(null);  // layout absoluto

        pane.add(mensagem);   // adiciona os componentes na janela
        pane.add(fechar);
        pane.add(entrada);

        mensagem.setBounds(20, 30, 300, 35);   // posição X, Y , L, A
        fechar.setBounds(20, 90, 300, 35);
        entrada.setBounds(20, 150, 300, 35);

        // Definindo os eventos/ações
        mensagem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent b) {
                buttonMensagemActionPerformed(b);
            }
        });

        fechar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent b) {
                buttonConfirmActionPerformed(b);
            }
        });

        entrada.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent b) {
                buttonEntradaActionPerformed(b);
            }
        });

        this.setSize(400, 310);
        this.setContentPane(pane);
        this.setVisible(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // fecha no X
    }

    private void buttonMensagemActionPerformed(ActionEvent b) {
        JOptionPane.showMessageDialog(this,
                "Bem vindos!",
                "Funciona",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void buttonConfirmActionPerformed(ActionEvent b) {
        int retorno = JOptionPane.showConfirmDialog(this,
                "Deseja fechar?", "Fechar",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.QUESTION_MESSAGE);

        if (retorno == JOptionPane.OK_OPTION) {
            System.exit(0);
        }
    }

    private void buttonEntradaActionPerformed(ActionEvent b) {
        String nome = JOptionPane.showInputDialog(this,
                "Digite o seu nome:",
                "Entrada de Dados",
                JOptionPane.QUESTION_MESSAGE);

        if (nome != null && !nome.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Oi, " + nome + "!");
        } else {
            JOptionPane.showMessageDialog(this, "Nada foi digitado");
        }
    }

    public static void main(String[] args) {
        new exemploseila(); // executa a janela
    }
}

