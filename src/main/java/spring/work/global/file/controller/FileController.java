package spring.work.global.file.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import spring.work.global.dto.ApiResponse;
import spring.work.global.file.constant.FileType;
import spring.work.global.file.dto.response.FileUploadResponse;
import spring.work.global.file.service.FileService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/files")
@Tag(name = "/files", description = "파일 업로드 관련 API")
public class FileController {

    private final FileService fileService;

    @Operation(summary = "파일 업로드 API", description = "썸네일/영상 파일을 업로드하고 접근 가능한 URL을 반환합니다.")
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ApiResponse<FileUploadResponse> upload(
            @RequestParam("file") MultipartFile file,
            @RequestParam("type") FileType type) {
        String url = fileService.upload(file, type);
        return ApiResponse.successResponse(FileUploadResponse.from(url));
    }
}
