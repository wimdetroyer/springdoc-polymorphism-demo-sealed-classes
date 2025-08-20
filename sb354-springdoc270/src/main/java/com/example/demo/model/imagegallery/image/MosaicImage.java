package com.example.demo.model.imagegallery.image;

import io.swagger.v3.oas.annotations.media.Schema;

// @Schema(oneOf = {Void.class}) // Hack to avoid circular reference
public record MosaicImage(
    String caption, 
    String asset, 
    String displayOptions
) implements ImageOption {

}