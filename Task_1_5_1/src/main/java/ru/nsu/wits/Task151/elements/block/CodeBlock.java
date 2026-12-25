package ru.nsu.wits.Task151.elements.block;

import ru.nsu.wits.Task151.elements.Element;

/** Многострочный блок кода Markdown с необязательным названием языка. */
public class CodeBlock extends Element {
    private final String code;
    private final String language;

    /**
     * Создаёт блок кода без указания языка.
     *
     * @param code исходный код
     * @throws IllegalArgumentException если код равен {@code null}
     */
    public CodeBlock(String code) {
        this(code, "");
    }

    /**
     * Создаёт блок кода с указанием языка.
     *
     * @param code исходный код
     * @param language название языка после открывающих обратных кавычек
     * @throws IllegalArgumentException если код или язык равен {@code null}
     */
    public CodeBlock(String code, String language) {
        if (code == null || language == null) {
            throw new IllegalArgumentException("Код и язык не могут быть null");
        }
        this.code = code;
        this.language = language;
    }

    /**
     * Возвращает код, заключённый в тройные обратные кавычки.
     *
     * @return Markdown-представление блока кода
     */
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

    /** Builder для пошагового создания блока кода. */
    public static class Builder {

        /** Создаёт Builder с параметрами по умолчанию. */
        public Builder() {
        }

        private String code;
        private String language = "";

        /**
         * Устанавливает исходный код.
         *
         * @param code исходный код
         * @return текущий Builder
         */
        public Builder withCode(String code) {
            this.code = code;
            return this;
        }

        /**
         * Устанавливает язык программирования.
         *
         * @param language название языка
         * @return текущий Builder
         */
        public Builder withLanguage(String language) {
            this.language = language;
            return this;
        }

        /**
         * Создаёт блок кода.
         *
         * @return готовый блок кода
         * @throws IllegalStateException если исходный код не задан
         * @throws IllegalArgumentException если код или язык равен {@code null}
         */
        public CodeBlock build() {
            if (code == null) {
                throw new IllegalStateException("Не задан код для блока");
            }
            return new CodeBlock(code, language);
        }
    }
}
