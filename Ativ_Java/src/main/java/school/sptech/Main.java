package school.sptech;

import school.sptech.DAO.CartaDao;
import school.sptech.classes.Carta;
import school.sptech.classes.Deck;

public class Main {
    static void main() {
        Conexao conexao = new Conexao();
        CartaDao cd1 = new CartaDao(conexao.getJdbcTemplate());

        Carta c1 = new Carta("Bubbleman", "Monstro", "Água", 4, "Se esta for a única carta na sua mão , você pode Invocá-la por Invocação-Especial (da sua mão ). Quando esta carta for Invocada : você pode comprar 2 cartas. Você não pode controlar nenhuma outra carta e não pode ter cartas na sua mão para ativar e resolver este efeito .", 800, 1200);

        Carta c2 = new Carta("Avian", "Vento", "Monstro", 3,"", 1000, 1000);

        Deck d1 = new Deck("Herói do elemento");


        cd1.salvar(c1);
        cd1.salvar(c2);
    }
}
