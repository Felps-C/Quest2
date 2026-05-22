import java.io.FileWriter;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {
        System.out.println("Estufa");
        for (int i = 1; i <= 5; i++) {
            System.out.println("\nLeitura " + i + " ---");
            verificarEstufa();
        }
    }
    public static void verificarEstufa() {
        String mensagemLog = "";
        try {
            double tempAtual = lerSensor();
            System.out.println("Temperatura recebida: " + tempAtual + " °C");
            if (tempAtual >= 999.0 || tempAtual <= -500.0) {
                throw new LeituraInconsistente("Sensor enviou valor impossível!");
            }
            if (tempAtual > 35.0) {
                System.out.println("temperatura alta, ligando o ventilador");
                ligarVentilador();
                mensagemLog = "o ventilador foi ligado Temp: " + tempAtual;
            }
            else if (tempAtual < 10.0) {
                System.out.println("temperatura baixa ligando o aquecedor");
                ligarAquecedor();
                mensagemLog = "aquecedor ligado, Temp: " + tempAtual;
            }
            else {
                System.out.println("a temperatura esta boa nenhuma ação feita.");
                mensagemLog = "temperatura normal Temp: " + tempAtual;
            }
        } catch (LeituraInconsistente erroSensor) {
            System.out.println("ERRO: " + erroSensor.getMessage());
            mensagemLog = "Erro no Sensor: " + erroSensor.getMessage();
        } catch (FalhaNoAtuador erroMotor) {
            System.out.println("ERRO: " + erroMotor.getMessage());
            mensagemLog = "Erro no Equipamento: " + erroMotor.getMessage();
        } finally {
            System.out.println("Gravando no arquivo de log");
            salvarLog(mensagemLog);
        }
    }
    public static double lerSensor() {
        int sorteio = (int) (Math.random() * 10);
        if (sorteio == 0) return 999.0;
        if (sorteio == 1) return -500.0;
        return Math.round(Math.random() * 50.0);
    }
    public static void ligarVentilador() throws FalhaNoAtuador {
        if (Math.random() < 0.3) {
            throw new FalhaNoAtuador("Ventilador travou e não ligou");
        }
        System.out.println("Ventilador ligado");
    }
    public static void ligarAquecedor() throws FalhaNoAtuador {
        if (Math.random() < 0.3) {
            throw new FalhaNoAtuador("Aquecedor queimou a resistência");
        }
        System.out.println("Aquecedor ligado");
    }
    public static void salvarLog(String texto) {
        try {
            FileWriter arquivo = new FileWriter("log_da_estufa.txt", true);
            arquivo.write(texto + "\n");
            arquivo.close();
        } catch (IOException e) {
            System.out.println("deu erro na hora de salvar o arquivo de log: " + e.getMessage());
        }
    }
}