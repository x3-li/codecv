/**
 * 注文有効日（ExpireTime：Tag126）変換クラス
 */
public class ExpireTimeConverter {

    /**
     * 注文有効日を編集する。
     *
     * @param shiteiKbn 注文有効日（現地日付）指定区分
     * @param yukoYmd 注文有効日
     * @param endHms 執行終了時間（現地注文有効時刻）
     * @return 編集後の注文有効日
     */
    public String convert(
            String shiteiKbn,
            String yukoYmd,
            String endHms) {

        // 注文有効日指定区分が「0」の場合
        if ("0".equals(shiteiKbn)) {

            // セットしない
            return null;
        }

        // 注文有効日指定区分が「6」の場合
        if ("6".equals(shiteiKbn)) {

            // 執行終了時間をHH:mm:ss形式に編集する
            String time = endHms.substring(0, 2)
                    + ":"
                    + endHms.substring(2, 4)
                    + ":"
                    + endHms.substring(4, 6);

            // 注文有効日と執行終了時間を結合する
            return yukoYmd + "-" + time;
        }

        // 設定対象外の場合（暫定）
        return null;
    }
}