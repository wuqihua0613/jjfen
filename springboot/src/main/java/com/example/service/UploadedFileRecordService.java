package com.example.service;

import com.example.entity.UploadedFileRecord;
import com.example.exception.CustomException;
import com.example.mapper.UploadedFileRecordMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;

@Service
public class UploadedFileRecordService {

    @Resource
    private UploadedFileRecordMapper uploadedFileRecordMapper;

    public UploadedFileRecord saveRecord(String originalFileName,
                                         String storedFileName,
                                         String absolutePath,
                                         long fileSize,
                                         String contentType) {
        UploadedFileRecord record = new UploadedFileRecord();
        record.setXyrxm(originalFileName);
        record.setHjdz(absolutePath);
        LocalDateTime now = LocalDateTime.now();
        record.setCfsj(now);
        record.setBadw(fileSize);
        record.setZrpcs(0);
        record.setBadwdm(storedFileName);
        record.setQzcslx(contentType != null ? contentType : "application/octet-stream");
        record.setQzcsdm(resolveExtension(originalFileName));
        record.setJlsj(now);
        uploadedFileRecordMapper.insert(record);
        return record;
    }

    public UploadedFileRecord getById(Long id) {
        UploadedFileRecord record = uploadedFileRecordMapper.selectById(id);
        if (record == null) {
            throw new CustomException("file record not found");
        }
        return record;
    }

    public void increaseDownloadCount(Long id) {
        uploadedFileRecordMapper.incrementDownloadCount(id);
    }

    public boolean fileExists(UploadedFileRecord record) {
        return Files.exists(Path.of(record.getHjdz()));
    }

    private String resolveExtension(String originalFileName) {
        if (!StringUtils.hasText(originalFileName)) {
            return "";
        }
        int idx = originalFileName.lastIndexOf('.');
        if (idx != -1 && idx < originalFileName.length() - 1) {
            return originalFileName.substring(idx + 1);
        }
        return "";
    }
}
