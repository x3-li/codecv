package com.nri.star.kronos.messagehandler.converter.logic;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.HashMap;

import com.nri.star.kronos.messagehandler.define.ConverterDefine;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * XML読込後の引数をsetArgumentに渡し、USER_CDと指定項目の変換結果を検証する。
 */
class UserIdMatchValueConverterTest {
    private static final Integer KEY = 1;
    private static final Integer OTHER_KEY = 2;
    private static final String DATE = "20261217";
    private final UserIdMatchValueConverter converter = new UserIdMatchValueConverter();

    /** XMLでユーザID「2072」を指定した状態を各テストの開始時に再現する。 */
    @BeforeEach
    void setUp() {
        converter.setArgument(KEY, new String[] {"2072"}, new HashMap<>());
    }

    @Test
    @DisplayName("ユーザIDが一致する場合、指定項目の前後の空白を含めてそのまま返す")
    void returnsValueUnchanged() {
        String target = " 20261217 ";
        assertEquals(target, converter.doConvert(KEY, new String[] {"2072", target}));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"2071", "02072", "2072 "})
    @DisplayName("USER_CDが指定ユーザIDと完全一致しない場合は空文字を返す")
    void rejectsNonMatchingUser(String userCd) {
        assertEquals(ConverterDefine.EMPTY, converter.doConvert(KEY, new String[] {userCd, DATE}));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("ユーザIDが一致しても指定項目がnullまたは空文字の場合は空文字を返す")
    void handlesMissingTarget(String target) {
        assertEquals(ConverterDefine.EMPTY, converter.doConvert(KEY, new String[] {"2072", target}));
    }

    @Test
    @DisplayName("変換元配列がnullまたは要素数が2未満の場合は空文字を返す")
    void handlesIncompleteInput() {
        assertEquals(ConverterDefine.EMPTY, converter.doConvert(KEY, null));
        assertEquals(ConverterDefine.EMPTY, converter.doConvert(KEY, new String[0]));
        assertEquals(ConverterDefine.EMPTY, converter.doConvert(KEY, new String[] {"2072"}));
    }

    @Test
    @DisplayName("全入力項目がnullまたは空文字の場合は空文字を返す")
    void handlesAllEmptyInput() {
        assertEquals(ConverterDefine.EMPTY, converter.doConvert(KEY, new String[] {null, null}));
        assertEquals(ConverterDefine.EMPTY, converter.doConvert(KEY, new String[] {"", ""}));
        assertEquals(ConverterDefine.EMPTY, converter.doConvert(KEY, new String[] {null, ""}));
        assertEquals(ConverterDefine.EMPTY, converter.doConvert(KEY, new String[] {"", null}));
    }

    @Test
    @DisplayName("未登録のキーでは他のキーのユーザIDを参照せず空文字を返す")
    void handlesUnknownKey() {
        assertEquals(ConverterDefine.EMPTY, converter.doConvert(OTHER_KEY, new String[] {"2072", DATE}));
    }

    @Test
    @DisplayName("キーごとにXMLの先頭の引数だけをユーザIDとして使用する")
    void usesFirstArgumentPerKey() {
        converter.setArgument(OTHER_KEY, new String[] {"3001", "2072"}, new HashMap<>());
        assertEquals(DATE, converter.doConvert(OTHER_KEY, new String[] {"3001", DATE}));
        assertEquals(ConverterDefine.EMPTY, converter.doConvert(OTHER_KEY, new String[] {"2072", DATE}));
        assertEquals(DATE, converter.doConvert(KEY, new String[] {"2072", DATE}));
    }

    @Test
    @DisplayName("同じキーで引数を再設定すると新しいユーザIDだけが一致する")
    void replacesUserForSameKey() {
        converter.setArgument(KEY, new String[] {"3001"}, new HashMap<>());
        assertEquals(ConverterDefine.EMPTY, converter.doConvert(KEY, new String[] {"2072", DATE}));
        assertEquals(DATE, converter.doConvert(KEY, new String[] {"3001", DATE}));
    }

    @Test
    @DisplayName("引数配列がnullまたは要素数が0の場合は登録済みのユーザIDを保持する")
    void ignoresMissingArgumentArray() {
        String[] values = {"2072", DATE};
        converter.setArgument(KEY, null, new HashMap<>());
        assertEquals(DATE, converter.doConvert(KEY, values));
        converter.setArgument(KEY, new String[0], new HashMap<>());
        assertEquals(DATE, converter.doConvert(KEY, values));
    }

    @Test
    @DisplayName("先頭の引数がnullの場合は登録済みのユーザIDを上書きし、空文字を返す")
    void handlesNullUserArgument() {
        converter.setArgument(KEY, new String[] {null}, new HashMap<>());
        assertEquals(ConverterDefine.EMPTY, converter.doConvert(KEY, new String[] {"2072", DATE}));
        assertEquals(ConverterDefine.EMPTY, converter.doConvert(KEY, new String[] {null, DATE}));
    }

    @Test
    @DisplayName("指定ユーザIDとUSER_CDがともに空文字の場合は一致とみなし指定項目を返す")
    void matchesEmptyUserIds() {
        converter.setArgument(KEY, new String[] {""}, new HashMap<>());
        assertEquals(DATE, converter.doConvert(KEY, new String[] {"", DATE}));
    }
}



