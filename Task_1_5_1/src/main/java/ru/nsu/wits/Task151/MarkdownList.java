package ru.nsu.wits.Task151;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Маркированный или нумерованный список Markdown. */
public class MarkdownList extends Element {
    private final List<Element> items;
    private final boolean ordered;

    private MarkdownList(List<Element> items, boolean ordered) {
        this.items = Collections.unmodifiableList(new ArrayList<Element>(items));
        this.ordered = ordered;
    }

    @Override
    public String serialize() {
        StringBuilder result = new StringBuilder();
        int number = 1;
        for (Element item : items) {
            if (result.length() > 0) {
                result.append('\n');
            }
            if (ordered) {
                result.append(number).append(". ");
            } else {
                result.append("- ");
            }
            result.append(item.serialize());
            number++;
        }
        return result.toString();
    }

    public static class Builder {
        private final List<Element> items = new ArrayList<Element>();
        private boolean ordered;

        public Builder ordered() {
            ordered = true;
            return this;
        }

        public Builder unordered() {
            ordered = false;
            return this;
        }

        public Builder addItem(String text) {
            return addItem(new Text(text));
        }

        public Builder addItem(Element element) {
            if (element == null) {
                throw new IllegalArgumentException("Элемент списка не может быть null");
            }
            items.add(element);
            return this;
        }

        public MarkdownList build() {
            return new MarkdownList(items, ordered);
        }
    }
}
