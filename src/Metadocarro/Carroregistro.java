package Metadocarro;

public class Carroregistro {

    public String placa;
    public String modelo;
    public int horaEntrada;

    public static double valorHora = 5.0;
    public static double faturamentoTotal = 0.0;
    public static int totalVagasOcupadas = 0;
    public static final int LIMITE_VAGAS = 5;

    public Carroregistro(String placa, int horaEntrada, String modelo) {
        this.placa = placa;
        this.horaEntrada = horaEntrada;
        this.modelo = modelo;

        Carroregistro.totalVagasOcupadas++;
    }

    public void registrarSaida(int horaSaida){

        int tempoPermanencia = horaSaida - this.horaEntrada;

        double valorPago = tempoPermanencia * Carroregistro.valorHora;

        Carroregistro.faturamentoTotal += valorPago;

        Carroregistro.totalVagasOcupadas--;

        System.out.println("Carro " + modelo + " (" + placa + ") saiu. Ficou " + tempoPermanencia +
                "h e pagou: R$ " + valorPago);
    }

    public static void exbirResultado(){
        System.out.println(" ------ Relatorio do estacionamento ------");
        System.out.println(totalVagasOcupadas);
        System.out.println(faturamentoTotal);
        System.out.println("--------------------------------------------");
    }

    public static void alterarPrecoHora(double novoValor){
        Carroregistro.valorHora = novoValor;
        System.out.println("Novo valor Registrado para $ " + novoValor);
    }

}
