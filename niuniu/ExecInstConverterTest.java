package com.nri.star.kronos.messagehandler.converter.logic;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.HashMap;

import com.nri.star.kronos.messagehandler.define.ConverterDefine;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Tag 18（ExecInst）の変換処理を検証する。
 * XMLの読み込みは行わず、USER_CD、ExecInstの順で変換元データを渡す。
 */
class ExecInstConverterTest {
    private static final Integer KEY = 18;
    private final ExecInstConverter converter = new ExecInstConverter();

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"5", " "})
    @DisplayName("USER_CDが2072の場合、ExecInstの値にかかわらず固定値「1」を返す")
    void returnsFixedValueForSpecifiedUser(String execInst) {
        assertEquals("1", converter.doConvert(KEY, new String[] {"2072", execInst}));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"2073", "02072", "2072 ", " 2072"})
    @DisplayName("USER_CDが2072と完全一致しない場合、ExecInstをそのまま返す")
    void returnsOriginalValueForOtherUsers(String userCd) {
        assertEquals("5", converter.doConvert(KEY, new String[] {userCd, "5"}));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("指定ユーザ以外でExecInstがnullまたは空文字の場合は空文字を返す")
    void returnsEmptyForMissingExecInst(String execInst) {
        assertEquals(ConverterDefine.EMPTY, converter.doConvert(KEY, new String[] {"2073", execInst}));
    }

    @ParameterizedTest
    @ValueSource(strings = {" ", " 5 "})
    @DisplayName("指定ユーザ以外の場合、ExecInstの空白を保持する")
    void preservesWhitespace(String execInst) {
        assertEquals(execInst, converter.doConvert(KEY, new String[] {"2073", execInst}));
    }

    @Test
    @DisplayName("変換元配列がnullまたは要素数が2未満の場合、指定ユーザでも空文字を返す")
    void returnsEmptyForIncompleteInput() {
        assertEquals(ConverterDefine.EMPTY, converter.doConvert(KEY, null));
        assertEquals(ConverterDefine.EMPTY, converter.doConvert(KEY, new String[0]));
        assertEquals(ConverterDefine.EMPTY, converter.doConvert(KEY, new String[] {"2072"}));
    }

    @Test
    @DisplayName("両項目がnullまたは空文字の場合は空文字を返す")
    void returnsEmptyForAllEmptyFields() {
        assertEquals(ConverterDefine.EMPTY, converter.doConvert(KEY, new String[] {null, null}));
        assertEquals(ConverterDefine.EMPTY, converter.doConvert(KEY, new String[] {"", ""}));
        assertEquals(ConverterDefine.EMPTY, converter.doConvert(KEY, new String[] {null, ""}));
        assertEquals(ConverterDefine.EMPTY, converter.doConvert(KEY, new String[] {"", null}));
    }

    @Test
    @DisplayName("現行実装ではsetArgumentに別のユーザIDを渡しても固定値の適用対象は2072のまま")
    void documentsCurrentArgumentHandling() {
        // XMLの引数を模擬し、変換元のUSER_CDとは区別して検証する。
        converter.setArgument(KEY, new String[] {"3001"}, new HashMap<>());
        assertEquals("1", converter.doConvert(KEY, new String[] {"2072", "5"}));
        assertEquals("5", converter.doConvert(KEY, new String[] {"3001", "5"}));
    }
}



