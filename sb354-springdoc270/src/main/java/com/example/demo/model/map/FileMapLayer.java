package com.example.demo.model.map;

import io.swagger.v3.oas.annotations.media.Schema;

public record FileMapLayer(
    String geodataUrl,
    String dataType,
    String displayOptions
) implements MapLayer {

    public MapLayerType type() {
        return MapLayerType.FILE;
    }
}