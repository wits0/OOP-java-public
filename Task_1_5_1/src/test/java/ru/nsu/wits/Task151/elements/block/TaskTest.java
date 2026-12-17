package ru.nsu.wits.Task151.elements.block;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import ru.nsu.wits.Task151.elements.inline.Text;

/** Проверки элементов списка задач и их Builder. */
class TaskTest {

    /** Проверяет состояния выполненной и невыполненной задачи. */
    @Test
    void serializesTaskStates() {
        assertEquals("- [ ] Read", new Task("Read", false).serialize());
        assertEquals("- [x] Read", new Task("Read", true).serialize());
        assertEquals("- [x] **Done**", new Task(new Text.Bold("Done"), true).serialize());
    }

    /** Проверяет Builder и недопустимые описания. */
    @Test
    void builderCreatesTask() {
        assertEquals("- [ ] Default", new Task.Builder()
                .withDescription("Default")
                .build()
                .serialize());
        assertEquals("- [x] Custom", new Task.Builder()
                .withDescription(new Text("Custom"))
                .completed(true)
                .build()
                .serialize());
        assertThrows(IllegalStateException.class, () -> new Task.Builder().build());
        assertThrows(IllegalArgumentException.class,
                () -> new Task.Builder().withDescription((String) null));
        assertThrows(IllegalStateException.class,
                () -> new Task.Builder().withDescription("x").withDescription((ru.nsu.wits.Task151.elements.Element) null).build());
        assertThrows(IllegalArgumentException.class,
                () -> new Task((ru.nsu.wits.Task151.elements.Element) null, false));
    }
}
