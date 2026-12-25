package ru.nsu.wits.Task151;

/**
 * Базовый тип всех элементов Markdown.
 * Каждый элемент умеет превращать себя в Markdown-строку.
 */
public abstract class Element {

    /**
     * Возвращает Markdown-представление элемента.
     */
    public abstract String serialize();

    @Override
    public final String toString() {
        return serialize();
    }

    /**
     * Элементы равны, если они имеют один конкретный тип
     * и дают одинаковое Markdown-представление.
     */
    @Override
    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Element element = (Element) other;
        return serialize().equals(element.serialize());
    }

    @Override
    public final int hashCode() {
        return 31 * getClass().hashCode() + serialize().hashCode();
    }
}
