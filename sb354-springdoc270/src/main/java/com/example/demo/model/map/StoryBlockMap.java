package com.example.demo.model.map;

import com.example.demo.model.StoryBlock;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
public class StoryBlockMap extends StoryBlock {

    private String label;
    private String text;
    @Schema(description = "The different map layers.")
    private List<MapLayer> mapLayers;
    private String caption;

}