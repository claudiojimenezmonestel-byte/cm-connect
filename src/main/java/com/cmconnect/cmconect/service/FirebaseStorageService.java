package com.cmconnect.cmconect.service;

import com.google.cloud.storage.BlobId;
import com.google.cloud.storage.BlobInfo;
import com.google.cloud.storage.Storage;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.util.concurrent.TimeUnit;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class FirebaseStorageService {

    @Value("${firebase.bucket.name}")
    private String bucketName;
    @Value("${firebase.storage.path}")
    private String storagePath;

    private final ObjectProvider<Storage> storageProvider;

    public FirebaseStorageService(ObjectProvider<Storage> storageProvider) {
        this.storageProvider = storageProvider;
    }

    public String uploadImage(MultipartFile localFile, String folder, Integer id) throws IOException {
        Storage storage = storageProvider.getIfAvailable();
        if (storage == null) {
            throw new IOException("La carga de imágenes está desactivada en esta instalación.");
        }
        if (bucketName.isBlank()) {
            throw new IOException("Configurá FIREBASE_BUCKET para cargar imágenes.");
        }

        String originalName = localFile.getOriginalFilename();
        String fileExtension = "";
        if (originalName != null && originalName.contains(".")) {
            fileExtension = originalName.substring(originalName.lastIndexOf("."));
        }
        String fileName = "img" + String.format("%014d", id) + fileExtension;

        File tempFile = File.createTempFile("upload-", ".tmp");
        try (FileOutputStream fos = new FileOutputStream(tempFile)) {
            fos.write(localFile.getBytes());
        }

        try {
            BlobId blobId = BlobId.of(bucketName, storagePath + "/" + folder + "/" + fileName);
            String mimeType = Files.probeContentType(tempFile.toPath());
            BlobInfo blobInfo = BlobInfo.newBuilder(blobId)
                    .setContentType(mimeType != null ? mimeType : "media").build();
            storage.create(blobInfo, Files.readAllBytes(tempFile.toPath()));
            return storage.signUrl(blobInfo, 1825, TimeUnit.DAYS).toString();
        } finally {
            if (tempFile.exists()) tempFile.delete();
        }
    }
}
