package com.nri.star.kronos.messagehandler.converter.logic;

import java.util.HashMap;

/**
 * Tag18 (ExecInst) 向けコンバーター。
 * USER_CD が 2072 の場合は固定値 "1" を返し、
 * それ以外の場合は ExecInst の値を返す。
 */
public class ExecInstConverter implements IMessageConverter {

    /** 指定ユーザID */
    private static final String SPECIFIED_USER_CD = "2072";

    /** 固定値 */
    private static final String FIXED_VALUE = "1";

    /**
     * 条件に応じて ExecInst の値を返す。
     *
     * @param key    引数を取得するためのキー
     * @param values 変換元データ
     *               values[0]: USER_CD (ユーザID)
     *               values[1]: ExecInst (項目)
     * @return 変換後の値
     */
    @Override
    public String doConvert(Integer key, String[] values) {
        // 配列自体のチェック
        if (values == null || values.length < 2) {
            return ConverterDefine.EMPTY;
        }

        // ① 入力引数チェック（全部为空则返回空）
        boolean isAllEmpty = true;
        for (int i = 0; i < values.length; i++) {
            if (values[i] != null && !values[i].isEmpty()) {
                isAllEmpty = false;
                break;
            }
        }
        if (isAllEmpty) {
            return ConverterDefine.EMPTY;
        }

        // ② 主処理
        String userCd = values[0];      // USER_CD
        String execInst = values[1];    // ExecInst

        // 引数.ユーザID == 2072 の場合
        if (SPECIFIED_USER_CD.equals(userCd)) {
            // 固定値 "1" をセットする
            return FIXED_VALUE;
        }

        // 上記以外の場合：項目「ExecInst」のバリュー値を設定する
        if (execInst == null) {
            return ConverterDefine.EMPTY;
        }
        return execInst;
    }
    /**
     * 引数設定（本クラスでは使用しない）
     *
     * @param key      引数を格納するためのキー
     * @param argument 引数
     * @param map      Objectマップ
     */
    @Override
    public void setArgument(Integer key, String[] argument, HashMap<String, Object> map) {
        // 処理なし
    }
}


