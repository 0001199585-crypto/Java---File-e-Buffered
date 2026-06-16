package Inventario_de_Laboratorio;

public class Computador extends Equipamento {

    private String processador;
    private String quantidadeMemoria;

    public Computador(int id, String marca,
                      String processador,
                      String quantidadeMemoria) {

        super(id, marca);
        this.processador = processador;
        this.quantidadeMemoria = quantidadeMemoria;
    }

    @Override
    public String toString() {
        return super.toString()
                + " | Processador: " + processador
                + " | Memória: " + quantidadeMemoria;
    }
}