package ru.nsu.wits.Task151.elements;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import ru.nsu.wits.Task151.elements.block.Heading;
import ru.nsu.wits.Task151.elements.inline.Text;

/** Проверки общего поведения базового элемента Markdown. */
class ElementTest {

    /** Проверяет сериализацию через toString и все основные варианты equals. */
    @Test
    void equalsHashCodeAndToStringFollowMarkdownRepresentation() {
        Element first = new Heading(2, "Title");
        Element equal = new Heading(2, "Title");
        Element differentText = new Heading(2, "Other");
        Element differentType = new Text("Title");

        assertTrue(first.equals(first));
        assertTrue(first.equals(equal));
        assertEquals(first.hashCode(), equal.hashCode());
        assertEquals(first.serialize(), first.toString());
        assertFalse(first.equals(null));
        assertFalse(first.equals(differentText));
        assertFalse(first.equals(differentType));
    }
}
