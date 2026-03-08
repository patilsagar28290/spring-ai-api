package com.example.SpringAIWorkshop.Service;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

	 ChatModel chatModel;

	    public ChatService(ChatModel chatModel) {
	        this.chatModel = chatModel;
	    }

	    public String getChatResponse(String userInput) {
	        ChatResponse response = chatModel.call(
	        		new Prompt(
	        				userInput, 
	        				OpenAiChatOptions
	        				.builder()
	        				.model("gpt-5.1")
	        				.maxCompletionTokens(2000)
	        				.temperature(0.7)	
	        				.build()
	        				)
	        		);
	        
	        System.out.println("ChatModel Response: " + response.getResult().getOutput().getText());
	        return response.getResult().getOutput().getText();
	    }
}
