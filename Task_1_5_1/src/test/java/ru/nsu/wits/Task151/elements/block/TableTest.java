package ru.nsu.wits.Task151.elements.block;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import ru.nsu.wits.Task151.elements.Element;
import ru.nsu.wits.Task151.elements.inline.Text;

/** Проверки таблицы, выравнивания столбцов и Builder. */
class TableTest {

    /** Проверяет пустую таблицу и таблицу без столбцов. */
    @Test
    void serializesEmptyTables() {
        assertEquals("", new Table.Builder().build().serialize());

        List<Element> emptyRow = new ArrayList<Element>();
        assertEquals("", new Table.Builder().addRow(emptyRow).build().serialize());
    }

    /** Проверяет три вида выравнивания, ширину столбцов и неполную строку. */
    @Test
    void serializesTableWithAllAlignments() {
        List<Element> header = new ArrayList<Element>();
        header.add(new Text("A"));
        header.add(new Text("B"));
        header.add(new Text("C"));

        Table table = new Table.Builder()
                .withAlignment(0, Table.ALIGN_LEFT)
                .withAlignment(1, Table.ALIGN_RIGHT)
                .withAlignment(2, Table.ALIGN_CENTER)
                .addRow(header)
                .addRow("long", "x")
                .build();

        String result = table.serialize();
        assertTrue(result.startsWith("|"));
        assertTrue(result.contains(":---"));
        assertTrue(result.contains("--:"));
        assertTrue(result.contains(":-:"));
        assertTrue(result.contains("long"));
        assertTrue(result.endsWith("|"));
    }

    /** Проверяет выравнивание по умолчанию и поддержку строк разной длины. */
    @Test
    void usesLeftAlignmentByDefault() {
        List<Element> header = new ArrayList<Element>();
        header.add(new Text("Head"));
        header.add(new Text("Second"));
        header.add(new Text("Third"));

        Table table = new Table.Builder()
                .addRow(header)
                .addRow("x")
                .build();

        String result = table.serialize();
        assertTrue(result.contains(":---"));
        assertTrue(result.contains("Third"));
        assertTrue(result.contains("| x"));
    }

    /** Проверяет добавление строк разных видов и преобразование значений в текст. */
    @Test
    void builderConvertsValuesToElements() {
        Table table = new Table.Builder()
                .addRow((Object) null)
                .addRow(12, new Text.Bold("bold"))
                .build();

        String result = table.serialize();
        assertTrue(result.contains("null"));
        assertTrue(result.contains("12"));
        assertTrue(result.contains("**bold**"));
    }

    /** Проверяет изменение выравнивания столбца и независимость созданной таблицы от Builder. */
    @Test
    void builderCanBeChangedAfterBuild() {
        Table.Builder builder = new Table.Builder()
                .withAlignments(Table.ALIGN_LEFT, Table.ALIGN_RIGHT)
                .withAlignment(3, Table.ALIGN_CENTER)
                .addRow("A", "B");
        Table first = builder.build();

        builder.withAlignment(0, Table.ALIGN_RIGHT).addRow("C", "D");

        assertEquals("| A   |   B |\n| :-- | --: |", first.serialize());
    }

    /** Проверяет лимит строк при добавлении и уменьшении уже установленного лимита. */
    @Test
    void appliesRowLimit() {
        Table table = new Table.Builder()
                .withRowLimit(3)
                .addRow("one")
                .addRow("two")
                .addRow("three")
                .addRow("ignored")
                .withRowLimit(2)
                .build();

        String result = table.serialize();
        assertTrue(result.contains("one"));
        assertTrue(result.contains("two"));
        assertFalse(result.contains("three"));
        assertFalse(result.contains("ignored"));
    }

    /** Проверяет ошибки при передаче неправильных параметров Builder. */
    @Test
    void rejectsInvalidBuilderArguments() {
        assertThrows(IllegalArgumentException.class,
                () -> new Table.Builder().withAlignments(null, Table.ALIGN_LEFT));
        assertThrows(IllegalArgumentException.class,
                () -> new Table.Builder().withAlignments(Table.ALIGN_LEFT, null));
        assertThrows(IllegalArgumentException.class,
                () -> new Table.Builder().withAlignment(-1, Table.ALIGN_LEFT));
        assertThrows(IllegalArgumentException.class,
                () -> new Table.Builder().withAlignment(0, null));
        assertThrows(IllegalArgumentException.class,
                () -> new Table.Builder().withRowLimit(0));
        assertThrows(IllegalArgumentException.class,
                () -> new Table.Builder().addRow((List<? extends Element>) null));

        List<Element> cellsWithNull = new ArrayList<Element>();
        cellsWithNull.add(null);
        assertThrows(IllegalArgumentException.class,
                () -> new Table.Builder().addRow(cellsWithNull));
    }
}
