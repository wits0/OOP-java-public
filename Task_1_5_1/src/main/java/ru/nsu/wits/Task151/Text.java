package ru.nsu.wits.Task151;

/** Текст и inline-форматирование Markdown. */
public class Text extends Element {
    protected final String value;

    public Text(String value) {
        if (value == null) {
            throw new IllegalArgumentException("Текст не может быть null");
        }
        this.value = value;
    }

    @Override
    public String serialize() {
        return value;
    }

    /** Жирный текст: **text**. */
    public static class Bold extends Text {
        public Bold(String value) {
            super(value);
        }

        @Override
        public String serialize() {
            return "**" + value + "**";
        }
    }

    /** Курсивный текст: *text*. */
    public static class Italic extends Text {
        public Italic(String value) {
            super(value);
        }

        @Override
        public String serialize() {
            return "*" + value + "*";
        }
    }

    /** Зачёркнутый текст: ~~text~~. */
    public static class Strikethrough extends Text {
        public Strikethrough(String value) {
            super(value);
        }

        @Override
        public String serialize() {
            return "~~" + value + "~~";
        }
    }

    /** Однострочный код: `code`. */
    public static class InlineCode extends Text {
        public InlineCode(String value) {
            super(value);
        }

        @Override
        public String serialize() {
            return "`" + value + "`";
        }
    }
}
