package org.example;

import com.itextpdf.io.font.constants.StandardFonts;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

import static spark.Spark.port;
import static spark.Spark.post;
import static spark.Spark.options;
import static spark.Spark.before;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException {
        ArrayList<Question> extractedQuestions = new ArrayList();
        Scanner scanner = new Scanner(System.in);
        Domain domain;
        Test test;
        Difficulty difficulty;
        Skill skill;
        int num;
        boolean filterDiff;

        boolean exit = false;

        Question.extractQuestions(extractedQuestions,"/Users/nikhilrao/Downloads/questions.txt");

        File log = new File("/log-" + LocalDate.now()+".txt");

        Logger logger = LogManager.getLogger(Main.class);
        logger.info("Log Started");
        AtomicInteger count = new AtomicInteger();




        port(4567); // Server will run on http://localhost:4567
        logger.info("Server started at port: 4567");


        options("/*", (request, response) -> {
            String accessControlRequestHeaders = request.headers("Access-Control-Request-Headers");
            if (accessControlRequestHeaders != null) {
                response.header("Access-Control-Allow-Headers", accessControlRequestHeaders);
            }
            String accessControlRequestMethod = request.headers("Access-Control-Request-Method");
            if (accessControlRequestMethod != null) {
                response.header("Access-Control-Allow-Methods", accessControlRequestMethod);
            }
            return "OK";
        });

        before((request, response) -> {
            response.header("Access-Control-Allow-Origin", "*");
            response.header("Access-Control-Allow-Methods", "GET,POST,PUT,DELETE,OPTIONS");
            response.header("Access-Control-Allow-Headers", "Content-Type,Authorization");
        });

        post("/generate-pdf", (request, response) -> {
            count.getAndIncrement();
            PdfFont font = PdfFontFactory.createFont(StandardFonts.TIMES_ROMAN);
            try {
                ArrayList<ArrayList<Question>> questions = new ArrayList();
                String body = request.body();
                logger.info("Revieved message. Body: " + body + ". IP: " + request.ip() + ". Request Number: " + count.get());
                questions = QuestionRequest.JSONtoRequest(body, extractedQuestions, questions);
                String outputPath = "/tmp/questions_output.pdf";
                QuestionRequest.questionGenerate(questions, font, outputPath); // Refactor your PDF code into this method

                byte[] pdfBytes = Files.readAllBytes(Paths.get(outputPath));
                response.header("Content-Type", "application/pdf");
                response.header("Content-Disposition", "inline; filename=\"generated.pdf\"");
                response.raw().getOutputStream().write(pdfBytes);
                response.raw().getOutputStream().flush();
                logger.info("Request " + count.get() + " completed successfully!");
                return response.raw();
            } catch (Exception e) {
                e.printStackTrace();
                response.status(500);
                logger.info("Request " + count.get() + " failed with error: " + e.toString());
                return e.getMessage();
            }
        });










    }
}