package ru.nsu.wits.Task151;

/** Заголовок Markdown уровней от 1 до 6. */
public class Heading extends Element {
    private final int level;
    private final Element content;

    public Heading(int level, String text) {
        this(level, new Text(text));
    }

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

    public static class Builder {
        private int level = 1;
        private Element content;

        public Builder withLevel(int level) {
            this.level = level;
            return this;
        }

        public Builder withText(String text) {
            this.content = new Text(text);
            return this;
        }

        public Builder withContent(Element content) {
            this.content = content;
            return this;
        }

        public Heading build() {
            if (content == null) {
                throw new IllegalStateException("Не задан текст заголовка");
            }
            return new Heading(level, content);
        }
    }
}
