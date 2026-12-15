mport java.util.HashMap;

public class DateTimeConcat implements MessageConverter {

    @Override
    public void setArgument(Integer key,
                            String[] argument,
                            HashMap<String, Object> map) {
        // 処理なし
    }

    @Override
    public String convert(String shiteiKbn,
                          String yukoYmd,
                          String endHms) {

        // ① 入力引数のチェック処理
        String[] values = {shiteiKbn, yukoYmd, endHms};

        boolean allEmpty = true;

        for (String value : values) {
            if (value != null && !value.isEmpty()) {
                allEmpty = false;
                break;
            }
        }

        // 3項目がすべて空の場合
        if (allEmpty) {
            return ConverterDefine.EMPTY;
        }

        // ② 入力データの値を結合する
        StringBuilder sb = new StringBuilder();

        // 注文有効日指定区分が0の場合
        if ("0".equals(shiteiKbn)) {
            return ConverterDefine.EMPTY;
        }

        // 注文有効日指定区分が6の場合
        if ("6".equals(shiteiKbn)) {
            sb.append(yukoYmd)
              .append("-")
              .append(endHms);

            return sb.toString();
        }

        return ConverterDefine.EMPTY;
    }
}