import javax.swing.*;

public class TelaReserva {

    private JFrame janela;
    private JPanel painel;

    private JLabel labelAluno;
    private JTextField campoAluno;
    private JButton botaoReservar;
    private JButton botaoLiberar;
    private JLabel labelSituacao;
    private JLabel labelContador;

    private SalaEstudo sala = new SalaEstudo("SALA-201", 6);

    public TelaReserva() {

        janela = new JFrame("Reserva de Sala de Estudo");
        painel = new JPanel();

        labelAluno = new JLabel("Aluno:");
        campoAluno = new JTextField(20);
        botaoReservar = new JButton("Reservar");
        botaoLiberar = new JButton("Liberar");
        labelSituacao = new JLabel();
        labelContador = new JLabel();

        painel.add(labelAluno);
        painel.add(campoAluno);
        painel.add(botaoReservar);
        painel.add(botaoLiberar);
        painel.add(labelSituacao);
        painel.add(labelContador);

        botaoReservar.addActionListener(evento -> {
            String aluno = campoAluno.getText();
            boolean sucesso = sala.reservar(aluno);

            if (sucesso) {
                JOptionPane.showMessageDialog(janela, "Sala reservada com sucesso!");
                campoAluno.setText("");
            } else {
                JOptionPane.showMessageDialog(janela,
                    "Não foi possível realizar a reserva.\n"
                    + "Verifique se a sala está disponível e se o aluno foi informado.");
            }
            atualizarInterface();
        });

        botaoLiberar.addActionListener(evento -> {
            boolean sucesso = sala.liberar();

            if (sucesso) {
                JOptionPane.showMessageDialog(janela, "Sala liberada com sucesso!");
            } else {
                JOptionPane.showMessageDialog(janela, "A sala já está disponível.");
            }
            atualizarInterface();
        });

        atualizarInterface();

        janela.add(painel);
        janela.setSize(450, 250);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setVisible(true);
    }

    private void atualizarInterface() {
        if (sala.isDisponivel()) {
            labelSituacao.setText("Situação: disponível");
        } else {
            labelSituacao.setText("Reservada por: " + sala.getResponsavel());
        }

        labelContador.setText("Reservas realizadas: " + sala.getReservasRealizadas());

        botaoReservar.setEnabled(sala.isDisponivel());
        botaoLiberar.setEnabled(!sala.isDisponivel());
    }
}
