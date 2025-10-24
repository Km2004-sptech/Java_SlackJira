package school.sptech;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LeitorCSV {
    public static void main(String[] args) {
        String csvFile = "/home/aluno/Downloads/autobotics-java/etl_autobotics/dados_hardware_kaua.csv";
        String linha;
        String separador = ";";

        try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {
            // Lê e ignora a primeira linha (cabeçalho)
            br.readLine();

            while ((linha = br.readLine()) != null) {
                String[] dados = linha.split(separador, -1); // -1 mantém campos vazios

                if (dados.length < 9) continue; // garante que todas as colunas existam

                try {
                    double cpu = Double.parseDouble(dados[1].trim());
                    double ramUsada = Double.parseDouble(dados[3].trim());
                    double discoUsado = Double.parseDouble(dados[5].trim());

                    if (cpu > 30) {
                        EnviarAlertas.criarTicket("cpu", cpu);
                        System.out.println("Alerta de CPU enviado com sucesso");
                    }
                    if (ramUsada > 90) {
                        EnviarAlertas.criarTicket("ramUsada", ramUsada);
                        System.out.println("Alerta de RAM enviado com sucesso");
                    }
                    if (discoUsado > 95) {
                        EnviarAlertas.criarTicket("discoUsado", discoUsado);
                        System.out.println("Alerta de Disco enviado com sucesso");
                    }

                } catch (NumberFormatException e) {
                    System.out.println("Valor inválido na linha: " + linha);
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
