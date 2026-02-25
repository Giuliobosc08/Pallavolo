import java.util.ArrayList;

public class Campionato {

    private ArrayList<String> squadre = new ArrayList<>();
    private String categoria;

    public Campionato() {
    }

    public ArrayList<String> getSquadre() {
        return squadre;
    }

    public void setSquadre(ArrayList<String> squadre) {
        this.squadre = squadre;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}