package ru.nsu.wits.Task151.elements.inline;

import ru.nsu.wits.Task151.elements.Element;

/** Обычный текст и простые inline-форматы Markdown. */
public class Text extends Element {
    /** Текстовое содержимое элемента. */
    /** Текстовое содержимое элемента. */
    protected final String value;

    /**
     * Создаёт обычный текст.
     *
     * @param value содержимое текста
     * @throws IllegalArgumentException если текст равен {@code null}
     */
    public Text(String value) {
        if (value == null) {
            throw new IllegalArgumentException("Текст не может быть null");
        }
        this.value = value;
    }

    /**
     * Возвращает текст без дополнительного форматирования.
     *
     * @return исходный текст
     */
    @Override
    public String serialize() {
        return value;
    }

    /** Жирный текст в формате {@code **text**}. */
    public static class Bold extends Text {
        /**
         * Создаёт жирный текст.
         *
         * @param value содержимое текста
         * @throws IllegalArgumentException если текст равен {@code null}
         */
        public Bold(String value) {
            super(value);
        }

        /**
         * Возвращает текст, заключённый в две звёздочки.
         *
         * @return Markdown-представление жирного текста
         */
        @Override
        public String serialize() {
            return "**" + value + "**";
        }
    }

    /** Курсивный текст в формате {@code *text*}. */
    public static class Italic extends Text {
        /**
         * Создаёт курсивный текст.
         *
         * @param value содержимое текста
         * @throws IllegalArgumentException если текст равен {@code null}
         */
        public Italic(String value) {
            super(value);
        }

        /**
         * Возвращает текст, заключённый в одну звёздочку.
         *
         * @return Markdown-представление курсивного текста
         */
        @Override
        public String serialize() {
            return "*" + value + "*";
        }
    }

    /** Зачёркнутый текст в формате {@code ~~text~~}. */
    public static class Strikethrough extends Text {
        /**
         * Создаёт зачёркнутый текст.
         *
         * @param value содержимое текста
         * @throws IllegalArgumentException если текст равен {@code null}
         */
        public Strikethrough(String value) {
            super(value);
        }

        /**
         * Возвращает текст, заключённый в две тильды.
         *
         * @return Markdown-представление зачёркнутого текста
         */
        @Override
        public String serialize() {
            return "~~" + value + "~~";
        }
    }

    /** Однострочный код в формате {@code `code`}. */
    public static class InlineCode extends Text {
        /**
         * Создаёт элемент однострочного кода.
         *
         * @param value содержимое кода
         * @throws IllegalArgumentException если код равен {@code null}
         */
        public InlineCode(String value) {
            super(value);
        }

        /**
         * Возвращает код, заключённый в обратные кавычки.
         *
         * @return Markdown-представление однострочного кода
         */
        @Override
        public String serialize() {
            return "`" + value + "`";
        }
    }
}
