package school.sptech.classes;

import school.sptech.exceptions.cartaInexistente;
import school.sptech.exceptions.dadosInvalidos;

import java.util.List;

public class Deck {
    private String nome;
    private Integer quantCartas;
    private List<Carta> cartas;

    public Deck(String nome, Integer quantCartas) {
        this.nome = nome;
        this.quantCartas = quantCartas;
    }

    public void adicionarCarta(Carta carta){
        Carta cartaNova = new Carta(carta.getNome(), carta.getTipoCarta(), carta.getElementCarta(), carta.getQuantEstrelas(), carta.getEfeito(), carta.getAtaque(), carta.getDefesa());
    }

    public Boolean removerCarta(Carta carta){
        if (cartas.contains(carta.getNome())){
            cartas.remove(carta.getNome());
            return true;
        }

        throw new cartaInexistente("A carta: " + carta.getNome() + "não está no deck para ser retirada.");
    }

    public Carta buscarCartaPorNome(String nome){
        Carta cartaCerta = null;

        if (nome == null || cartas == null || cartas.isEmpty()){
            throw new dadosInvalidos("O nome informado contém algum erro.");
        }

        for (Carta carta : cartas) {
            if (carta.getNome().contains(nome)){
                cartaCerta = carta;
            }
        }

        return cartaCerta;
    }

    public List<Carta> listarCartas(){
        if (cartas == null || cartas.isEmpty()){
            throw new cartaInexistente("");
        }

        return cartas;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getQuantCartas() {
        return quantCartas;
    }

    public void setQuantCartas(Integer quantCartas) {
        this.quantCartas = quantCartas;
    }

    @Override
    public String toString() {
        return "Deck{" +
                "nome='" + nome + '\'' +
                ", quantCartas=" + quantCartas +
                '}';
    }
}