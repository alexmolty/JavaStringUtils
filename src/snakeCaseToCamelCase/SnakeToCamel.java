package snakeCaseToCamelCase;

public class SnakeToCamel {
    public static String convert(String str, char separator) {
        if (str == null || str.isBlank()) return str;
        str = str.trim().toLowerCase();
        StringBuilder result = new StringBuilder();
        boolean needToCapitalize = false;
        boolean isFirstWord = true;
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c == separator || Character.isWhitespace(c)) {
                if (!isFirstWord) {
                    needToCapitalize = true;
                }
                continue;
            }
            if (isFirstWord) {
                result.append(c);
                isFirstWord = false;
            } else if (needToCapitalize) {
                result.append(Character.toUpperCase(c));
                needToCapitalize = false;
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    // если нужно применить другой сепаратор
    public static String convert(String str) {
        char separator = '_';
        return convert(str, separator);
    }
}
