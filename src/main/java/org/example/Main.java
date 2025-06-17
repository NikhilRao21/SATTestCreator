package org.example;

import com.itextpdf.io.font.constants.StandardFonts;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.AreaBreak;
import com.itextpdf.layout.element.Div;
import com.itextpdf.layout.element.Image;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.properties.AreaBreakType;
import com.itextpdf.layout.properties.TextAlignment;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException {
        ArrayList<ArrayList<Question>> questions = new ArrayList();
        ArrayList<Question> extractedQuestions = new ArrayList();
        Scanner scanner = new Scanner(System.in);
        Domain domain;
        Test test;
        Difficulty difficulty;
        Skill skill;
        int num;
        boolean filterDiff;

        boolean exit = false;

        Question.extractQuestions(extractedQuestions,"/Users/nikhilrao/Downloads/questionsreading.txt");
        PdfFont font = PdfFontFactory.createFont(StandardFonts.TIMES_ROMAN);


        System.out.println("true or false- ignore bluebook?");
        boolean ignoreBlueBook = Boolean.parseBoolean(scanner.nextLine());
        while (!exit) {
            System.out.println("Ready for next set: filter, number, difficulty(true/false), if true, difficulty");
            String read = scanner.nextLine();
            if (read.toLowerCase().contains("test")) {
                Question.Builder builder = new Question.Builder(extractedQuestions);
                test = Test.parse(scanner.nextLine());
                builder.withTest(test);
                num = Integer.parseInt(scanner.nextLine());
                builder.withSize(num);
                if (Boolean.parseBoolean(scanner.nextLine())) {
                    builder.withDifficulty(Difficulty.parse(scanner.nextLine()));
                }
                builder.ignoreBlueBook(ignoreBlueBook);
                questions.add(builder.build());
            } else if (read.toLowerCase().contains("domain")) {
                Question.Builder builder = new Question.Builder(extractedQuestions);
                domain = Domain.parse(scanner.nextLine());
                builder.withDomain(domain);
                num = Integer.parseInt(scanner.nextLine());
                builder.withSize(num);
                if (Boolean.parseBoolean(scanner.nextLine())) {
                    builder.withDifficulty(Difficulty.parse(scanner.nextLine()));
                }
                builder.ignoreBlueBook(ignoreBlueBook);
                questions.add(builder.build());
            } else if (read.toLowerCase().contains("skill")) {
                Question.Builder builder = new Question.Builder(extractedQuestions);
                skill = Skill.parse(scanner.nextLine());
                builder.withSkill(skill);
                num = Integer.parseInt(scanner.nextLine());
                builder.withSize(num);
                if (Boolean.parseBoolean(scanner.nextLine())) {
                    builder.withDifficulty(Difficulty.parse(scanner.nextLine()));
                }
                builder.ignoreBlueBook(ignoreBlueBook);
                questions.add(builder.build());
            } else if (read.toLowerCase().contains("exit")) {
                exit = true;
            }
        }

        int count = 1;
        int section = 1;
        PdfWriter writer = new PdfWriter("/Users/nikhilrao/Downloads/questions_output.pdf");
        PdfDocument pdf = new PdfDocument(writer);
        Document document = new Document(pdf);

        int totalquestions = 0;
        for (ArrayList<Question> sq : questions) {
            for (Question q: sq) {
                totalquestions++;
            }
        }

        document.add(new Paragraph("SAT TEST GENERATOR V1.0").setTextAlignment(TextAlignment.CENTER).setFontSize(30).setBold().setFont(font));
        document.add(new Paragraph("Look at all questions, and select the most correct answer. "+ "Answers and Rationale are at the end of this pdf." + "This question set has " + questions.size() + " sections. In total, there are " + totalquestions + " questions."));

        document.add(new Div());

        for (ArrayList<Question> sectionQuestions : questions) {
            document.add(new Paragraph("Section " + section++));
            for (Question q : sectionQuestions) {
                document.add(new Paragraph("Question: " + count++ + " - " + q.toMetadata()));
                String base64Image = q.getQImage(); // Implement this in your Question class
                if (base64Image != null && !base64Image.isEmpty()) {
                    byte[] imageBytes = Base64.getDecoder().decode(base64Image);
                    Image img = new Image(ImageDataFactory.create(imageBytes));
                    document.add(img);
                }
            }
        }

        count  = 1;
        section = 1;
        document.add(new AreaBreak(AreaBreakType.NEXT_PAGE));
        document.add(new Paragraph("ANSWERS"));
        for (ArrayList<Question> sectionQuestions : questions) {
            document.add(new Paragraph("Section " + section++));
            for (Question q : sectionQuestions) {
                document.add(new Paragraph("Question: " + count++ + " - " + q.getAnswer()));
            }
        }


        count  = 1;
        section = 1;
        document.add(new AreaBreak(AreaBreakType.NEXT_PAGE));
        document.add(new Paragraph("EXPLANATION"));
        for (ArrayList<Question> sectionQuestions : questions) {
            document.add(new Paragraph("Section " + section++));
            for (Question q : sectionQuestions) {
                document.add(new Paragraph("Question: " + count++));
                String base64Image = q.AImage; // Implement this in your Question class
                if (base64Image != null && !base64Image.isEmpty()) {
                    byte[] imageBytes = Base64.getDecoder().decode(base64Image);
                    Image img = new Image(ImageDataFactory.create(imageBytes));
                    document.add(img);
                }
            }
        }

        document.close();







    }
}