package acc.br.GenAi.repository;

import acc.br.GenAi.model.HistoricoChat;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HistoricoRepository extends JpaRepository<HistoricoChat, Long> {}