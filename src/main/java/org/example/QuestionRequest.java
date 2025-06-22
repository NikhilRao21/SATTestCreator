package org.example;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.AreaBreak;
import com.itextpdf.layout.element.Div;
import com.itextpdf.layout.element.Image;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.properties.AreaBreakType;
import com.itextpdf.layout.properties.TextAlignment;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;

public class QuestionRequest {

    public String test;
    public String domain;
    public String skill;
    public String difficulty;
    public String amount;
    public Boolean bluebookUse;
    public int id;

    @Override
    public String toString() {
        return test+domain+skill+difficulty+amount+bluebookUse+id;
    }

    public static ArrayList<ArrayList<Question>> JSONtoRequest(String json, ArrayList<Question> extractedQuestions, ArrayList<ArrayList<Question>> questions) {
        Gson gson = new Gson();
        List<QuestionRequest> requests = gson.fromJson(json, new TypeToken<List<QuestionRequest>>(){}.getType());

        for (QuestionRequest qr : requests) {
            System.out.println(qr);
        }

        for (QuestionRequest qr : requests) {
            Question.Builder builder = new Question.Builder(extractedQuestions);
            if (!qr.skill.contains("No Filter")) {
                if (qr.difficulty.contains("No Filter")) {
                    questions.add(builder.withSkill(Skill.parse(qr.skill)).withSize(Integer.parseInt(qr.amount)).ignoreBlueBook(!qr.bluebookUse).build());
                } else {
                    questions.add(builder.withSkill(Skill.parse(qr.skill)).withDifficulty(Difficulty.parse(qr.difficulty)).withSize(Integer.parseInt(qr.amount)).ignoreBlueBook(!qr.bluebookUse).build());
                }
            } else if (!qr.domain.contains("No Filter")) {
                if (qr.difficulty.contains("No Filter")) {
                    questions.add(builder.withDomain(Domain.parse(qr.domain)).withSize(Integer.parseInt(qr.amount)).ignoreBlueBook(!qr.bluebookUse).build());
                } else {
                    questions.add(builder.withDomain(Domain.parse(qr.domain)).withDifficulty(Difficulty.parse(qr.difficulty)).withSize(Integer.parseInt(qr.amount)).ignoreBlueBook(!qr.bluebookUse).build());
                }
            } else {
                if (qr.difficulty.contains("No Filter")) {
                    questions.add(builder.withTest(Test.parse(qr.test)).withSize(Integer.parseInt(qr.amount)).ignoreBlueBook(!qr.bluebookUse).build());
                } else {
                    questions.add(builder.withTest(Test.parse(qr.test)).withDifficulty(Difficulty.parse(qr.difficulty)).withSize(Integer.parseInt(qr.amount)).ignoreBlueBook(!qr.bluebookUse).build());
                }
            }
        }
        return questions;
    }



    public static void questionGenerate(ArrayList<ArrayList<Question>> questions, PdfFont font, String output) throws FileNotFoundException {

        Path outputPath = Paths.get(output);
        if (Files.exists(outputPath)) {
            try {
                Files.delete(outputPath);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        int count = 1;
        int section = 1;
        PdfWriter writer = new PdfWriter(output);
        PdfDocument pdf = new PdfDocument(writer);
        Document document = new Document(pdf);

        int totalquestions = 0;
        for (ArrayList<Question> sq : questions) {
            for (Question q: sq) {
                totalquestions++;
            }
        }

        if (totalquestions >= 120) {
            throw new RuntimeException("Generated Questions cannot exceed 200!");
        }

        document.add(new Paragraph("SAT TEST GENERATOR V1.0").setTextAlignment(TextAlignment.CENTER).setFontSize(30).setBold().setFont(font));
        document.add(new Paragraph("Look at all questions, and select the most correct answer. "+ "Answers and Rationale are at the end of this pdf." + " This question set has " + questions.size() + " sections. In total, there are " + totalquestions + " questions.").setFontSize(15).setFont(font));

        document.add(new Div());

        for (ArrayList<Question> sectionQuestions : questions) {
            document.add(new Paragraph("Section " + section++).setTextAlignment(TextAlignment.CENTER).setFont(font).setFontSize(15).setBold());
            for (Question q : sectionQuestions) {
                document.add(new Paragraph("Question #: " + count++ + " - Question ID: " + q.getQuestionID()).setFont(font));
                String base64Image = q.getQImage(); // Implement this in your Question class
                if (base64Image != null && !base64Image.isEmpty()) {
                    byte[] imageBytes = Base64.getDecoder().decode(base64Image);
                    document.add(new Image(ImageDataFactory.create(imageBytes)));
                }
            }
        }

        count  = 1;
        section = 1;
        document.add(new Paragraph("This is the end of the test. Congrats!").setBold().setFont(font).setFontSize(20).setFontColor(ColorConstants.RED).setTextAlignment(TextAlignment.CENTER));
        document.add(new Paragraph("The next page has the answers.").setBold().setFont(font).setFontSize(10).setFontColor(ColorConstants.RED).setTextAlignment(TextAlignment.CENTER));
        document.add(new AreaBreak(AreaBreakType.NEXT_PAGE));
        document.add(new Paragraph("ANSWERS").setFontSize(20).setFont(font).setTextAlignment(TextAlignment.CENTER).setBold());
        for (ArrayList<Question> sectionQuestions : questions) {
            document.add(new Paragraph("Section " + section++).setTextAlignment(TextAlignment.CENTER).setFont(font).setFontSize(15).setBold());
            for (Question q : sectionQuestions) {
                document.add(new Paragraph("Question: " + count++ + " - " + q.getAnswer()).setFont(font));
            }
        }


        count  = 1;
        section = 1;
        document.add(new AreaBreak(AreaBreakType.NEXT_PAGE));
        document.add(new Paragraph("EXPLANATION").setFontSize(20).setFont(font).setTextAlignment(TextAlignment.CENTER).setBold());
        for (ArrayList<Question> sectionQuestions : questions) {
            document.add(new Paragraph("Section " + section++).setFontSize(15).setFont(font).setTextAlignment(TextAlignment.CENTER).setBold());
            for (Question q : sectionQuestions) {
                document.add(new Paragraph("Question: " + count++ + "   Question ID: " + q.getQuestionID() + "   Skill: " + q.getSkill().toString()).setFont(font));
                String base64Image = q.AImage; // Implement this in your Question class
                if (base64Image != null && !base64Image.isEmpty()) {
                    byte[] imageBytes = Base64.getDecoder().decode(base64Image);
                    document.add(new Image(ImageDataFactory.create(imageBytes)));
                }
            }
        }

        document.close();
    }



}
