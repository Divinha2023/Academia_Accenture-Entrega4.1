package acc.br.GenAi.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class HistoricoChat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 1000)
    private String prompt;

    @Column(length = 5000)
    private String resposta;

    private LocalDateTime dataHora = LocalDateTime.now();


    public HistoricoChat() {}
    public HistoricoChat(String prompt, String resposta) {
        this.prompt = prompt;
        this.resposta = resposta;
    }

}