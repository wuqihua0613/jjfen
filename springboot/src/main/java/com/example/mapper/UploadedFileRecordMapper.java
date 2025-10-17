package com.example.mapper;

import com.example.entity.UploadedFileRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UploadedFileRecordMapper {

    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(UploadedFileRecord record);

    UploadedFileRecord selectById(@Param("id") Long id);

    void incrementDownloadCount(@Param("id") Long id);
}
