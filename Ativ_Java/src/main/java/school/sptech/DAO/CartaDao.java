package school.sptech.DAO;

import org.springframework.jdbc.core.JdbcTemplate;
import school.sptech.classes.Carta;

public class CartaDao {
    private final JdbcTemplate jdbcTemplate;

    // Construtor
    public CartaDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // Métodos
    public Carta salvar(Carta carta){
       jdbcTemplate.update(
           "INSERT INTO cartas (nome, elementoCarta, tipoCarta, quantEstrelas, efeito, ataque, defesa) VALUES(?, ?, ?, ?, ?, ?, ?)",
           carta.getNome(), carta.getElementCarta(), carta.getTipoCarta(), carta.getQuantEstrelas(), carta.getEfeito(), carta.getAtaque(), carta.getDefesa()
       );

       return carta;
    }
}