import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.HashMap;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class DateTimeConcatTest {
    private final DateTimeConcat converter = new DateTimeConcat();

    @Test
    void joinsDateAndTime() {
        assertEquals("20261215-093005", converter.convert("6", "20261215", "093005"));
    }

    @Test
    void returnsEmptyWhenAllInputsAreMissing() {
        assertEquals(ConverterDefine.EMPTY, converter.convert(null, null, null));
        assertEquals(ConverterDefine.EMPTY, converter.convert("", "", ""));
        assertEquals(ConverterDefine.EMPTY, converter.convert(null, "", null));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"0", "1", "06", " 6 "})
    void returnsEmptyUnlessTypeIsSix(String type) {
        assertEquals(ConverterDefine.EMPTY, converter.convert(type, "20261215", "093005"));
    }

    @Test
    void keepsHyphenForEmptyFields() {
        assertEquals("-093005", converter.convert("6", "", "093005"));
        assertEquals("20261215-", converter.convert("6", "20261215", ""));
        assertEquals("-", converter.convert("6", "", ""));
    }

    @Test
    void appendsNullAsText() {
        assertEquals("null-093005", converter.convert("6", null, "093005"));
        assertEquals("20261215-null", converter.convert("6", "20261215", null));
        assertEquals("null-null", converter.convert("6", null, null));
    }

    @Test
    void setArgumentLeavesMapAndDelimiterUnchanged() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("delimiter", "/");
        HashMap<String, Object> before = new HashMap<>(map);
        converter.setArgument(126, new String[]{"/"}, map);
        assertEquals(before, map);
        assertEquals("20261215-093005", converter.convert("6", "20261215", "093005"));
    }
}