package report;

import com.lowagie.text.*;
import com.lowagie.text.pdf.*;

import java.awt.Color;
import java.io.ByteArrayOutputStream;

public class ChartGenerator {

    public byte[] generateFeedbackPieChart()
            throws Exception {

        int positive = 65;
        int neutral = 27;
        int negative = 8;

        ByteArrayOutputStream output =
                new ByteArrayOutputStream();

        Document doc = new Document(
                new Rectangle(500, 350));

        PdfWriter writer =
                PdfWriter.getInstance(doc, output);

        doc.open();

        PdfContentByte canvas =
                writer.getDirectContent();

        Font titleFont = new Font(
                Font.HELVETICA, 16, Font.BOLD);

        ColumnText.showTextAligned(
                canvas,
                Element.ALIGN_CENTER,
                new Phrase(
                        "Student Feedback Overview",
                        titleFont),
                250, 325, 0
        );

        int[] values = {
                positive, neutral, negative
        };

        Color[] colors = {
                Color.RED,
                Color.BLUE,
                Color.GREEN
        };

        String[] labels = {
                "Positive",
                "Neutral",
                "Negative"
        };

        float x = 135;
        float y = 75;
        float diameter = 230;

        float startAngle = 90;

        for (int i = 0; i < values.length; i++) {

            float angle = values[i] * 3.6f;

            canvas.setColorFill(colors[i]);

            canvas.moveTo(
                    x + diameter / 2,
                    y + diameter / 2
            );

            canvas.arc(
                    x,
                    y,
                    x + diameter,
                    y + diameter,
                    startAngle,
                    -angle
            );

         
            canvas.closePath();
            canvas.fill();

            startAngle -= angle;
        }

        Font labelFont = new Font(
                Font.HELVETICA, 10);

        for (int i = 0; i < labels.length; i++) {

            float legendX = 100 + i * 110;

            canvas.setColorFill(colors[i]);

            canvas.circle(legendX, 40, 5);
            canvas.fill();

            ColumnText.showTextAligned(
                    canvas,
                    Element.ALIGN_LEFT,
                    new Phrase(labels[i], labelFont),
                    legendX + 10,
                    37,
                    0
            );
        }

        doc.close();

        return output.toByteArray();
    }
}
