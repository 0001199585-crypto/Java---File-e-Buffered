package Inventario_de_Laboratorio;

public class Equipamento {

    private int id;
    private String marca;

    public Equipamento(int id, String marca) {
        this.id = id;
        this.marca = marca;
    }

    @Override
    public String toString() {
        return "Equipamento - ID: " + id + " | Marca: " + marca;
    }
}
