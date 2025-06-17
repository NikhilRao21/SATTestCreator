package org.example;

import java.util.ArrayList;
import java.util.Arrays;

public class QuestionSet {

    public static ArrayList<Question> setBuilder (ArrayList<ArrayList<Question>> questionSets) {
        ArrayList<Question> questions = new ArrayList<>();
        for (ArrayList<Question> qs : questionSets) {
            questions.addAll(qs);
        }
        return questions;
    }



}
