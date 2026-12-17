package ru.nsu.wits.Task151.elements.block;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import ru.nsu.wits.Task151.elements.inline.Text;

/** Проверки заголовков и их Builder. */
class HeadingTest {

    /** Проверяет заголовки разного уровня и форматированное содержимое. */
    @Test
    void serializesHeadings() {
        assertEquals("# One", new Heading(1, "One").serialize());
        assertEquals("###### Six", new Heading(6, "Six").serialize());
        assertEquals("## **Bold**", new Heading(2, new Text.Bold("Bold")).serialize());
    }

    /** Проверяет ограничения уровня и обязательность содержимого. */
    @Test
    void validatesConstructorArguments() {
        assertThrows(IllegalArgumentException.class, () -> new Heading(0, "Title"));
        assertThrows(IllegalArgumentException.class, () -> new Heading(7, "Title"));
        assertThrows(IllegalArgumentException.class,
                () -> new Heading(1, (ru.nsu.wits.Task151.elements.Element) null));
        assertThrows(IllegalArgumentException.class, () -> new Heading(1, (String) null));
    }

    /** Проверяет все настройки Builder и ошибку при отсутствии текста. */
    @Test
    void builderCreatesHeading() {
        assertEquals("# Default", new Heading.Builder().withText("Default").build().serialize());
        assertEquals("### Custom", new Heading.Builder()
                .withLevel(3)
                .withText("Custom")
                .build()
                .serialize());
        assertEquals("## *Italic*", new Heading.Builder()
                .withLevel(2)
                .withContent(new Text.Italic("Italic"))
                .build()
                .serialize());
        assertThrows(IllegalStateException.class, () -> new Heading.Builder().build());
        assertThrows(IllegalArgumentException.class,
                () -> new Heading.Builder().withLevel(8).withText("Wrong").build());
        assertThrows(IllegalArgumentException.class,
                () -> new Heading.Builder().withText(null));
    }
}
