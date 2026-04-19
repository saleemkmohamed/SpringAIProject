package com.example.SpringAIProject.service;

import org.springframework.ai.openai.OpenAiAudioSpeechModel;
import org.springframework.stereotype.Service;
import java.io.FileOutputStream;
import java.io.IOException;

import org.springframework.ai.audio.tts.TextToSpeechPrompt;
import org.springframework.ai.audio.tts.TextToSpeechResponse;
import org.springframework.ai.openai.OpenAiAudioSpeechOptions;
import org.springframework.ai.openai.api.OpenAiAudioApi;

@Service
public class AudioService {

	
	private final OpenAiAudioSpeechModel audioModel;
	public AudioService(OpenAiAudioSpeechModel audioModel) {
		this.audioModel = audioModel;
	}
	
public String convertTextToSpeech(String text) {
		
		OpenAiAudioSpeechOptions options = OpenAiAudioSpeechOptions.builder()
				.model("gpt-4o-mini-tts")
				.voice(OpenAiAudioApi.SpeechRequest.Voice.SHIMMER)
				.responseFormat(OpenAiAudioApi.SpeechRequest.AudioResponseFormat.MP3)
				.speed(1.0)
				.build();
		
		
		TextToSpeechPrompt speechPrompt = new TextToSpeechPrompt(text, options);
		TextToSpeechResponse response = audioModel.call(speechPrompt);
		
		byte[] audio = response.getResult().getOutput();
		
		//convert byte array to mp3 file
		try (FileOutputStream f = new FileOutputStream("voice.mp3")) {
			f.write(audio);
			System.out.println("Audio file saved as output.mp3");
		} catch (IOException e) {
			e.printStackTrace();
		}
		return "Audio generation successful. Check mp3 file.";
	}
}
