import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDTrueTypeFont;

import java.io.File;
import java.io.IOException;

public class ResumeGenerator {

    public static void generateResume(String name, String email, String phone, String skills) {
        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage();
            document.addPage(page);

            // Load the TrueType font (replace with your actual path)
            File fontFile = new File("R:/times.ttf");

            // Use the custom TrueType font
            PDTrueTypeFont customFont = PDTrueTypeFont.load(document, fontFile);

            try (PDPageContentStream contentStream = new PDPageContentStream(document, page)) {
                // Use the custom TrueType font
                contentStream.setFont(customFont, 12);
                contentStream.beginText();
                contentStream.setLeading(20f);

                // Add text to the PDF
                contentStream.newLineAtOffset(100, 700);
                contentStream.showText("Name: " + name);
                contentStream.newLine();
                contentStream.showText("Email: " + email);
                contentStream.newLine();
                contentStream.showText("Phone: " + phone);
                contentStream.newLine();
                contentStream.showText("Skills: " + skills);
                contentStream.endText();
            }

            // Save the PDF
            String fileName = name.replace(" ", "_") + "_Resume.pdf";
            document.save(fileName);
            System.out.println("Resume generated successfully: " + fileName);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        generateResume("John Doe", "john.doe@example.com", "123-456-7890", "Java, Spring Boot, MySQL");
    }
}
