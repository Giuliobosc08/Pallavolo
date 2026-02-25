import java.util.ArrayList;

public class Squadra {

    private int identificativoNumerico;
    private String nome;
    private ArrayList<String> giocatori = new ArrayList<>();

    public Squadra() {
    }

    public int getIdentificativoNumerico() {
        return identificativoNumerico;
    }

    public void setIdentificativoNumerico(int identificativoNumerico) {
        this.identificativoNumerico = identificativoNumerico;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public ArrayList<String> getGiocatori() {
        return giocatori;
    }

    public void setGiocatori(ArrayList<String> giocatori) {
        this.giocatori = giocatori;
    }
}