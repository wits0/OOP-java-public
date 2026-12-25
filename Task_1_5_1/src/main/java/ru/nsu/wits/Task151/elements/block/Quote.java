package ru.nsu.wits.Task151.elements.block;

import ru.nsu.wits.Task151.elements.Element;
import ru.nsu.wits.Task151.elements.inline.Text;

/** Цитата Markdown. Каждая строка содержимого получает префикс {@code >}. */
public class Quote extends Element {
    private final Element content;

    /**
     * Создаёт цитату из обычного текста.
     *
     * @param text текст цитаты
     * @throws IllegalArgumentException если текст равен {@code null}
     */
    public Quote(String text) {
        this(new Text(text));
    }

    /**
     * Создаёт цитату из другого Markdown-элемента.
     *
     * @param content содержимое цитаты
     * @throws IllegalArgumentException если содержимое равно {@code null}
     */
    public Quote(Element content) {
        if (content == null) {
            throw new IllegalArgumentException("Цитата не может быть null");
        }
        this.content = content;
    }

    /**
     * Возвращает цитату; многострочное содержимое форматируется построчно.
     *
     * @return Markdown-представление цитаты
     */
    @Override
    public String serialize() {
        String source = content.serialize();
        StringBuilder result = new StringBuilder();
        int start = 0;
        while (start <= source.length()) {
            int end = source.indexOf('\n', start);
            if (end < 0) {
                end = source.length();
            }
            if (result.length() > 0) {
                result.append('\n');
            }
            result.append("> ").append(source.substring(start, end));
            if (end == source.length()) {
                break;
            }
            start = end + 1;
        }
        return result.toString();
    }

    /** Builder для пошагового создания цитаты. */
    public static class Builder {

        /** Создаёт Builder с параметрами по умолчанию. */
        public Builder() {
        }

        private Element content;

        /**
         * Устанавливает текст цитаты.
         *
         * @param text текст цитаты
         * @return текущий Builder
         */
        public Builder withText(String text) {
            content = new Text(text);
            return this;
        }

        /**
         * Устанавливает Markdown-элемент как содержимое цитаты.
         *
         * @param content содержимое цитаты
         * @return текущий Builder
         */
        public Builder withContent(Element content) {
            this.content = content;
            return this;
        }

        /**
         * Создаёт цитату.
         *
         * @return готовая цитата
         * @throws IllegalStateException если содержимое не задано
         * @throws IllegalArgumentException если содержимое равно {@code null}
         */
        public Quote build() {
            if (content == null) {
                throw new IllegalStateException("Не задано содержимое цитаты");
            }
            return new Quote(content);
        }
    }
}
