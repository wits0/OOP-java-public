package ru.nsu.wits.Task151.elements.inline;

import ru.nsu.wits.Task151.elements.Element;

/** Гиперссылка Markdown в формате {@code [текст](адрес)}. */
public class Link extends Element {
    private final Element label;
    private final String url;

    /**
     * Создаёт ссылку с обычным текстом.
     *
     * @param label отображаемый текст ссылки
     * @param url адрес ссылки
     * @throws IllegalArgumentException если текст или адрес не заданы
     */
    public Link(String label, String url) {
        this(new Text(label), url);
    }

    /**
     * Создаёт ссылку с любым inline-элементом в качестве подписи.
     *
     * @param label элемент-подпись
     * @param url адрес ссылки
     * @throws IllegalArgumentException если подпись или адрес не заданы
     */
    public Link(Element label, String url) {
        if (label == null || url == null || url.trim().isEmpty()) {
            throw new IllegalArgumentException("Текст ссылки и адрес должны быть заданы");
        }
        this.label = label;
        this.url = url;
    }

    /**
     * Возвращает Markdown-ссылку.
     *
     * @return строка вида {@code [текст](адрес)}
     */
    @Override
    public String serialize() {
        return "[" + label.serialize() + "](" + url + ")";
    }
}
