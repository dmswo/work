package spring.work.global.file.service;

import org.springframework.web.multipart.MultipartFile;
import spring.work.global.file.constant.FileType;

public interface FileService {
    String upload(MultipartFile file, FileType type);
}
