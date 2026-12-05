public class SalaEstudo {

    private String codigo;
    private int capacidade;
    private boolean disponivel;
    private String responsavel;
    private int reservasRealizadas;

    public SalaEstudo(String codigo, int capacidade) {
        this.codigo = codigo;
        this.capacidade = capacidade;
        this.disponivel = true;
        this.responsavel = "Nenhum";
        this.reservasRealizadas = 0;
    }

    // Regra: so reserva se a sala estiver disponivel e o aluno for informado
    public boolean reservar(String aluno) {
        if (!disponivel) {
            return false;
        }
        if (aluno == null || aluno.isBlank()) {
            return false;
        }
        this.disponivel = false;
        this.responsavel = aluno.trim();
        this.reservasRealizadas++;
        return true;
    }

    // Regra: so libera se a sala estiver ocupada
    public boolean liberar() {
        if (disponivel) {
            return false;
        }
        this.disponivel = true;
        this.responsavel = "Nenhum";
        return true;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public String getResponsavel() {
        return responsavel;
    }

    public String getCodigo() {
        return codigo;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public int getReservasRealizadas() {
        return reservasRealizadas;
    }
}
