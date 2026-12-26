package spring.work.global.file.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import spring.work.global.constant.ExceptionCode;
import spring.work.global.exception.BusinessException;
import spring.work.global.file.FileStorageProperties;
import spring.work.global.file.constant.FileType;
import spring.work.global.file.service.FileService;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class FileServiceImpl implements FileService {

    private final FileStorageProperties fileStorageProperties;

    @Override
    public String upload(MultipartFile file, FileType type) {
        validate(file, type);

        String filename = UUID.randomUUID() + extensionOf(file);
        Path directory = Path.of(fileStorageProperties.getDirectory(type));

        try {
            Files.createDirectories(directory);
            file.transferTo(directory.resolve(filename));
        } catch (IOException e) {
            log.error("파일 업로드 실패. filename={}", filename, e);
            throw new BusinessException(ExceptionCode.FILE_UPLOAD_FAILED);
        }

        return fileStorageProperties.getBaseUrl() + "/" + type.getDirectory() + "/" + filename;
    }

    private void validate(MultipartFile file, FileType type) {
        if (file == null || file.isEmpty()) {
            throw new BusinessException(ExceptionCode.EMPTY_FILE);
        }
        if (!type.getAllowedContentTypes().contains(file.getContentType())) {
            throw new BusinessException(ExceptionCode.UNSUPPORTED_FILE_TYPE);
        }
        if (file.getSize() > type.getMaxSize()) {
            throw new BusinessException(ExceptionCode.FILE_SIZE_EXCEEDED);
        }
    }

    private String extensionOf(MultipartFile file) {
        String name = file.getOriginalFilename();
        if (name == null || !name.contains(".")) {
            return "";
        }
        return name.substring(name.lastIndexOf("."));
    }
}
