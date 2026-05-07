package acc.br.GenAi.controller;

import acc.br.GenAi.model.HistoricoChat;
import acc.br.GenAi.repository.HistoricoRepository;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

    private final ChatModel chatModel;

    @Autowired
    private HistoricoRepository repository;


    public ChatController(@Qualifier("googleGenAiChatModel") ChatModel chatModel) {
        this.chatModel = chatModel;
    }

    @GetMapping("/q")
    public String gerarResposta(@RequestParam(value = "message") String message) {
        String resposta = chatModel.call(message);
        repository.save(new HistoricoChat(message, resposta));
        return resposta;
    }
}