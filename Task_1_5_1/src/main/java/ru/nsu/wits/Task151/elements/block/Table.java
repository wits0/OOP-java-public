package ru.nsu.wits.Task151.elements.block;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import ru.nsu.wits.Task151.elements.Element;
import ru.nsu.wits.Task151.elements.inline.Text;

/** Таблица Markdown с настраиваемым выравниванием столбцов. */
public class Table extends Element {

    /** Варианты выравнивания содержимого столбца. */
    public enum Alignment {
        /** Выравнивание по левому краю. */
        LEFT,
        /** Выравнивание по центру. */
        CENTER,
        /** Выравнивание по правому краю. */
        RIGHT
    }

    /** Выравнивание столбца по левому краю. */
    public static final Alignment ALIGN_LEFT = Alignment.LEFT;
    /** Выравнивание столбца по центру. */
    public static final Alignment ALIGN_CENTER = Alignment.CENTER;
    /** Выравнивание столбца по правому краю. */
    public static final Alignment ALIGN_RIGHT = Alignment.RIGHT;

    private final List<List<Element>> rows;
    private final List<Alignment> alignments;

    private Table(List<List<Element>> rows, List<Alignment> alignments) {
        List<List<Element>> copiedRows = new ArrayList<List<Element>>();
        for (List<Element> row : rows) {
            copiedRows.add(new ArrayList<Element>(row));
        }
        this.rows = copiedRows;
        this.alignments = new ArrayList<Alignment>(alignments);
    }

    /**
     * Преобразует таблицу в Markdown с разделительной строкой после заголовка.
     *
     * @return Markdown-представление таблицы; пустая строка, если нет строк или столбцов
     */
    @Override
    public String serialize() {
        if (rows.isEmpty()) {
            return "";
        }

        int columnCount = rows.stream()
                .mapToInt(List::size)
                .max()
                .orElse(0);
        if (columnCount == 0) {
            return "";
        }

        List<Integer> widths = IntStream.range(0, columnCount)
                .mapToObj(columnIndex -> Integer.valueOf(Math.max(3, rows.stream()
                        .filter(row -> columnIndex < row.size())
                        .map(row -> row.get(columnIndex).serialize().length())
                        .max(Integer::compareTo)
                        .orElse(0))))
                .collect(Collectors.toList());

        StringBuilder result = new StringBuilder();
        appendRow(result, rows.get(0), widths, columnCount);
        result.append('\n');
        appendSeparator(result, widths, columnCount);

        int rowIndex = 1;
        while (rowIndex < rows.size()) {
            result.append('\n');
            appendRow(result, rows.get(rowIndex), widths, columnCount);
            rowIndex++;
        }
        return result.toString();
    }

    private void appendRow(StringBuilder target, List<Element> row,
                           List<Integer> widths, int columnCount) {
        target.append("|");
        int column = 0;
        while (column < columnCount) {
            String value = column < row.size() ? row.get(column).serialize() : "";
            target.append(" ");
            target.append(pad(value, widths.get(column).intValue(), alignmentAt(column)));
            target.append(" |");
            column++;
        }
    }

    private void appendSeparator(StringBuilder target, List<Integer> widths, int columnCount) {
        target.append("|");
        int column = 0;
        while (column < columnCount) {
            int width = widths.get(column).intValue();
            Alignment alignment = alignmentAt(column);
            target.append(" ");
            if (alignment == Alignment.LEFT) {
                target.append(':').append(repeat('-', width - 1));
            } else if (alignment == Alignment.RIGHT) {
                target.append(repeat('-', width - 1)).append(':');
            } else {
                target.append(':').append(repeat('-', width - 2)).append(':');
            }
            target.append(" |");
            column++;
        }
    }

    private Alignment alignmentAt(int column) {
        if (column < alignments.size()) {
            return alignments.get(column);
        }
        return Alignment.LEFT;
    }

    private String pad(String value, int width, Alignment alignment) {
        int missing = width - value.length();
        if (missing <= 0) {
            return value;
        }
        int left = 0;
        int right = 0;
        if (alignment == Alignment.RIGHT) {
            left = missing;
        } else if (alignment == Alignment.CENTER) {
            left = missing / 2;
            right = missing - left;
        } else {
            right = missing;
        }
        return repeat(' ', left) + value + repeat(' ', right);
    }

