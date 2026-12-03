package school.sptech;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Gatherer;

public class Deck {
    private String nome;
    //private Integer quantCartas;
    private List<Carta> cartas;

    // Construtor
    /*public Deck(String nome, Integer quantCartas, List<Carta> cartas) {
        this.nome = nome;
        this.quantCartas = quantCartas;
        this.cartas = cartas;
    }*/

    public Deck(String nome) {
        this.nome = nome;
    }

    // Métodos
    public void adicionarCarta(Carta carta){
        cartas.add(carta);
    }

    // Getters e Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    /*
    public Integer getQuantCartas() {
        return quantCartas;
    }

    public void setQuantCartas(Integer quantCartas) {
        this.quantCartas = quantCartas;
    }
     */

    public List<Carta> getCartas() {
        return cartas;
    }

    public void setCartas(List<Carta> cartas) {
        this.cartas = cartas;
    }


    // To String
    @Override
    public String toString() {
        return "Deck{" +
                "nome='" + nome + '\'' +
                ", cartas=" + cartas +
                '}';
    }
}