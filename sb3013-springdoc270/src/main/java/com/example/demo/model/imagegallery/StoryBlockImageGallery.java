package com.example.demo.model.imagegallery;

import com.example.demo.model.StoryBlock;
import com.example.demo.model.imagegallery.image.ImageOption;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class StoryBlockImageGallery extends StoryBlock {

    private String label;
    private String text;
    private String caption;
    
    @NotNull 
    private ImagesWrapper<ImageOption> images;


}