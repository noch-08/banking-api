package kh.edu.cstad.mbapi.controller;

import org.springframework.core.io.Resource;
import kh.edu.cstad.mbapi.dto.MediaResponse;
import kh.edu.cstad.mbapi.service.MediaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/medias")
@RequiredArgsConstructor
public class MediaController {

    private final MediaService mediaService;

    @PostMapping
    public MediaResponse upload(@RequestPart MultipartFile file) {
        return mediaService.upload(file);
    }

    //upload multi file
    @PostMapping("/batch")
    public List<MediaResponse> uploadMultiple(@RequestPart MultipartFile[] files) {
        return mediaService.uploadMultiple(files);
    }

    //download media by name (name + ext )
    @GetMapping("/download")
    public ResponseEntity<Resource> downloadByName(@RequestParam String name, @RequestParam String ext) {
        return mediaService.downloadByName(name, ext);
    }

    //delete media by name
    @DeleteMapping("/{fileName}")
    public ResponseEntity<Map<String, String>> deleteByName(@PathVariable String fileName) {
        try {
            mediaService.deleteByName(fileName);

            Map<String, String> response = new HashMap<>();
            response.put("message", "File '" + fileName + "' has been deleted");
            response.put("fileName", fileName);

            return ResponseEntity.ok(response);
        } catch (ResponseStatusException e){
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getReason());
            errorResponse.put("fileName", fileName);

            return ResponseEntity.status(e.getStatusCode()).body(errorResponse);
        }
    }

    //get all media file list
    @GetMapping
    public List<String> getAllMediaFiles() {
        return mediaService.getAllFileNames();
    }
}