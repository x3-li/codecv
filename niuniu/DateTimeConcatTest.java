package com.nri.star.kronos.messagehandler.converter.logic;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.HashMap;

import com.nri.star.kronos.messagehandler.define.ConverterDefine;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * 注文有効日（ExpireTime、Tag 126）の変換処理を検証する。
 * 入力配列の順序は、注文有効日指定区分、注文有効日、執行終了時間とする。
 */
class DateTimeConcatTest {
    private static final Integer KEY = 126;
    private static final String DATE = "20261215";
    private static final String TIME = "093005";

    private final DateTimeConcat converter = new DateTimeConcat();

    @Test
    @DisplayName("指定区分が「6」の場合、日付と時刻を半角スペース1文字で連結し、時刻の先頭の0を保持する")
    void concatenatesDateAndTime() {
        String[] values = {"6", DATE, TIME};

        assertEquals("20261215 093005", converter.doConvert(KEY, values));
    }

    @Test
    @DisplayName("指定区分が「0」の場合、日付と時刻が両方とも設定されていても空文字を返す")
    void returnsEmptyForZero() {
        String[] values = {"0", DATE, TIME};

        assertEquals(ConverterDefine.EMPTY, converter.doConvert(KEY, values));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"1", "9", "06", " 6 "})
    @DisplayName("指定区分が未設定の場合、または「0」「6」以外の場合は空文字を返す")
    void returnsEmptyForUnsupportedType(String shiteiKbn) {
        String[] values = {shiteiKbn, DATE, TIME};

        assertEquals(ConverterDefine.EMPTY, converter.doConvert(KEY, values));
    }

    // 指定区分を「6」に固定し、日付と時刻の未設定による判定を個別に確認する。
    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("注文有効日だけが null または空文字の場合、時刻だけを返さず空文字を返す")
    void returnsEmptyForMissingDate(String yukoYmd) {
        String[] values = {"6", yukoYmd, TIME};

        assertEquals(ConverterDefine.EMPTY, converter.doConvert(KEY, values));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("執行終了時間だけが null または空文字の場合、日付だけを返さず空文字を返す")
    void returnsEmptyForMissingTime(String endHms) {
        String[] values = {"6", DATE, endHms};

        assertEquals(ConverterDefine.EMPTY, converter.doConvert(KEY, values));
    }

    @Test
    @DisplayName("日付と時刻が両方とも未設定の場合、区切りのスペースを含まない空文字を返す")
    void returnsEmptyForMissingDateAndTime() {
        // null と空文字の全組み合わせを確認する。
        String[] missing = {null, ""};
        for (String date : missing) {
            for (String time : missing) {
                String[] values = {"6", date, time};
                assertEquals(ConverterDefine.EMPTY, converter.doConvert(KEY, values),
                        "注文有効日=[" + date + "]、執行終了時間=[" + time + "]");
            }
        }
    }

    @Test
    @DisplayName("現行処理では半角スペースだけの項目も値として扱い、空白を保持して連結する")
    void preservesWhitespaceOnlyFields() {
        // isEmpty() は長さが 0 の文字列だけを空文字と判定する。
        assertEquals("  093005", converter.doConvert(KEY, new String[]{"6", " ", TIME}));
        assertEquals("20261215  ", converter.doConvert(KEY, new String[]{"6", DATE, " "}));
    }

    @Test
    @DisplayName("入力配列自体が null の場合、現行処理では最初の要素の取得時に例外が発生する")
    void throwsForNullArray() {
        assertThrows(NullPointerException.class, () -> converter.doConvert(KEY, null));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2})
    @DisplayName("入力配列の要素数が3未満の場合、現行処理では配列の範囲外アクセスが発生する")
    void throwsForShortArray(int length) {
        String[] values = new String[length];

        assertThrows(ArrayIndexOutOfBoundsException.class, () -> converter.doConvert(KEY, values));
    }

    @Test
    @DisplayName("setArgument を呼び出しても設定マップと変換結果は変わらない")
    void setArgumentHasNoEffect() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("delimiter", "-");
        HashMap<String, Object> original = new HashMap<>(map);

        // 区切り文字としてハイフンを渡しても、連結には半角スペースが使われる。
        converter.setArgument(KEY, new String[]{"-"}, map);

        assertEquals(original, map);
        assertEquals("20261215 093005", converter.doConvert(KEY, new String[]{"6", DATE, TIME}));
    }
}
