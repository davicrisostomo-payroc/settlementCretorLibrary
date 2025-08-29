package org.payroc.SettlementCreator.Models;

import lombok.Getter;

import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileCreator {
    private final String className = "org.payroc.SettlementCreator.Models";
    @Getter
    private String fileName;
    private FileOutputStream fileOutputStream;

    public FileCreator(String fileName, String outputFolder) throws IOException {
        this.fileName = fileName;
        Path path = this.saveFile(outputFolder);
        this.setFileOutputStream(path);
    }
    private void setFileOutputStream(Path path) throws IOException {
        try {
            this.fileOutputStream = new FileOutputStream(path.toString());
        } catch (FileNotFoundException e){
            throw new IOException("Exception on method " + this.className + ".setFileOutputStream(Path path)\n" 
                    + e);
        }
    }
    private Path saveFile(String destinationFolder) throws IOException{
        Path filePath = this.getFilePath(destinationFolder);
        try {
            Files.createFile(filePath);
        } catch (IOException e) {
            throw new IOException("Exception on method " + this.className + 
                    ".saveFile(String destinationFolder, LocalDateTime date)\n" + e);
        }
        return filePath;
    }
    private Path getFilePath(String destinationFolder){
        Path folder = Paths.get(destinationFolder);
        Path filePath = folder.resolve(this.fileName);
        int i = 0;
        while(Files.exists(filePath)) {
            filePath = folder.resolve(this.fileName + "_" + (++i));
        }
        if (i>0) this.fileName = this.fileName + "_" + i;
        return filePath;
    }
    public void writeFile(String fileContent) throws IOException{
        try (ByteArrayOutputStream ms = new ByteArrayOutputStream()) {
            ms.write(fileContent.getBytes());
            ms.writeTo(this.fileOutputStream);
        } catch (IOException e) {
            throw new IOException("Exception on method " + this.className + ".writeFile(String fileContent)\n" + 
                    e);
        }
    }
}