    private String repeat(char character, int count) {
        StringBuilder result = new StringBuilder();
        int index = 0;
        while (index < count) {
            result.append(character);
            index++;
        }
        return result.toString();
    }

    /** Builder для настройки таблицы и добавления строк. */
    public static class Builder {

        /** Создаёт Builder с параметрами по умолчанию. */
        public Builder() {
        }

        private final List<List<Element>> rows = new ArrayList<List<Element>>();
        private final List<Alignment> alignments = new ArrayList<Alignment>();
        private int rowLimit = Integer.MAX_VALUE;

        /**
         * Устанавливает выравнивание для первых двух столбцов.
         *
         * @param first выравнивание первого столбца
         * @param second выравнивание второго столбца
         * @return текущий Builder
         * @throws IllegalArgumentException если одно из значений равно {@code null}
         */
        public Builder withAlignments(Alignment first, Alignment second) {
            alignments.clear();
            alignments.add(requireAlignment(first));
            alignments.add(requireAlignment(second));
            return this;
        }

        /**
         * Устанавливает выравнивание столбца по его индексу.
         *
         * @param columnIndex индекс столбца, начиная с нуля
         * @param alignment требуемое выравнивание
         * @return текущий Builder
         * @throws IllegalArgumentException если индекс отрицательный или выравнивание равно {@code null}
         */
        public Builder withAlignment(int columnIndex, Alignment alignment) {
            if (columnIndex < 0) {
                throw new IllegalArgumentException("Индекс столбца не может быть отрицательным");
            }
            Alignment checkedAlignment = requireAlignment(alignment);
            while (alignments.size() <= columnIndex) {
                alignments.add(Alignment.LEFT);
            }
            alignments.set(columnIndex, checkedAlignment);
            return this;
        }

        /**
         * Ограничивает количество строк таблицы. При уменьшении лимита лишние строки удаляются.
         *
         * @param rowLimit максимальное количество строк, включая строку заголовка
         * @return текущий Builder
         * @throws IllegalArgumentException если лимит меньше единицы
         */
        public Builder withRowLimit(int rowLimit) {
            if (rowLimit < 1) {
                throw new IllegalArgumentException("Лимит строк должен быть положительным");
            }
            this.rowLimit = rowLimit;
            while (rows.size() > rowLimit) {
                rows.remove(rows.size() - 1);
            }
            return this;
        }

        /**
         * Добавляет строку из двух значений. Значения могут быть обычными объектами или элементами Markdown.
         *
         * @param first значение первой ячейки
         * @param second значение второй ячейки
         * @return текущий Builder
         */
        public Builder addRow(Object first, Object second) {
            List<Element> row = new ArrayList<Element>();
            row.add(toElement(first));
            row.add(toElement(second));
            return addRow(row);
        }

        /**
         * Добавляет строку с одной ячейкой.
         *
         * @param value значение ячейки
         * @return текущий Builder
         */
        public Builder addRow(Object value) {
            List<Element> row = new ArrayList<Element>();
            row.add(toElement(value));
            return addRow(row);
        }

        /**
         * Добавляет строку произвольной длины.
         *
         * @param cells ячейки строки
         * @return текущий Builder
         * @throws IllegalArgumentException если список ячеек или одна из ячеек равны {@code null}
         */
        public Builder addRow(List<? extends Element> cells) {
            if (cells == null) {
                throw new IllegalArgumentException("Строка таблицы не может быть null");
            }
            if (rows.size() < rowLimit) {
                List<Element> row = new ArrayList<Element>();
                for (Element cell : cells) {
                    if (cell == null) {
                        throw new IllegalArgumentException("Ячейка таблицы не может быть null");
                    }
                    row.add(cell);
                }
                rows.add(row);
            }
            return this;
        }

        /**
         * Создаёт таблицу с добавленными строками и настройками выравнивания.
         *
         * @return готовая таблица
         */
        public Table build() {
            return new Table(rows, alignments);
        }

        private Element toElement(Object value) {
            if (value == null) {
                return new Text("null");
            }
            if (value instanceof Element) {
                return (Element) value;
            }
            return new Text(String.valueOf(value));
        }

        private Alignment requireAlignment(Alignment alignment) {
            if (alignment == null) {
                throw new IllegalArgumentException("Выравнивание не может быть null");
            }
            return alignment;
        }
    }
}
