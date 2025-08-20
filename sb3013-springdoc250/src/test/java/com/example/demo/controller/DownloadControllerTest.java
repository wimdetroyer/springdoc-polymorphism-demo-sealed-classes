package com.example.demo.controller;

import com.example.demo.model.*;
import com.example.demo.model.imagegallery.*;
import com.example.demo.model.imagegallery.image.*;
import com.example.demo.model.map.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class DownloadControllerTest {

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private DownloadController downloadController;

    @Test
    public void testJsonSerializationRoundTrip() throws Exception {
        // Create a complex Download with polymorphic structures
        Download originalDownload = createComplexDownload();

        // Serialize to JSON
        String jsonString = objectMapper.writeValueAsString(originalDownload);
        assertNotNull(jsonString);
        assertFalse(jsonString.isEmpty());

        // Deserialize back to Download
        Download deserializedDownload = objectMapper.readValue(jsonString, Download.class);
        assertNotNull(deserializedDownload);

        // Serialize both objects again to compare them as JSON strings
        String originalJson = objectMapper.writeValueAsString(originalDownload);
        String deserializedJson = objectMapper.writeValueAsString(deserializedDownload);

        // Verify they are identical
        assertEquals(originalJson, deserializedJson);
        
        // Deep equals check on the objects themselves
        assertEquals(originalDownload, deserializedDownload, "Original and deserialized Download objects should be deeply equal");

        // Additional verification - check specific polymorphic content
        assertEquals(originalDownload.getStoryBlocks().size(), deserializedDownload.getStoryBlocks().size());
        
        // Test StoryBlockMap
        StoryBlock firstBlock = deserializedDownload.getStoryBlocks().get(0);
        assertInstanceOf(StoryBlockMap.class, firstBlock);
        StoryBlockMap mapBlock = (StoryBlockMap) firstBlock;
        assertEquals("StoryBlockMap", mapBlock.getType());
        assertEquals("Map Label", mapBlock.getLabel());

        // Test StoryBlockImageGallery
        StoryBlock secondBlock = deserializedDownload.getStoryBlocks().get(1);
        assertInstanceOf(StoryBlockImageGallery.class, secondBlock);
        StoryBlockImageGallery galleryBlock = (StoryBlockImageGallery) secondBlock;
        assertEquals("StoryBlockImageGallery", galleryBlock.getType());
        assertEquals("Gallery Label", galleryBlock.getLabel());
    }

    @Test
    public void testControllerProcessDownload() throws Exception {
        // Create test data
        Download testDownload = createComplexDownload();

        // Process through controller
        Download result = downloadController.processDownload(testDownload);

        // Verify the result is not null and maintains structure
        assertNotNull(result);
        assertEquals(testDownload.getStoryBlocks().size(), result.getStoryBlocks().size());
        
        // Verify polymorphic types are preserved
        assertEquals("StoryBlockMap", result.getStoryBlocks().get(0).getType());
        assertEquals("StoryBlockImageGallery", result.getStoryBlocks().get(1).getType());
    }

    private Download createComplexDownload() {
        // Create SimpleMapLayer with pins
        List<SimpleMapLayer.Pin> pins = Arrays.asList(
            new SimpleMapLayer.Pin("Pin 1", new SimpleMapLayer.Coordinates(50.8503, 4.3517)),
            new SimpleMapLayer.Pin("Pin 2", new SimpleMapLayer.Coordinates(51.2194, 4.4025))
        );
        SimpleMapLayer simpleLayer = new SimpleMapLayer(pins, "simple display options");

        // Create FileMapLayer
        FileMapLayer fileLayer = new FileMapLayer("http://example.com/geodata", "GeoJSON", "file display options");

        // Create StoryBlockMap
        StoryBlockMap mapStoryBlock = new StoryBlockMap();
        mapStoryBlock.setId("map-1");
        mapStoryBlock.setType("StoryBlockMap");
        mapStoryBlock.setLabel("Map Label");
        mapStoryBlock.setText("Map description text");
        mapStoryBlock.setMapLayers(Arrays.asList(simpleLayer, fileLayer));
        mapStoryBlock.setCaption("Map caption");

        // Create LogoImage
        LogoImage logoImage = new LogoImage("logo display options", "http://example.com/logo.png");

        // Create MosaicImage
        MosaicImage mosaicImage = new MosaicImage("Mosaic Caption", "http://example.com/mosaic.jpg", "mosaic display options");

        // Create ImagesWrapper instances
        ImagesWrapper.LogoWrapper logoWrapper = new ImagesWrapper.LogoWrapper(List.of(logoImage));
        ImagesWrapper.MosaicWrapper mosaicWrapper = new ImagesWrapper.MosaicWrapper(List.of(mosaicImage));

        // Create StoryBlockImageGallery
        StoryBlockImageGallery galleryStoryBlock = new StoryBlockImageGallery();
        galleryStoryBlock.setId("gallery-1");
        galleryStoryBlock.setType("StoryBlockImageGallery");
        galleryStoryBlock.setLabel("Gallery Label");
        galleryStoryBlock.setText("Gallery description text");
        // Unchecked cast is safe because LogoWrapper implements ImagesWrapper<LogoImage> and LogoImage extends ImageOption
        galleryStoryBlock.setImages((ImagesWrapper) logoWrapper);
        galleryStoryBlock.setCaption("Gallery caption");

        // Create Download with both story blocks
        return new Download(Arrays.asList(mapStoryBlock, galleryStoryBlock));
    }
}