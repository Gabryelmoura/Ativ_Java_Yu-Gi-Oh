package school.sptech.classes;

public class Carta {
    private String nome;
    private String tipoCarta;
    private String elementCarta;
    private Integer quantEstrelas;
    private String efeito;
    private Integer ataque;
    private Integer defesa;

    public Carta(String nome, String tipoCarta, String elementCarta, Integer quantEstrelas, String efeito, Integer ataque, Integer defesa) {
        this.nome = nome;
        this.tipoCarta = tipoCarta;
        this.elementCarta = elementCarta;
        this.quantEstrelas = quantEstrelas;
        this.efeito = efeito;
        this.ataque = ataque;
        this.defesa = defesa;
    }

    Boolean isMonstro(){
        if (tipoCarta.equalsIgnoreCase("Monstro")){
            return true;
        }

        return false;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipoCarta() {
        return tipoCarta;
    }

    public void setTipoCarta(String tipoCarta) {
        this.tipoCarta = tipoCarta;
    }

    public String getElementCarta() {
        return elementCarta;
    }

    public void setElementCarta(String elementCarta) {
        this.elementCarta = elementCarta;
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

    @Override
    public String toString() {
        return "Carta{" +
                "nome='" + nome + '\'' +
                ", tipoCarta='" + tipoCarta + '\'' +
                ", elementCarta='" + elementCarta + '\'' +
                ", quantEstrelas=" + quantEstrelas +
                ", efeito='" + efeito + '\'' +
                ", ataque=" + ataque +
                ", defesa=" + defesa +
                '}';
    }
}