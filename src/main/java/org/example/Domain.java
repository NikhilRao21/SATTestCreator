package org.example;

public enum Domain {
    CRAFT_AND_STRUCTURE,
    INFORMATION_AND_IDEAS,
    STANDARD_ENGLISH_CONVENTIONS,
    EXPRESSION_OF_IDEAS,

    // Math Skills
    ALGEBRA,
    ADVANCED_MATH,
    PROBLEM_SOLVING_AND_DATA_ANALYSIS,
    GEOMETRY_AND_TRIGONOMETRY;

    public static Domain parse(String str) {
        return Domain.valueOf(str.toUpperCase().replace(" ", "_").replace(",", "").replace("-","_"));
    }
}
