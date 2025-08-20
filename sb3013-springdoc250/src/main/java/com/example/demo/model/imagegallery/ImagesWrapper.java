package com.example.demo.model.imagegallery;

import com.example.demo.model.imagegallery.image.*;
import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

@JsonTypeInfo(
    use = JsonTypeInfo.Id.NAME,
    property = "type",
    include = JsonTypeInfo.As.EXISTING_PROPERTY,
    visible = true)
@JsonSubTypes({
    @JsonSubTypes.Type(value = ImagesWrapper.LogoWrapper.class, name = "LOGO"),
    @JsonSubTypes.Type(value = ImagesWrapper.MosaicWrapper.class, name = "IMAGE_MOSAIC"),
    @JsonSubTypes.Type(value = ImagesWrapper.SliderWrapper.class, name = "IMAGE_SLIDER"),
    @JsonSubTypes.Type(value = ImagesWrapper.GridWrapper.class, name = "IMAGE_GRID"),
    @JsonSubTypes.Type(value = ImagesWrapper.ComparisonWrapper.class, name = "IMAGE_COMPARISON")
})
public sealed interface ImagesWrapper<T extends ImageOption> {

    enum GalleryImageType {
        @JsonProperty("LOGO")
        LOGO,
        @JsonProperty("IMAGE_MOSAIC")
        IMAGE_MOSAIC,
        @JsonProperty("IMAGE_SLIDER")
        IMAGE_SLIDER,
        @JsonProperty("IMAGE_GRID")
        IMAGE_GRID,
        @JsonProperty("IMAGE_COMPARISON")
        IMAGE_COMPARISON
    }

    @JsonGetter("type")
    GalleryImageType type();

    @JsonGetter("data")
//    @Schema(
//        oneOf = {
//            LogoImage.class,
//            MosaicImage.class,
//            SliderImage.class,
//            GridImage.class,
//            ComparisonImage.class
//        })
    List<T> data();

    record LogoWrapper(@NotEmpty List<LogoImage> data) implements ImagesWrapper<LogoImage> {
        public GalleryImageType type() {
            return GalleryImageType.LOGO;
        }
    }

    record MosaicWrapper(@NotEmpty List<MosaicImage> data) implements ImagesWrapper<MosaicImage> {
        public GalleryImageType type() {
            return GalleryImageType.IMAGE_MOSAIC;
        }
    }

    record SliderWrapper(@NotEmpty List<SliderImage> data) implements ImagesWrapper<SliderImage> {
        public GalleryImageType type() {
            return GalleryImageType.IMAGE_SLIDER;
        }
    }

    record GridWrapper(@NotEmpty List<GridImage> data) implements ImagesWrapper<GridImage> {
        public GalleryImageType type() {
            return GalleryImageType.IMAGE_GRID;
        }
    }

    record ComparisonWrapper(@NotEmpty List<ComparisonImage> data) 
        implements ImagesWrapper<ComparisonImage> {
        public GalleryImageType type() {
            return GalleryImageType.IMAGE_COMPARISON;
        }
    }
}