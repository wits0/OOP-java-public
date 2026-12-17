package ru.nsu.wits.Task151;

/** Изображение Markdown: ![описание](адрес). */
public class Image extends Element {
    private final String description;
    private final String url;

    public Image(String description, String url) {
        if (description == null || url == null || url.trim().isEmpty()) {
            throw new IllegalArgumentException("Описание и адрес изображения должны быть заданы");
        }
        this.description = description;
        this.url = url;
    }

    @Override
    public String serialize() {
        return "![" + description + "](" + url + ")";
    }
}
