package Exportacao_de_Usuarios;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class main {
    public static void main(String[] args) {

            List<Usuario> usuarios = new ArrayList<>();

            usuarios.add(new Usuario("Daniel", "daniel@gmail.com", 18));
            usuarios.add(new Usuario("Maria", "maria@gmail.com", 22));
            usuarios.add(new Usuario("Joao", "joao@gmail.com", 30));
            usuarios.add(new Usuario("Ana", "ana@gmail.com", 25));

            try {
                FileWriter fw = new FileWriter("usuarios.csv");
                BufferedWriter bw = new BufferedWriter(fw);

                for (Usuario u : usuarios) {
                    bw.write(u.getNome() + ";" +
                            u.getEmail() + ";" +
                            u.getIdade());
                    bw.newLine();
                }

                bw.close();

                System.out.println("Arquivo usuarios.csv criado com sucesso!");

            } catch (IOException e) {
                System.out.println("Erro ao salvar arquivo: " + e.getMessage());
            }

            List<Usuario> usuariosImportados = new ArrayList<>();

            try {
                FileReader fr = new FileReader("usuarios.csv");
                BufferedReader br = new BufferedReader(fr);

                String linha;

                while ((linha = br.readLine()) != null) {

                    String[] dados = linha.split(";");

                    String nome = dados[0];
                    String email = dados[1];
                    int idade = Integer.parseInt(dados[2]);

                    Usuario usuario = new Usuario(nome, email, idade);

                    usuariosImportados.add(usuario);
                }

                br.close();

            } catch (IOException e) {
                System.out.println("Erro ao ler arquivo: " + e.getMessage());
            }

            System.out.println("\nUsuários importados:");

            for (Usuario u : usuariosImportados) {
                u.exibirInfo();
            }
        }
    }