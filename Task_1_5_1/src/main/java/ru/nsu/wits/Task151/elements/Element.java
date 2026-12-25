package ru.nsu.wits.Task151.elements;

/**
 * Базовый абстрактный класс всех элементов Markdown.
 *
 * <p>Каждый наследник определяет собственное текстовое представление через
 * {@link #serialize()}.
 */
public abstract class Element {

    /** Создаёт базовый элемент Markdown. */
    protected Element() {
    }

    /**
     * Преобразует элемент в Markdown-строку.
     *
     * @return Markdown-представление элемента
     */
    public abstract String serialize();

    /**
     * Возвращает Markdown-представление элемента.
     *
     * @return результат {@link #serialize()}
     */
    @Override
    public final String toString() {
        return serialize();
    }

    /**
     * Сравнивает элементы одного конкретного класса по их Markdown-представлению.
     *
     * @param other объект для сравнения
     * @return {@code true}, если тип и Markdown-представление совпадают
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

    /**
     * Вычисляет хеш-код на основе конкретного класса и Markdown-представления.
     *
     * @return хеш-код элемента
     */
    @Override
    public final int hashCode() {
        return 31 * getClass().hashCode() + serialize().hashCode();
    }
}
