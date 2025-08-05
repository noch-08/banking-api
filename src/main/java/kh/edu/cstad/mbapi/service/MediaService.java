package kh.edu.cstad.mbapi.service;

import kh.edu.cstad.mbapi.dto.MediaResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.core.io.Resource;

import java.util.List;

public interface MediaService {

    /**
     * Upload single file
     * @param file from HTTP requestion
     * @return MediaResponse
     */
    MediaResponse upload(MultipartFile file);
    List<MediaResponse> uploadMultiple(MultipartFile[] files);
    ResponseEntity<Resource> downloadByName(String name, String ext);

    void deleteByName(String fileName);

    List<String> getAllFileNames();
}