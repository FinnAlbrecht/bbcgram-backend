package ch.bbcag.bbcgramm.file;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

@RestController
@RequestMapping("/files")
public class FileController {


    @Value("${file.upload-dir}")
    private Path uploadDir;

    @PostMapping()
    public ResponseEntity<?> upload(@RequestParam("file") MultipartFile file) {
        try {
            String fileId = UUID.randomUUID().toString();
            Files.copy(file.getInputStream(), uploadDir.resolve(fileId + ".png"));
            return ResponseEntity.status(HttpStatus.CREATED).body(new FileUploadResponseDTO(fileId));
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @GetMapping("{id}")
    public Object load(@PathVariable("id") String id) {
        if (!id.matches("[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}"))
            return ResponseEntity.badRequest().build();
        try {
            UrlResource resource = new UrlResource(uploadDir.resolve(id).toUri());
            if (!resource.exists() || !resource.isReadable()) {
                return ResponseEntity.notFound().build();
            }
            return resource;
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }


}
