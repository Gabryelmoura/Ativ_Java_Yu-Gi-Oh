package school.sptech;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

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
           carta.getNome(), carta.getElementoCarta(), carta.getTipoCarta(), carta.getQuantEstrelas(), carta.getEfeito(), carta.getAtaque(), carta.getDefesa()
       );

       return carta;
    }
}