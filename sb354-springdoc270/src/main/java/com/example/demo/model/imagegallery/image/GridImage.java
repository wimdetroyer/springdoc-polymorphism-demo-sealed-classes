package com.example.demo.model.imagegallery.image;

import io.swagger.v3.oas.annotations.media.Schema;

public record GridImage(
    String caption,
    String asset,
    String displayOptions
) implements ImageOption {

}