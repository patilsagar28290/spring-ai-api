package com.example.SpringAIWorkshop.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.SpringAIWorkshop.Service.AudioService;
import com.example.SpringAIWorkshop.Service.ChatService;
import com.example.SpringAIWorkshop.Service.ImageService;

@RestController
public class AiController {
	@Autowired
	ChatService chatService;
	
	@Autowired
	ImageService imageService;
	
	@Autowired
	AudioService audioService;
	
	@GetMapping("/ai-response")
	public String getAiResponse(@RequestParam String userInput) {
		return chatService.getChatResponse(userInput);
	}
	
	@GetMapping("/ai-image")
	public String getAiImageResponse(@RequestParam String userInput) {
		return imageService.generateImage(userInput);
	}
	
	@GetMapping("/ai-audio")
	public String getAiAudioResponse(@RequestParam String userInput) {
		return audioService.generateAudio(userInput);
	}

}
