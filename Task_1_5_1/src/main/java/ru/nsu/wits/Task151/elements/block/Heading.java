package ru.nsu.wits.Task151.elements.block;

import ru.nsu.wits.Task151.elements.Element;
import ru.nsu.wits.Task151.elements.inline.Text;

/** Заголовок Markdown одного из шести уровней. */
public class Heading extends Element {
    private final int level;
    private final Element content;

    /**
     * Создаёт заголовок из обычного текста.
     *
     * @param level уровень заголовка от 1 до 6
     * @param text текст заголовка
     * @throws IllegalArgumentException если уровень вне диапазона или текст равен {@code null}
     */
    public Heading(int level, String text) {
        this(level, new Text(text));
    }

    /**
     * Создаёт заголовок на основе другого Markdown-элемента.
     *
     * @param level уровень заголовка от 1 до 6
     * @param content содержимое заголовка
     * @throws IllegalArgumentException если уровень вне диапазона или содержимое равно {@code null}
     */
    public Heading(int level, Element content) {
        if (level < 1 || level > 6) {
            throw new IllegalArgumentException("Уровень заголовка должен быть от 1 до 6");
        }
        if (content == null) {
            throw new IllegalArgumentException("Содержимое заголовка не может быть null");
        }
        this.level = level;
        this.content = content;
    }

    /**
     * Возвращает заголовок с нужным количеством символов {@code #}.
     *
     * @return Markdown-представление заголовка
     */
    @Override
    public String serialize() {
        StringBuilder result = new StringBuilder();
        int index = 0;
        while (index < level) {
            result.append('#');
            index++;
        }
        return result.append(' ').append(content.serialize()).toString();
    }

    /** Builder для пошагового создания заголовка. */
    public static class Builder {

        /** Создаёт Builder с параметрами по умолчанию. */
        public Builder() {
        }

        private int level = 1;
        private Element content;

        /**
         * Устанавливает уровень заголовка.
         *
         * @param level уровень от 1 до 6
         * @return текущий Builder
         */
        public Builder withLevel(int level) {
            this.level = level;
            return this;
        }

        /**
         * Устанавливает обычный текст заголовка.
         *
         * @param text текст заголовка
         * @return текущий Builder
         */
        public Builder withText(String text) {
            this.content = new Text(text);
            return this;
        }

        /**
         * Устанавливает Markdown-элемент в качестве содержимого заголовка.
         *
         * @param content элемент-содержимое
         * @return текущий Builder
         */
        public Builder withContent(Element content) {
            this.content = content;
            return this;
        }

        /**
         * Создаёт заголовок с установленными параметрами.
         *
         * @return готовый заголовок
         * @throws IllegalStateException если содержимое не задано
         * @throws IllegalArgumentException если уровень некорректен или содержимое равно {@code null}
         */
        public Heading build() {
            if (content == null) {
                throw new IllegalStateException("Не задан текст заголовка");
            }
            return new Heading(level, content);
        }
    }
}
