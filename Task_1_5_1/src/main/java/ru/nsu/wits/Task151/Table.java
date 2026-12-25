package ru.nsu.wits.Task151;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Таблица Markdown с настраиваемым выравниванием столбцов. */
public class Table extends Element {
    public enum Alignment {
        LEFT,
        CENTER,
        RIGHT
    }

    public static final Alignment ALIGN_LEFT = Alignment.LEFT;
    public static final Alignment ALIGN_CENTER = Alignment.CENTER;
    public static final Alignment ALIGN_RIGHT = Alignment.RIGHT;

    private final List<List<Element>> rows;
    private final List<Alignment> alignments;

    private Table(List<List<Element>> rows, List<Alignment> alignments) {
        List<List<Element>> copiedRows = new ArrayList<List<Element>>();
        for (List<Element> row : rows) {
            copiedRows.add(Collections.unmodifiableList(new ArrayList<Element>(row)));
        }
        this.rows = Collections.unmodifiableList(copiedRows);
        this.alignments = Collections.unmodifiableList(new ArrayList<Alignment>(alignments));
    }

    @Override
    public String serialize() {
        if (rows.isEmpty()) {
            return "";
        }

        int columnCount = 0;
        for (List<Element> row : rows) {
            if (row.size() > columnCount) {
                columnCount = row.size();
            }
        }
        if (columnCount == 0) {
            return "";
        }

        List<Integer> widths = new ArrayList<Integer>();
        int column = 0;
        while (column < columnCount) {
            widths.add(Integer.valueOf(3));
            column++;
        }

        for (List<Element> row : rows) {
            column = 0;
            while (column < row.size()) {
                int cellWidth = row.get(column).serialize().length();
                if (cellWidth > widths.get(column).intValue()) {
                    widths.set(column, Integer.valueOf(cellWidth));
                }
                column++;
            }
        }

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
        target.append("| ");
        int column = 0;
        while (column < columnCount) {
            String value = column < row.size() ? row.get(column).serialize() : "";
            target.append(pad(value, widths.get(column).intValue(), alignmentAt(column)));
            target.append(" | ");
            column++;
        }
        if (columnCount > 0) {
            target.setLength(target.length() - 1);
        }
    }

    private void appendSeparator(StringBuilder target, List<Integer> widths, int columnCount) {
        target.append("| ");
        int column = 0;
        while (column < columnCount) {
            int width = widths.get(column).intValue();
            Alignment alignment = alignmentAt(column);
            if (alignment == Alignment.LEFT) {
                target.append(':').append(repeat('-', width - 1));
            } else if (alignment == Alignment.RIGHT) {
                target.append(repeat('-', width - 1)).append(':');
            } else {
                target.append(':').append(repeat('-', width - 2)).append(':');
            }
            target.append(" | ");
            column++;
        }
        if (columnCount > 0) {
            target.setLength(target.length() - 1);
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

    public static class Builder {
        private final List<List<Element>> rows = new ArrayList<List<Element>>();
        private final List<Alignment> alignments = new ArrayList<Alignment>();
        private int rowLimit = Integer.MAX_VALUE;

        public Builder withAlignments(Alignment first, Alignment second) {
            alignments.clear();
            alignments.add(requireAlignment(first));
            alignments.add(requireAlignment(second));
            return this;
        }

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

        /** Добавляет строку из двух значений (например, String, int или Element). */
        public Builder addRow(Object first, Object second) {
            List<Element> row = new ArrayList<Element>();
            row.add(toElement(first));
            row.add(toElement(second));
            return addRow(row);
        }

        /** Добавляет строку из одного значения. */
        public Builder addRow(Object value) {
            List<Element> row = new ArrayList<Element>();
            row.add(toElement(value));
            return addRow(row);
        }

        /** Добавляет строку произвольной длины без использования varargs/массивов. */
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
