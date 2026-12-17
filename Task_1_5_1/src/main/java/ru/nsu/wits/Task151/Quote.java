package ru.nsu.wits.Task151;

/** Цитата Markdown. */
public class Quote extends Element {
    private final Element content;

    public Quote(String text) {
        this(new Text(text));
    }

    public Quote(Element content) {
        if (content == null) {
            throw new IllegalArgumentException("Цитата не может быть null");
        }
        this.content = content;
    }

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

    public static class Builder {
        private Element content;

        public Builder withText(String text) {
            content = new Text(text);
            return this;
        }

        public Builder withContent(Element content) {
            this.content = content;
            return this;
        }

        public Quote build() {
            if (content == null) {
                throw new IllegalStateException("Не задано содержимое цитаты");
            }
            return new Quote(content);
        }
    }
}
