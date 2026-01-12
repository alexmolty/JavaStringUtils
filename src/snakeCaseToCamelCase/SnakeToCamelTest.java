package snakeCaseToCamelCase;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SnakeToCamelTest {

    @Test
    void convert() {
        assertEquals("snakeToCamel", SnakeToCamel.convert("snake_to_camel"));
        assertEquals("snakeToCamel", SnakeToCamel.convert("__snake___to_camel_"));
        assertEquals("snakeToCamel", SnakeToCamel.convert("snake___to_camel"));
        assertEquals("snakeToCamel", SnakeToCamel.convert("sNaKe____to_camel_"));
        assertEquals("snakeToCamel", SnakeToCamel.convert("___SNAKE___to___camel___"));
        assertEquals("word", SnakeToCamel.convert("WORd"));
        assertEquals("!@#$%", SnakeToCamel.convert("!@#$%"));
        assertEquals("asvFghIop", SnakeToCamel.convert("asv__ fgh_iop_"));
        assertEquals("", SnakeToCamel.convert("____"));
        assertEquals("^#", SnakeToCamel.convert("__^#__"));
        assertEquals("!!!", SnakeToCamel.convert("__!!!__"));
    }

    @Test
    void convert_v2() {
        assertEquals("snakeToCamel", SnakeToCamel_v2.convert("snake_to_camel"));
        assertEquals("snakeToCamel", SnakeToCamel_v2.convert("__snake___to_camel_"));
        assertEquals("1SnakeToCamel", SnakeToCamel_v2.convert("__1snake___to_camel_"));
        assertEquals("snakeToCamel", SnakeToCamel_v2.convert("snake___to_camel"));
        assertEquals("snakeToCamel", SnakeToCamel_v2.convert("sNaKe____to_camel_"));
        assertEquals("snakeToCamel", SnakeToCamel_v2.convert("___SNAKE___to___camel___"));
        assertEquals("snake1ToCamel", SnakeToCamel_v2.convert("___SNAKE1___to___camel___"));
        assertEquals("word", SnakeToCamel_v2.convert("WORd"));
        assertEquals("asvFghIop", SnakeToCamel_v2.convert("asv__ fgh_iop_"));
        assertEquals("", SnakeToCamel_v2.convert("!@#$%"));
        assertEquals("", SnakeToCamel_v2.convert("____"));
        assertEquals("", SnakeToCamel_v2.convert("__^#__"));
        assertEquals("", SnakeToCamel_v2.convert("__!!!__"));
    }
}