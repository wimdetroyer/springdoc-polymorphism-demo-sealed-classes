package com.example.demo.model.imagegallery.image;

import io.swagger.v3.oas.annotations.media.Schema;

// @Schema(oneOf = {Void.class}) // Hack to avoid circular reference
public record LogoImage(
    String asset, 
    String website
) implements ImageOption {

}