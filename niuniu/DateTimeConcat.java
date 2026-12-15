package com.nri.star.kronos.messagehandler.converter.logic;

import java.util.HashMap;

import com.nri.star.kronos.messagehandler.define.ConverterDefine;

/**
 * 注文有効日（ExpireTime : Tag126）変換クラス
 */
public class DateTimeConcat implements IMessageConverter {

    /**
     * 注文有効日を編集する。
     */
    @Override
    public String doConvert(Integer key, String[] values) {
        String shiteiKbn = values[0];
        String yukoYmd = values[1];
        String endHms = values[2];

        // 注文有効日・執行終了時間のどちらかが空、または指定区分が「0」の場合はセットしない
        if (yukoYmd == null || yukoYmd.isEmpty()
                || endHms == null || endHms.isEmpty()
                || "0".equals(shiteiKbn)) {
            return ConverterDefine.EMPTY;
        }

        // 注文有効日指定区分が「6」の場合
        if ("6".equals(shiteiKbn)) {
            // 注文有効日と執行終了時間を結合する
            return yukoYmd + " " + endHms;
        }

        // 設定対象外の場合
        return ConverterDefine.EMPTY;
    }

    @Override
    public void setArgument(Integer key,
                            String[] argument,
                            HashMap<String, Object> map) {
        // 処理なし
    }
}
