package ma.emsi.lahlou.tp2.llm;

import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.service.AiServices;
import jakarta.enterprise.context.Dependent;

import java.io.Serializable;

/**
 * Classe "métier" qui gère l'interface avec l'API du LLM (Gemini) en utilisant LangChain4j.
 * Portée Dependent : l'instance est supprimée en même temps que le backing bean dans lequel elle est injectée.
 * Serializable car le backing bean (portée view) est Serializable.
 */
@Dependent
public class LlmClient implements Serializable {

    /**
     * Le rôle choisi par l'utilisateur pour l'assistant IA.
     */
    private String systemRole;
    /**
     * Assistant (implémenté par LangChain4j) pour les interactions avec le LLM.
     */
    private Assistant assistant;
    /**
     * Mémoire de l'assistant : garde l'historique de la conversation.
     */
    private ChatMemory chatMemory;

    public LlmClient() {
        // Récupère la clé secrète pour l'API de Gemini.
        String cle = System.getenv("GEMINI_KEY");
        if (cle == null) {
            throw new IllegalStateException("La variable d'environnement GEMINI_KEY n'est pas définie.");
        }

        // Modèle qui représente le LLM.
        ChatModel model = GoogleGenAiChatModel.builder()
                .apiKey(cle)
                .modelName("gemini-3.5-flash-lite")
                .build();

        // Assistant, avec une mémoire pour la conversation.
        this.chatMemory = MessageWindowChatMemory.withMaxMessages(20);
        this.assistant = AiServices.builder(Assistant.class)
                .chatModel(model)
                .chatMemory(chatMemory)
                .build();
    }

    /**
     * Met le rôle système. Le contexte change complètement : la mémoire est vidée
     * avant d'y ajouter le rôle système (sous la forme d'un SystemMessage).
     *
     * @param systemRole le rôle système choisi dans la liste déroulante de la page JSF.
     */
    public void setSystemRole(String systemRole) {
        this.systemRole = systemRole;
        this.chatMemory.clear();
        this.chatMemory.add(SystemMessage.from(systemRole));
    }

    /**
     * Envoie une question au LLM et retourne sa réponse.
     *
     * @param question la question de l'utilisateur.
     * @return la réponse du LLM.
     */
    public String envoyerRequete(String question) {
        return this.assistant.chat(question);
    }
}
