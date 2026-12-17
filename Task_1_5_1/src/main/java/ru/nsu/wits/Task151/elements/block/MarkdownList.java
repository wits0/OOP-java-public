package ru.nsu.wits.Task151.elements.block;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import ru.nsu.wits.Task151.elements.Element;
import ru.nsu.wits.Task151.elements.inline.Text;

/** Маркированный или нумерованный список Markdown. */
public class MarkdownList extends Element {
    private final List<Element> items;
    private final boolean ordered;

    private MarkdownList(List<Element> items, boolean ordered) {
        this.items = new ArrayList<Element>(items);
        this.ordered = ordered;
    }

    /**
     * Преобразует элементы списка в строки с маркерами или номерами.
     *
     * @return Markdown-представление списка; для пустого списка возвращает пустую строку
     */
    @Override
    public String serialize() {
        return IntStream.range(0, items.size())
                .mapToObj(index -> {
                    String marker = ordered ? (index + 1) + ". " : "- ";
                    return marker + items.get(index).serialize();
                })
                .collect(Collectors.joining("\n"));
    }

    /** Builder для создания списка и добавления в него пунктов. */
    public static class Builder {

        /** Создаёт Builder с параметрами по умолчанию. */
        public Builder() {
        }

        private final List<Element> items = new ArrayList<Element>();
        private boolean ordered;

        /**
         * Выбирает нумерованный список.
         *
         * @return текущий Builder
         */
        public Builder ordered() {
            ordered = true;
            return this;
        }

        /**
         * Выбирает маркированный список.
         *
         * @return текущий Builder
         */
        public Builder unordered() {
            ordered = false;
            return this;
        }

        /**
         * Добавляет пункт списка как обычный текст.
         *
         * @param text текст пункта
         * @return текущий Builder
         * @throws IllegalArgumentException если текст равен {@code null}
         */
        public Builder addItem(String text) {
            return addItem(new Text(text));
        }

        /**
         * Добавляет произвольный Markdown-элемент в список.
         *
         * @param element элемент списка
         * @return текущий Builder
         * @throws IllegalArgumentException если элемент равен {@code null}
         */
        public Builder addItem(Element element) {
            if (element == null) {
                throw new IllegalArgumentException("Элемент списка не может быть null");
            }
            items.add(element);
            return this;
        }

        /**
         * Создаёт список с добавленными пунктами.
         *
         * @return готовый список
         */
        public MarkdownList build() {
            return new MarkdownList(items, ordered);
        }
    }
}
