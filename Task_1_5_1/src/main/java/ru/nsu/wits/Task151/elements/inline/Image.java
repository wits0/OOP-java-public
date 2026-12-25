package ru.nsu.wits.Task151.elements.inline;

import ru.nsu.wits.Task151.elements.Element;

/** Изображение Markdown в формате {@code ![описание](адрес)}. */
public class Image extends Element {
    private final String description;
    private final String url;

    /**
     * Создаёт изображение с альтернативным описанием и адресом.
     *
     * @param description текстовое описание изображения
     * @param url адрес изображения
     * @throws IllegalArgumentException если описание равно {@code null} или адрес пуст
     */
    public Image(String description, String url) {
        if (description == null || url == null || url.trim().isEmpty()) {
            throw new IllegalArgumentException("Описание и адрес изображения должны быть заданы");
        }
        this.description = description;
        this.url = url;
    }

    /**
     * Возвращает Markdown-представление изображения.
     *
     * @return строка вида {@code ![описание](адрес)}
     */
    @Override
    public String serialize() {
        return "![" + description + "](" + url + ")";
    }
}
