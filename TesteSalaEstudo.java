public class TesteSalaEstudo {

    private static int falhas = 0;

    public static void main(String[] args) {

        SalaEstudo s1 = new SalaEstudo("SALA-201", 6);
        verificar("01 Reservar sala disponivel", s1.reservar("Ana") && !s1.isDisponivel()
            && s1.getResponsavel().equals("Ana"));

        verificar("02 Reservar sala ocupada e negado", !s1.reservar("Bruno")
            && s1.getResponsavel().equals("Ana"));

        verificar("03 Liberar sala ocupada", s1.liberar() && s1.isDisponivel()
            && s1.getResponsavel().equals("Nenhum"));

        SalaEstudo s2 = new SalaEstudo("SALA-202", 4);
        verificar("04 Reservar sem aluno e negado", !s2.reservar("") && s2.isDisponivel());

        verificar("05 Aluno so com espacos e negado", !s2.reservar("   ") && s2.isDisponivel());
        verificar("06 Aluno nulo e negado", !s2.reservar(null) && s2.isDisponivel());
        verificar("07 Liberar sala ja disponivel e negado", !s2.liberar());

        SalaEstudo s3 = new SalaEstudo("SALA-203", 4);
        s3.reservar("Ana");
        s3.reservar("Bruno");
        s3.liberar();
        s3.reservar("Carla");
        verificar("08 Contador conta so reservas realizadas (esperado 2)",
            s3.getReservasRealizadas() == 2);

        System.out.println(falhas == 0 ? "Todos os testes passaram." : falhas + " teste(s) falharam.");
    }

    private static void verificar(String nome, boolean ok) {
        System.out.println((ok ? "[PASSOU] " : "[FALHOU] ") + nome);
        if (!ok) {
            falhas++;
        }
    }
}
