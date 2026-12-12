package com.github.maazapan.katsuChisel.utils.file.type;

public enum FileType {

    CONFIG ("config.yml"),
    BLOCKS("blocks.yml");

    private final String fileName;

    FileType(String fileName) {
        this.fileName = fileName;
    }

    public String getFileName() {
        return fileName;
    }
}
