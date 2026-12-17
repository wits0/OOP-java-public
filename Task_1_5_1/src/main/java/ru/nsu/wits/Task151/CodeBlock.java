package ru.nsu.wits.Task151;

/** Многострочный блок кода Markdown. */
public class CodeBlock extends Element {
    private final String code;
    private final String language;

    public CodeBlock(String code) {
        this(code, "");
    }

    public CodeBlock(String code, String language) {
        if (code == null || language == null) {
            throw new IllegalArgumentException("Код и язык не могут быть null");
        }
        this.code = code;
        this.language = language;
    }

    @Override
    public String serialize() {
        StringBuilder result = new StringBuilder("```");
        result.append(language).append('\n');
        result.append(code);
        if (!code.endsWith("\n")) {
            result.append('\n');
        }
        result.append("```");
        return result.toString();
    }

    public static class Builder {
        private String code;
        private String language = "";

        public Builder withCode(String code) {
            this.code = code;
            return this;
        }

        public Builder withLanguage(String language) {
            this.language = language;
            return this;
        }

        public CodeBlock build() {
            if (code == null) {
                throw new IllegalStateException("Не задан код для блока");
            }
            return new CodeBlock(code, language);
        }
    }
}
