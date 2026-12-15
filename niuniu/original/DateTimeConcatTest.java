public class DateTimeConcatTest {
    private final DateTimeConcat _testProcessor = new DateTimeConcat();
    private final Integer _key = 126;
    private String[] _argument;

    public static void main(String[] args) {
        DateTimeConcatTest test = new DateTimeConcatTest();
        test.testDoConvertCase010();
        test.testDoConvertCase020();
        test.testDoConvertCase030();
        test.testDoConvertCase040();
        test.testDoConvertCase050();
        test.testDoConvertCase060();
        test.testDoConvertCase070();
        System.out.println("All tests passed.");
    }

    /** 1-1-1 指定区分が「6」で注文有効日と執行終了時刻が設定されている場合 */
    public void testDoConvertCase010() {
        // 引数設定
        _argument = new String[] { "-", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "6", "20261215", "093005" };
        // テスト実行結果
        String actual = _testProcessor.convert(testData[0], testData[1], testData[2]);
        // 想定結果（20261215-093005）
        String expected = "20261215-093005";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** 1-1-2 指定区分が「0」の場合 */
    public void testDoConvertCase020() {
        // 引数設定
        _argument = new String[] { "-", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "0", "20261215", "093005" };
        // テスト実行結果
        String actual = _testProcessor.convert(testData[0], testData[1], testData[2]);
        // 想定結果（空文字）
        String expected = "";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** 1-1-3 指定区分が「0」「6」以外の場合 */
    public void testDoConvertCase030() {
        // 引数設定
        _argument = new String[] { "-", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "1", "20261215", "093005" };
        // テスト実行結果
        String actual = _testProcessor.convert(testData[0], testData[1], testData[2]);
        // 想定結果（空文字）
        String expected = "";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** 1-1-4 設定元データがすべて空文字の場合 */
    public void testDoConvertCase040() {
        // 引数設定
        _argument = new String[] { "-", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "", "", "" };
        // テスト実行結果
        String actual = _testProcessor.convert(testData[0], testData[1], testData[2]);
        // 想定結果（空文字）
        String expected = "";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** 1-1-5 設定元データがすべてNULLの場合 */
    public void testDoConvertCase050() {
        // 引数設定
        _argument = new String[] { "-", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { null, null, null };
        // テスト実行結果
        String actual = _testProcessor.convert(testData[0], testData[1], testData[2]);
        // 想定結果（空文字）
        String expected = "";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** 1-1-6 指定区分が「6」で注文有効日と執行終了時刻が空文字の場合 */
    public void testDoConvertCase060() {
        // 引数設定
        _argument = new String[] { "-", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "6", "", "" };
        // テスト実行結果
        String actual = _testProcessor.convert(testData[0], testData[1], testData[2]);
        // 想定結果（-）
        String expected = "-";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** 1-1-7 指定区分が「6」で注文有効日がNULLの場合 */
    public void testDoConvertCase070() {
        // 引数設定
        _argument = new String[] { "-", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "6", null, "093005" };
        // テスト実行結果
        String actual = _testProcessor.convert(testData[0], testData[1], testData[2]);
        // 想定結果（null-093005）
        String expected = "null-093005";
        // 結果検証
        assertEquals(expected, actual);
    }

    private static void assertEquals(String expected, String actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError("Expected [" + expected + "], got [" + actual + "]");
        }
    }
}
