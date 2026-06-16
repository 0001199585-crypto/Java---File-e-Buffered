package Diario_de_Jogos;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class DiarioJogos {

    public static void salvarJogos() {
        try {
            FileWriter fw = new FileWriter("meus_jogos.txt");
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write("Minecraft");
            bw.newLine();

            bw.write("Free Fire");
            bw.newLine();

            bw.write("GTA V");
            bw.newLine();

            bw.write("Valorant");
            bw.newLine();

            bw.write("League of Legends");
            bw.newLine();

            bw.close();

            System.out.println("Jogos salvos com sucesso!");

        } catch (IOException e) {
            System.out.println("Erro ao salvar os jogos: " + e.getMessage());
        }
    }

    public static void lerJogos() {
        try {
            FileReader fr = new FileReader("meus_jogos.txt");
            BufferedReader br = new BufferedReader(fr);

            String linha;

            System.out.println("\nJogos registrados:");

            while ((linha = br.readLine()) != null) {
                System.out.println(linha);
            }

            br.close();

        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        salvarJogos();
        lerJogos();
    }
}