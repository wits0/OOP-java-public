package ru.nsu.wits.Task151;

/** Пункт списка задач (GitHub Flavored Markdown checkbox). */
public class Task extends Element {
    private final Element description;
    private final boolean completed;

    public Task(String description, boolean completed) {
        this(new Text(description), completed);
    }

    public Task(Element description, boolean completed) {
        if (description == null) {
            throw new IllegalArgumentException("Описание задачи не может быть null");
        }
        this.description = description;
        this.completed = completed;
    }

    @Override
    public String serialize() {
        return "- [" + (completed ? "x" : " ") + "] " + description.serialize();
    }

    public static class Builder {
        private Element description;
        private boolean completed;

        public Builder withDescription(String description) {
            this.description = new Text(description);
            return this;
        }

        public Builder withDescription(Element description) {
            this.description = description;
            return this;
        }

        public Builder completed(boolean completed) {
            this.completed = completed;
            return this;
        }

        public Task build() {
            if (description == null) {
                throw new IllegalStateException("Не задано описание задачи");
            }
            return new Task(description, completed);
        }
    }
}
