package com.example.demo.model.imagegallery.image;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

// @Schema(oneOf = {Void.class}) // Hack to avoid circular reference
public record ComparisonImage(
    String displayOptions,
    List<ComparisonColumn> data
) implements ImageOption {

    public record ComparisonColumn(
        String title,
        String asset
    ) {}
}