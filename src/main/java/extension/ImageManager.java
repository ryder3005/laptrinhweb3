package extension;

import io.github.cdimascio.dotenv.Dotenv;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.Part;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
@MultipartConfig(
        fileSizeThreshold = 1024 * 1024,  // 1 MB
        maxFileSize = 1024 * 1024 * 10,   // 10 MB
        maxRequestSize = 1024 * 1024 * 15 // 15 MB
)
public class ImageManager {
    private static String saveImage(Part filePart, String subFolder) throws IOException {
        if (filePart == null || filePart.getSize() == 0) return null;

        final Map<String, String> allowedTypes = new HashMap<>();
        allowedTypes.put("image/jpeg", ".jpg");
        allowedTypes.put("image/png", ".png");
        allowedTypes.put("image/gif", ".gif");
        allowedTypes.put("image/webp", ".webp");
        allowedTypes.put("image/bmp", ".bmp");

        String ext = allowedTypes.get(filePart.getContentType());
        if (ext == null) return null;

        String baseDir = Dotenv.load().get("UPLOAD_FILE_PATH");
        Path uploadPath = Paths.get(baseDir, subFolder);
        Files.createDirectories(uploadPath);

        String fileName = UUID.randomUUID().toString().substring(0, 8) + ext;
        Path filePath = uploadPath.resolve(fileName);
        filePart.write(filePath.toString());

        return subFolder + "/" + fileName;
    }
}
