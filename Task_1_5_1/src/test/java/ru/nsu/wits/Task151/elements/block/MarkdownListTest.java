package ru.nsu.wits.Task151.elements.block;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import ru.nsu.wits.Task151.elements.inline.Text;

/** Проверки маркированных и нумерованных списков. */
class MarkdownListTest {

    /** Проверяет пустой, маркированный и нумерованный список. */
    @Test
    void serializesLists() {
        assertEquals("", new MarkdownList.Builder().build().serialize());
        assertEquals("- first\n- **second**", new MarkdownList.Builder()
                .addItem("first")
                .addItem(new Text.Bold("second"))
                .build()
                .serialize());
        assertEquals("1. first\n2. second", new MarkdownList.Builder()
                .ordered()
                .addItem("first")
                .addItem("second")
                .build()
                .serialize());
    }

    /** Проверяет смену типа списка, копирование данных и недопустимый пункт. */
    @Test
    void builderKeepsItsOwnItemsAndChecksNull() {
        MarkdownList.Builder builder = new MarkdownList.Builder().ordered().addItem("one");
        MarkdownList first = builder.build();
        builder.addItem("two").unordered();

        assertEquals("1. one", first.serialize());
        assertEquals("- one\n- two", builder.build().serialize());
        assertThrows(IllegalArgumentException.class, () -> new MarkdownList.Builder().addItem((String) null));
        assertThrows(IllegalArgumentException.class, () -> new MarkdownList.Builder().addItem((ru.nsu.wits.Task151.elements.Element) null));
    }
}
