    /** 正常系 */

    /** 1-1-1 設定元データがすべてNULL以外の場合 */
    public void testDoConvertCase010() {
        // 引数設定
        _argument = new String[] { "-", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "012", "345" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果（結合結果：012-345）
        String expected = "042dac4c1d878657b4aa6681ef57b32ee38a7146e7a5c0c432815ec6bf7b0c0c";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** 1-1-3 部店コードがNULLの場合 */
    public void testDoConvertCase011() {
        // 引数設定
        _argument = new String[] { "-", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "012", null };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果（結合結果：012-）
        String expected = "1a8336378dbb48d1466388cb3100c5ea0f483a17cfe086ef24593e2f3bfbebdf";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** 1-1-2 口座番号がNULLの場合 */
    public void testDoConvertCase012() {
        // 引数設定
        _argument = new String[] { "-", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { null, "345" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果（結合結果：-345）
        String expected = "083743f3320721776de3ed25b32e6e7c044311a5b530c0d8ba390c161a8b7ba3";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** 1-1-4 設定元データの一部が空文字の場合 */
    public void testDoConvertCase013() {
        // 引数設定
        _argument = new String[] { "-", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "", "345" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果（結合結果：-345）
        String expected = "083743f3320721776de3ed25b32e6e7c044311a5b530c0d8ba390c161a8b7ba3";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** 1-1-5 設定元データがすべて空文字の場合 */
    public void testDoConvertCase014() {
        // 引数設定
        _argument = new String[] { "-", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "", "" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果（結合結果：-）
        String expected = "cbb97f33f6a8b0d9f1dc731188bdc46e59bac2b173c8eba8d3acecc25fc4197a";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** 1-1-6 区切り符号が空文字の場合 */
    public void testDoConvertCase015() {
        // 引数設定
        _argument = new String[] { "", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "012", "345" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果（結合結果：012345）
        String expected = "cb01394bdf4d72f67a5f097ed33d0cf46023c2d7f50ff97d13c0439f56ce6309";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** 1-1-7 区切り符号が複数文字の場合 */
    public void testDoConvertCase016() {
        // 引数設定
        _argument = new String[] { "::", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "012", "345" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果（結合結果：012::345）
        String expected = "8968a528e76c7c498086b3ed7b22d6d848b2080a03715ac8394e258c4e19e5ba";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** 1-1-8 設定元データが0件の場合 */
    public void testDoConvertCase017() {
        // 引数設定
        _argument = new String[] { "-", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果（ConverterDefine.EMPTY）
        String expected = ConverterDefine.EMPTY;
        // 結果検証
        assertEquals(expected, actual);
    }

    /** 1-1-9 設定元データが1件の場合 */
    public void testDoConvertCase018() {
        // 引数設定
        _argument = new String[] { "-", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "012" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果（結合結果：012）
        String expected = "754374a6ed73f12b4f2196ff6aeb98725e8c98ce22d4dcb6ce07ec630a9484eb";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** 1-1-10 設定元データが3件の場合 */
    public void testDoConvertCase019() {
        // 引数設定
        _argument = new String[] { "-", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "012", "345", "678" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果（結合結果：012-345-678）
        String expected = "4ca3585271a0ae0beb8ad6b06cb76ec37f1a9268c624880bdc057621b05a9f31";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** 1-1-11 設定元データの中間値がNULLの場合 */
    public void testDoConvertCase020() {
        // 引数設定
        _argument = new String[] { "-", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "012", null, "678" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果（結合結果：012--678）
        String expected = "7d865d5a30e246aaea70a821a18f6ba7d764a1a2c08c7f88c50599e2cf3459bf";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** 1-1-12 ハッシュの計算に成功した場合 */
    public void testDoConvertCase021() {
        // 引数設定
        _argument = new String[] { "-", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "345", "012" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果（結合結果：345-012）
        String expected = "54d1e9e4cc98da9f2e6e9b3a3b9b2519e502a0f4b754f2d5c293e3e17fa21a76";
        // 結果検証
        assertEquals(expected, actual);
        assertEquals(64, actual.length());
        assertTrue(actual.matches("[0-9a-f]{64}"));
    }

    /** 1-2-1 引数が正常に設定されている場合 */
    public void testSetArgumentCase022() {
        // 引数設定
        _argument = new String[] { "-", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "012", "345" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果（結合結果：012-345）
        String expected = "042dac4c1d878657b4aa6681ef57b32ee38a7146e7a5c0c432815ec6bf7b0c0c";
        // 結果検証
        assertEquals(expected, actual);
    }

    /** 1-2-2 区切り符号が空文字の場合 */
    public void testSetArgumentCase023() {
        // 引数設定
        _argument = new String[] { "", "key" };
        _testProcessor.setArgument(_key, _argument, null);
        // 投入データ
        String[] testData = new String[] { "012", "345" };
        // テスト実行結果
        String actual = _testProcessor.doConvert(_key, testData);
        // 想定結果（結合結果：012345）
        String expected = "cb01394bdf4d72f67a5f097ed33d0cf46023c2d7f50ff97d13c0439f56ce6309";
        // 結果検証
        assertEquals(expected, actual);
    }