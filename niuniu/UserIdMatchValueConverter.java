package com.nri.star.kronos.messagehandler.converter.logic;

import java.util.HashMap;

import com.nri.star.kronos.messagehandler.define.ConverterDefine;

/**
 * ユーザIDがXMLで指定されたユーザIDと一致する場合に、指定項目の値を返す。
 */
public class UserIdMatchValueConverter implements IMessageConverter {

    /** XMLの先頭の引数を変換キーごとに保持する。 */
    private final HashMap<Integer, String> _arguments = new HashMap<>();

    /**
     * 指定項目の値を返す。
     *
     * @param key    引数を取得するためのキー
     * @param values 変換元データ
     *               values[0]: USER_CD (ユーザID)
     *               values[1]: aq_chumon_yuko_ymd_genchi (指定項目)
     * @return 変換後の値（一致時は指定項目の値、それ以外は空）
     */
    @Override
    public String doConvert(Integer key, String[] values) {
        // 配列自体のチェック
        if (values == null || values.length < 2) {
            return ConverterDefine.EMPTY;
        }

        // ① 入力引数チェック（入力引数全部为空の場合就返回为空）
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

        // ② 値取得主処理
        String specifiedUserId = _arguments.get(key); // XMLの<ARGUMENT>値（"2072"）
        String userCd = values[0];                    // 引数.ユーザID (USER_CD)
        String targetValue = values[1];               // 指定項目 (aq_chumon_yuko_ymd_genchi)

        // 引数.ユーザID == 指定ユーザID の場合
        if (specifiedUserId != null && specifiedUserId.equals(userCd)) {
            // 指定項目のバリュー値をセットする
            if (targetValue == null) {
                return ConverterDefine.EMPTY;
            }
            return targetValue;
        }

        // 上記以外の場合：セットなし
        return ConverterDefine.EMPTY;
    }

    /**
     * 引数argumentの値をローカル変数_argumentsに保存する。
     *
     * @param key      引数を格納するためのキー
     * @param argument 引数（XMLの{@code <ARGUMENT>}値）
     * @param map      Objectマップ
     */
    @Override
    public void setArgument(Integer key, String[] argument, HashMap<String, Object> map) {
        if (argument != null && argument.length > 0) {
            _arguments.put(key, argument[0]); // "2072" を保存
        }
    }
}



