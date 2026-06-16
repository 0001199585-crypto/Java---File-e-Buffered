package Inventario_de_Laboratorio;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

            List<Equipamento> lista = new ArrayList<>();

            try {

                FileReader fr = new FileReader("entrada_inventario.txt");
                BufferedReader br = new BufferedReader(fr);

                BufferedWriter relatorio =
                        new BufferedWriter(
                                new FileWriter("relatorio_valido.txt"));

                BufferedWriter erros =
                        new BufferedWriter(
                                new FileWriter("log_erros.txt"));

                String linha;

                while ((linha = br.readLine()) != null) {

                    try {

                        String[] dados = linha.split(",");

                        if (dados[0].equals("E")) {

                            Equipamento e =
                                    new Equipamento(
                                            Integer.parseInt(dados[1]),
                                            dados[2]);

                            lista.add(e);

                        } else if (dados[0].equals("C")) {

                            Computador c =
                                    new Computador(
                                            Integer.parseInt(dados[1]),
                                            dados[2],
                                            dados[3],
                                            dados[4]);

                            lista.add(c);

                        } else {

                            throw new Exception("Tipo inválido");
                        }

                    } catch (Exception e) {

                        erros.write("Linha inválida: " + linha);
                        erros.newLine();
                    }
                }

                for (Equipamento e : lista) {
                    relatorio.write(e.toString());
                    relatorio.newLine();
                }

                br.close();
                relatorio.close();
                erros.close();

                System.out.println("Arquivos gerados com sucesso!");

            } catch (IOException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }