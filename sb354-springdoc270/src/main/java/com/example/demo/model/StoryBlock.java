package com.example.demo.model;

import com.example.demo.model.imagegallery.StoryBlockImageGallery;
import com.example.demo.model.map.StoryBlockMap;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.Data;

@JsonTypeInfo(
    use = JsonTypeInfo.Id.NAME,
    include = JsonTypeInfo.As.EXISTING_PROPERTY,
    property = "type",
    visible = true)
@JsonSubTypes({
    @JsonSubTypes.Type(value = StoryBlockMap.class, name = "StoryBlockMap"),
    @JsonSubTypes.Type(value = StoryBlockImageGallery.class, name = "StoryBlockImageGallery")
})
@Data
public abstract class StoryBlock {
    private String id;
    private String type;

}