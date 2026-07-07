package com.example.migration;

// Java 21 문법: record + switch 표현식 + var + 텍스트 블록 → downgrade A1/A2/A3/A6 대상
public class TagRouter {
    public record Tag(String name, int weight) {}

    public String route(Tag tag) {
        var label = switch (tag.weight()) {
            case 0 -> "ignore";
            case 1, 2 -> "low";
            default -> "high";
        };
        return """
Tag Report
----------
name:  %s
route: %s
""".formatted(tag.name(), label);
    }
}
