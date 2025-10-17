package com.example.controller;

import cn.hutool.core.io.FileUtil;
import com.example.common.Result;
import com.example.entity.UploadedFileRecord;
import com.example.exception.CustomException;
import com.example.service.UploadedFileRecordService;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * 文件相关操作接口
 */
@RestController
@RequestMapping("/files")
public class FileController {

    private static final String FILE_PATH = System.getProperty("user.dir") + "/files/";

    @Value("${fileBaseUrl}")
    private String fileBaseUrl;

    @Resource
    private UploadedFileRecordService uploadedFileRecordService;

    /**
     * 文件上传
     */
    @PostMapping("/upload")
    public Result upload(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new CustomException("upload file is empty");
        }
        String fileName = System.currentTimeMillis() + "-" + file.getOriginalFilename();
        String realFilePath = FILE_PATH + fileName;
        try {
            if (!FileUtil.isDirectory(FILE_PATH)) {
                FileUtil.mkdir(FILE_PATH);
            }
            FileUtil.writeBytes(file.getBytes(), realFilePath);
        } catch (IOException e) {
            throw new CustomException("failed to store file on disk");
        }
        UploadedFileRecord record = uploadedFileRecordService.saveRecord(
                file.getOriginalFilename(),
                fileName,
                realFilePath,
                file.getSize(),
                file.getContentType()
        );
        String url = fileBaseUrl + "/files/download/" + record.getId();
        return Result.success(url);
    }

    /**
     * 文件下载
     */
    @GetMapping("/download/{id}")
    public void download(@PathVariable Long id, HttpServletResponse response) {
        UploadedFileRecord record = uploadedFileRecordService.getById(id);
        if (!uploadedFileRecordService.fileExists(record)) {
            throw new CustomException("file copy not found");
        }
        response.setHeader("Content-Disposition",
                "attachment;filename=" + URLEncoder.encode(record.getXyrxm(), StandardCharsets.UTF_8));
        try {
            byte[] bytes = FileUtil.readBytes(record.getHjdz());
            ServletOutputStream os = response.getOutputStream();
            os.write(bytes);
            os.flush();
            os.close();
            uploadedFileRecordService.increaseDownloadCount(id);
        } catch (IOException e) {
            throw new CustomException("failed to stream file");
        }
    }
}
