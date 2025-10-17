CREATE TABLE IF NOT EXISTS uploaded_file_record (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    xyrxm VARCHAR(255) NOT NULL COMMENT '原始文件名',
    hjdz VARCHAR(512) NOT NULL COMMENT '本地存储路径',
    cfsj DATETIME NOT NULL COMMENT '文件创建时间/上传时间',
    badw BIGINT NOT NULL COMMENT '文件大小（字节）',
    zrpcs INT NOT NULL DEFAULT 0 COMMENT '下载次数',
    badwdm VARCHAR(255) NOT NULL COMMENT '存储文件名',
    qzcslx VARCHAR(128) NOT NULL COMMENT '文件类型(MIME)',
    qzcsdm VARCHAR(64) NOT NULL COMMENT '文件扩展名',
    jlsj DATETIME NOT NULL COMMENT '记录写入时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
