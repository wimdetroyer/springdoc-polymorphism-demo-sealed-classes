package com.example.demo.controller;

import com.example.demo.model.*;
import com.example.demo.model.imagegallery.StoryBlockImageGallery;
import com.example.demo.model.map.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Arrays;

@RestController
@RequestMapping("/download")
public class DownloadController {

    @Autowired
    private ObjectMapper objectMapper;

    @PutMapping
    public Download processDownload(@RequestBody Download download) {
        try {
            // Serialize Download to JSON
            String jsonString = objectMapper.writeValueAsString(download);
            System.out.println("Original Download serialized to JSON:");
            System.out.println(jsonString);
            
            // Deserialize JSON back to Download
            Download deserializedDownload = objectMapper.readValue(jsonString, Download.class);
            System.out.println("\nDeserialized Download object:");
            System.out.println(objectMapper.writeValueAsString(deserializedDownload));
            
            // Deep equals check
            boolean areEqual = download.equals(deserializedDownload);
            System.out.println("\nDeep equals check (original vs deserialized): " + areEqual);
            
            if (!areEqual) {
                System.out.println("WARNING: Original and deserialized objects are not equal!");
                System.out.println("Original: " + download);
                System.out.println("Deserialized: " + deserializedDownload);
            } else {
                System.out.println("SUCCESS: Original and deserialized objects are identical");
            }
            
            return deserializedDownload;
        } catch (Exception e) {
            throw new RuntimeException("JSON serialization/deserialization failed", e);
        }
    }

}