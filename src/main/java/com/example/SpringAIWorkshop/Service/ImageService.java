package com.example.SpringAIWorkshop.Service;

import java.util.Objects;

import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.openai.OpenAiImageModel;
import org.springframework.ai.openai.OpenAiImageOptions;
import org.springframework.stereotype.Service;

@Service
public class ImageService {
    private final OpenAiImageModel imageModel;

    public ImageService(OpenAiImageModel imageModel) {
        this.imageModel = Objects.requireNonNull(imageModel, "imageModel must not be null");
    }

    public String generateImage(String prompt) {
        Objects.requireNonNull(prompt, "prompt must not be null");

        OpenAiImageOptions options = OpenAiImageOptions.builder()
                .model("dall-e-3")
                .N(1)
                .quality("hd")
                .height(1024)
                .width(1024)
                .build();

        return imageModel.call(new ImagePrompt(prompt, options)).getResult().getOutput().getUrl();
    }
}