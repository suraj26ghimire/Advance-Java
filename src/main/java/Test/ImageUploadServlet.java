package Test;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

@MultipartConfig(
    fileSizeThreshold = 1024 * 1024,      // 1 MB
    maxFileSize = 5 * 1024 * 1024,         // 5 MB
    maxRequestSize = 10 * 1024 * 1024      // 10 MB
)
public class ImageUploadServlet extends HttpServlet {

    private static final String UPLOAD_DIR = "uploaded_images";
   


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        String uploadPath = getServletContext().getRealPath("")
                + File.separator + UPLOAD_DIR;

        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }

        Part filePart = request.getPart("image");

        // Validate image type
        String contentType = filePart.getContentType();
        if (contentType == null || !contentType.startsWith("image/")) {
            response.getWriter().println("<h3>Only image files are allowed!</h3>");
            return;
        }

        String fileName = Paths.get(filePart.getSubmittedFileName())
                .getFileName().toString();

        try (InputStream input = filePart.getInputStream()) {
            Files.copy(
                input,
                new File(uploadPath, fileName).toPath()
            );
        }

        response.getWriter().println("<h3>Image uploaded successfully!</h3>");
        response.getWriter().println("<p>Saved as: " + fileName + "</p>");
    }
}
