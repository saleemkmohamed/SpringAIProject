package com.example.SpringAIProject.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.SpringAIProject.service.AudioService;
import com.example.SpringAIProject.service.ChatService;
import com.example.SpringAIProject.service.ImageService;

@RestController
public class AiController {

	@Autowired
	private ChatService chatService;
	@Autowired
	private AudioService audioService;
	
	@Autowired
	private ImageService imageService;
	
	@GetMapping("/ask")
	public String askAI(@RequestParam String value) {
		return chatService.askAI(value);
	}
	
	@GetMapping("/generate-audio")
	public String generateAudio(@RequestParam String text) {
		return audioService.convertTextToSpeech(text);
	}
	
	@GetMapping("/hello")
	public String hello() {
	return "Hello, from cloud platform!";
		
	}
	
	@GetMapping("/generate-image")
	public String generateImage(@RequestParam String prompt) {
		return imageService.generateImage(prompt);
		
	}
}
