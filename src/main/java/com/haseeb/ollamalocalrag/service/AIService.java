package com.haseeb.ollamalocalrag.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.TextReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AIService {

    private final ChatClient chatClient;
    private final VectorStore vectorStore;

    @Value("classpath:/data/sample.txt")
    private Resource simpleText;


    public AIService(ChatClient chatClient, VectorStore vectorStore) {
        this.chatClient = chatClient;
        this.vectorStore = vectorStore;
    }

    public VectorStore getVectorStore() {
        TextReader textReader = new TextReader(simpleText);
        textReader.getCustomMetadata().put("filename", "sample.txt");

        List<Document> documents0 = textReader.get();

        List<Document> documents = new TokenTextSplitter().split(documents0);
        vectorStore.add(documents);
        return vectorStore;
    }
}
