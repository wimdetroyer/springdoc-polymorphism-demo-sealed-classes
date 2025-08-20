package com.example.demo.model.map;

import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.swagger.v3.oas.annotations.media.DiscriminatorMapping;
import io.swagger.v3.oas.annotations.media.Schema;

@JsonTypeInfo(
    use = JsonTypeInfo.Id.NAME,
    property = "type",
    include = JsonTypeInfo.As.EXISTING_PROPERTY,
    visible = true)
@JsonSubTypes({
    @JsonSubTypes.Type(value = SimpleMapLayer.class, name = "simple"),
    @JsonSubTypes.Type(value = FileMapLayer.class, name = "file")
})
public sealed interface MapLayer permits SimpleMapLayer, FileMapLayer {

    enum MapLayerType {
        @JsonProperty("simple")
        SIMPLE,
        @JsonProperty("file")
        FILE
    }

    @JsonGetter("type")
    MapLayerType type();
}