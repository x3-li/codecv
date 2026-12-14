
package com.nri.star.kronos.messagehandler.converter.logic;

import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.util.HashMap;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import org.apache.log4j.Logger;

import com.nri.star.kronos.messagehandler.define.ConverterDefine;

/**
 * 値を区切り符号で結合し、HMAC-SHA256でハッシュした値を返す。<br>
 * TKTNユーザの場合、空の文字列を返す。<br>
 * <br>
 * 引数（XMLの&lt;ARGUMENT&gt;）は次の2つ。<br>
 * 1つめ：結合時の区切り符号（空文字可）<br>
 * 2つめ：シークレットキー（設定ファイルに直接記述する）<br>
 * 設定元データの最後にユーザコードを設定する。
 */
public class UnionHmacValueConverter implements IMessageConverter {

    /** ロガー */
    private static final Logger _logger =
            Logger.getLogger(UnionHmacValueConverter.class);

    /** ハッシュアルゴリズム */
    private static final String ALGORITHM = "HmacSHA256";

    /** 文字コード */
    private static final Charset CHARSET = Charset.forName("UTF-8");

    /** 16進文字 */
    private static final char[] HEX =
            "0123456789abcdef".toCharArray();

    /** TKTNユーザコード */
    private static final String TKTN_USER_CD = "2072";

    /** 区切り符号のマップ */
    private HashMap<Integer, String> _delimiters =
            new HashMap<Integer, String>();

    /** シークレットキーのマップ */
    private HashMap<Integer, byte[]> _secretKeys =
            new HashMap<Integer, byte[]>();

    /**
     * 設定元データを区切り符号で結合し、
     * HMAC-SHA256でハッシュした値（16進小文字）を返す。<br>
     * <br>
     * TKTNユーザの場合、空の文字列を返す。<br>
     * ユーザコードはハッシュ対象外とする。<br>
     * 設定元データの値がnullになる場合、空の文字列をセット。<br>
     * 設定元データが全部nullになる場合、空の文字列を返す。<br>
     * ハッシュの計算に失敗した場合、nullを返す。<br>
     *
     * @see com.nri.star.kronos.messagehandler.converter.logic.IMessageConverter
     * @param key 引数を取得するためのキー
     * @param values 変換元データ（最後の要素はユーザコード）
     * @return 変換元データを結合しハッシュした値
     */
    @Override
    public String doConvert(Integer key, String[] values) {

        // 設定元データの件数をチェックする
        if (values == null || values.length < 2) {
            _logger.error("UnionHmacValueConverter needs source data and user code. Tag["
                    + key + "]");
            return null;
        }

        // ユーザコードを取得する
        String userCd = values[values.length - 1];

        // TKTNユーザの場合、空の文字列を返す
        if (TKTN_USER_CD.equals(userCd)) {
            return ConverterDefine.EMPTY;
        }

        // ユーザコードを除いた設定元データの件数
        int count = values.length - 1;

        // 設定元データが全部nullかどうか判定する
        boolean isAllNull = true;
        for (int i = 0; i < count; i++) {
            if (values[i] != null) {
                isAllNull = false;
            }
        }

        if (isAllNull) {
            return ConverterDefine.EMPTY;
        }

        String delimitor = _delimiters.get(key);
        byte[] secretKey = _secretKeys.get(key);

        if (delimitor == null || secretKey == null) {
            _logger.error("UnionHmacValueConverter is not configured. Tag["
                    + key + "]");
            return null;
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < count; i++) {

            // 値が存在しない場合は空文字を設定する
            if (values[i] != null) {
                sb.append(values[i]);
            }

            if (i != count - 1) {
                sb.append(delimitor);
            }
        }

        try {
            return hmac(sb.toString(), secretKey);
        } catch (GeneralSecurityException e) {

            // 値は出力しない（ログに口座番号を残さない）
            _logger.error("HMAC calculation failed. Tag["
                    + key + "]", e);
            return null;
        }
    }

    /**
     * 区切り符号とシークレットキーを設定する。<br>
     * 引数が不足している場合や、
     * シークレットキーが空の場合は、
     * 起動時に気付けるよう例外を投げる。
     *
     * @see com.nri.star.kronos.messagehandler.converter.logic.IMessageConverter
     * @param key 引数を格納するためのキー
     * @param argument 引数（0:区切り符号、1:シークレットキー）
     * @param map Objectマップ
     * @throws IllegalArgumentException 引数不足、またはシークレットキーが空の場合
     */
    @Override
    public void setArgument(Integer key, String[] argument,
            HashMap<String, Object> map) {

        if (argument == null || argument.length < 2) {
            throw new IllegalArgumentException(
                    "UnionHmacValueConverter needs 2 arguments (delimiter, secret key). Tag["
                            + key + "]");
        }

        if (argument[1] == null || argument[1].length() == 0) {
            throw new IllegalArgumentException(
                    "secret key is empty. Tag[" + key + "]");
        }

        _delimiters.put(key, argument[0]);
        _secretKeys.put(key, argument[1].getBytes(CHARSET));
    }

    /**
     * HMAC-SHA256を計算し、16進小文字の文字列で返す。
     *
     * @param target ハッシュ対象
     * @param secretKey シークレットキー
     * @return ハッシュ値（64桁の16進小文字）
     * @throws GeneralSecurityException アルゴリズムが無い、またはキーが不正な場合
     */
    private static String hmac(String target, byte[] secretKey)
            throws GeneralSecurityException {

        Mac mac = Mac.getInstance(ALGORITHM);
        mac.init(new SecretKeySpec(secretKey, ALGORITHM));
        byte[] bytes = mac.doFinal(target.getBytes(CHARSET));

        char[] chars = new char[bytes.length * 2];

        for (int i = 0; i < bytes.length; i++) {
            chars[i * 2] = HEX[(bytes[i] >> 4) & 0x0F];
            chars[i * 2 + 1] = HEX[bytes[i] & 0x0F];
        }

        return new String(chars);
    }
}
