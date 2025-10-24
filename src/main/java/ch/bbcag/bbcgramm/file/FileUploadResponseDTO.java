package ch.bbcag.bbcgramm.file;

public class FileUploadResponseDTO {

    private String id;

    public FileUploadResponseDTO(String id) {
        this.id = id;
    }


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
