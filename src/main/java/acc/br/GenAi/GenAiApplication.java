package acc.br.GenAi;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.ai.chat.model.ChatModel;
import javax.swing.JOptionPane;

@SpringBootApplication
public class GenAiApplication {

    public static void main(String[] args) {
        SpringApplicationBuilder builder = new SpringApplicationBuilder(GenAiApplication.class);
        builder.headless(false);
        ConfigurableApplicationContext context = builder.run(args);


        ChatModel model = (ChatModel) context.getBean("googleGenAiChatModel");
        acc.br.GenAi.repository.HistoricoRepository repository = context.getBean(acc.br.GenAi.repository.HistoricoRepository.class);


        while (true) {
            String prompt = JOptionPane.showInputDialog("Digite a sua pergunta para a IA (ou clique em Cancelar para sair):");


            if (prompt == null) {
                break;
            }


            if (!prompt.trim().isEmpty()) {
                String resposta = model.call(prompt);

                repository.save(new acc.br.GenAi.model.HistoricoChat(prompt, resposta));

                JOptionPane.showMessageDialog(null, "Resposta da IA:\n" + resposta);
            }
        }


    }
}