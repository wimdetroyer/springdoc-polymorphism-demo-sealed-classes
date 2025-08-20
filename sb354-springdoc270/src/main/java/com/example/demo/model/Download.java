package com.example.demo.model;

import lombok.Data;
import java.util.List;

@Data
public class Download {
    private List<StoryBlock> storyBlocks;

    public Download() {}

    public Download(List<StoryBlock> storyBlocks) {
        this.storyBlocks = storyBlocks;
    }
}