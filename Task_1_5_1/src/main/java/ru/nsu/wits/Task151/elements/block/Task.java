package ru.nsu.wits.Task151.elements.block;

import ru.nsu.wits.Task151.elements.Element;
import ru.nsu.wits.Task151.elements.inline.Text;

/** Пункт списка задач с отметкой выполнения. */
public class Task extends Element {
    private final Element description;
    private final boolean completed;

    /**
     * Создаёт задачу с обычным текстовым описанием.
     *
     * @param description описание задачи
     * @param completed {@code true}, если задача выполнена
     * @throws IllegalArgumentException если описание равно {@code null}
     */
    public Task(String description, boolean completed) {
        this(new Text(description), completed);
    }

    /**
     * Создаёт задачу с Markdown-элементом в качестве описания.
     *
     * @param description описание задачи
     * @param completed {@code true}, если задача выполнена
     * @throws IllegalArgumentException если описание равно {@code null}
     */
    public Task(Element description, boolean completed) {
        if (description == null) {
            throw new IllegalArgumentException("Описание задачи не может быть null");
        }
        this.description = description;
        this.completed = completed;
    }

    /**
     * Возвращает пункт задачи с соответствующим checkbox.
     *
     * @return Markdown-представление задачи
     */
    @Override
    public String serialize() {
        return "- [" + (completed ? "x" : " ") + "] " + description.serialize();
    }

    /** Builder для пошагового создания задачи. */
    public static class Builder {

        /** Создаёт Builder с параметрами по умолчанию. */
        public Builder() {
        }

        private Element description;
        private boolean completed;

        /**
         * Устанавливает текстовое описание задачи.
         *
         * @param description текст задачи
         * @return текущий Builder
         */
        public Builder withDescription(String description) {
            this.description = new Text(description);
            return this;
        }

        /**
         * Устанавливает Markdown-элемент в качестве описания задачи.
         *
         * @param description элемент-описание
         * @return текущий Builder
         */
        public Builder withDescription(Element description) {
            this.description = description;
            return this;
        }

        /**
         * Устанавливает состояние выполнения задачи.
         *
         * @param completed {@code true}, если задача выполнена
         * @return текущий Builder
         */
        public Builder completed(boolean completed) {
            this.completed = completed;
            return this;
        }

        /**
         * Создаёт задачу с установленными параметрами.
         *
         * @return готовая задача
         * @throws IllegalStateException если описание не задано
         * @throws IllegalArgumentException если описание равно {@code null}
         */
        public Task build() {
            if (description == null) {
                throw new IllegalStateException("Не задано описание задачи");
            }
            return new Task(description, completed);
        }
    }
}
