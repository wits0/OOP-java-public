package ru.nsu.wits.Task151;

/** Гиперссылка Markdown: [текст](адрес). */
public class Link extends Element {
    private final Element label;
    private final String url;

    public Link(String label, String url) {
        this(new Text(label), url);
    }

    public Link(Element label, String url) {
        if (label == null || url == null || url.trim().isEmpty()) {
            throw new IllegalArgumentException("Текст ссылки и адрес должны быть заданы");
        }
        this.label = label;
        this.url = url;
    }

    @Override
    public String serialize() {
        return "[" + label.serialize() + "](" + url + ")";
    }
}
