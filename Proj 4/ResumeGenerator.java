import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;

import java.io.IOException;

public class ResumeGenerator {

    public static void generateResume(String name, String email, String phone, String skills) {
        // Create a new PDF document
        try (PDDocument document = new PDDocument()) {
            // Add a page to the document
            PDPage page = new PDPage();
            document.addPage(page);

            // Create content stream
            try (PDPageContentStream contentStream = new PDPageContentStream(document, page)) {
                // Set font for the title
                contentStream.setFont(PDType1Font.HELVETICA_BOLD, 18);
                contentStream.beginText();
                contentStream.setLeading(20f);

                // Title
                contentStream.newLineAtOffset(100, 700);
                contentStream.showText("Resume");
                contentStream.newLine();

                // Set font for the other text
                contentStream.setFont(PDType1Font.HELVETICA, 12);
                contentStream.showText("Name: " + name);
                contentStream.newLine();

                // Email
                contentStream.showText("Email: " + email);
                contentStream.newLine();

                // Phone
                contentStream.showText("Phone: " + phone);
                contentStream.newLine();

                // Skills
                contentStream.showText("Skills: " + skills);
                contentStream.newLine();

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
