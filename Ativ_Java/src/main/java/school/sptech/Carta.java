package school.sptech;

public class Carta {
    private String nome;
    private String elementoCarta;
    private String tipoCarta;
    private Integer quantEstrelas;
    private String efeito;
    private Integer ataque;
    private Integer defesa;

    // Construtor
    public Carta(String nome, String elementoCarta, String tipoCarta, Integer quantEstrelas, String efeito, Integer ataque, Integer defesa) {
        this.nome = nome;
        this.elementoCarta = elementoCarta;
        this.tipoCarta = tipoCarta;
        this.quantEstrelas = quantEstrelas;
        this.efeito = efeito;
        this.ataque = ataque;
        this.defesa = defesa;
    }

    // Getters e Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getElementoCarta() {
        return elementoCarta;
    }

    public void setElementoCarta(String elementoCarta) {
        this.elementoCarta = elementoCarta;
    }

    public String getTipoCarta() {
        return tipoCarta;
    }

    public void setTipoCarta(String tipoCarta) {
        this.tipoCarta = tipoCarta;
    }

    public Integer getQuantEstrelas() {
        return quantEstrelas;
    }

    public void setQuantEstrelas(Integer quantEstrelas) {
        this.quantEstrelas = quantEstrelas;
    }

    public String getEfeito() {
        return efeito;
    }

    public void setEfeito(String efeito) {
        this.efeito = efeito;
    }

    public Integer getAtaque() {
        return ataque;
    }

    public void setAtaque(Integer ataque) {
        this.ataque = ataque;
    }

    public Integer getDefesa() {
        return defesa;
    }

    public void setDefesa(Integer defesa) {
        this.defesa = defesa;
    }

    // To String
    @Override
    public String toString() {
        return "Carta{" +
                "nome='" + nome + '\'' +
                ", elementoCarta='" + elementoCarta + '\'' +
                ", tipoCarta='" + tipoCarta + '\'' +
                ", quantEstrelas=" + quantEstrelas +
                ", efeito='" + efeito + '\'' +
                ", ataque=" + ataque +
                ", defesa=" + defesa +
                '}';
    }
}