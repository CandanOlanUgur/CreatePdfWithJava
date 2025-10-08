import org.apache.fontbox.type1.Type1Font;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
/*PDType1Font font = new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD);
                contentStream.setFont(font, 18);*/

import java.io.IOException;

class Main {
    public static void main(String[] args)  {

        try(PDDocument document = new PDDocument()) {

            PDPage page = new PDPage(PDRectangle.A4);
            document.addPage(page);

            try(PDPageContentStream contentStream = new PDPageContentStream(document, page)) {

                PDImageXObject image = PDImageXObject.createFromFile("resim.jpg",document);
                float imageWidth = 100;
                float imageHEight = 120;
                contentStream.drawImage(image, 50, 700, imageWidth, imageHEight);

                PDType1Font fontBold = new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD);
                PDType1Font fontRegular = new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD);

                contentStream.beginText();
                contentStream.setFont(fontBold, 20);
                contentStream.newLineAtOffset(170,780);
                contentStream.showText("Ugur Can Olmez");
                contentStream.endText();

                contentStream.beginText();
                contentStream.setFont(fontRegular, 12);
                contentStream.newLineAtOffset(170,760);
                contentStream.showText("ugur.can.olmez548@gmail.com | +90 538 621 7887");
                contentStream.endText();

                contentStream.beginText();
                contentStream.setFont(fontBold, 14);
                contentStream.newLineAtOffset(50, 680);
                contentStream.showText("Egitim");
                contentStream.endText();

                contentStream.beginText();
                contentStream.setFont(fontRegular, 12);
                contentStream.newLineAtOffset(70, 660);
                contentStream.showText("•Kirklareli Universitesi Yazilim Muhendisligi");
                contentStream.endText();

                contentStream.beginText();
                contentStream.setFont(fontBold, 14);
                contentStream.newLineAtOffset(50, 620);
                contentStream.showText("Is Deneyimi");
                contentStream.endText();

                contentStream.beginText();
                contentStream.setFont(fontRegular, 12);
                contentStream.newLineAtOffset(70, 600);
                contentStream.showText("•Durmus Teknik Bilgisayar MILAS");
                contentStream.endText();

                contentStream.beginText();
                contentStream.setFont(fontRegular, 12);
                contentStream.newLineAtOffset(70, 580);
                contentStream.showText("•Lujo Hotel Bodrum");
                contentStream.endText();

                contentStream.beginText();
                contentStream.setFont(fontRegular, 12);
                contentStream.newLineAtOffset(70, 560);
                contentStream.showText("•Eldorado Cafe Milas");
                contentStream.endText();

                contentStream.beginText();
                contentStream.setFont(fontBold, 14);
                contentStream.newLineAtOffset(50, 520);
                contentStream.showText("Yetenekler");
                contentStream.endText();

                contentStream.beginText();
                contentStream.setFont(fontRegular, 12);
                contentStream.newLineAtOffset(70, 500);
                contentStream.showText("-C, Java, HTML, Futbol +90 GEN sol ayak becerisi ");
                contentStream.endText();


                contentStream.close();

                document.save("cv.pdf");
                System.out.println("PDf saved...");

            }
            catch (IOException e) {
                e.printStackTrace();
            }

        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}