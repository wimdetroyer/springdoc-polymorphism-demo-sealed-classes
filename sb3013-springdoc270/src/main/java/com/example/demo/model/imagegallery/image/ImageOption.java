package com.example.demo.model.imagegallery.image;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;


public sealed interface ImageOption 
    permits LogoImage, MosaicImage, SliderImage, GridImage, ComparisonImage {
}