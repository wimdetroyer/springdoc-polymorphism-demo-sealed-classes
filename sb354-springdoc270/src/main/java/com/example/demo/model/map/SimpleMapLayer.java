package com.example.demo.model.map;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

public record SimpleMapLayer(
    List<Pin> items,
    String displayOptions
) implements MapLayer {

    public MapLayerType type() {
        return MapLayerType.SIMPLE;
    }

    public record Pin(String name, Coordinates coordinates) {}

    public record Coordinates(double lat, double lon) {}
}