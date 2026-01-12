package snakeCaseToCamelCase;

public class SnakeToCamel_v2 {
    public static String convert(String str) {
        if(str==null || str.isBlank()) return "";
        str = str.trim().toLowerCase();
        StringBuilder temp = new StringBuilder(str.length());
        boolean upper = false;
        boolean anyLetter = false;
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c == '_' || Character.isWhitespace(c)) {
                upper = true;
                continue;
            }
            if(!Character.isLetterOrDigit(c)) {
                continue;
            }
            anyLetter = true;
            if(Character.isDigit(c)) {
                temp.append(c);
                continue;
            }
            if(temp.length()==0) {
                temp.append(Character.toLowerCase(c));
                upper = false;
                continue;
            }
            if(upper) {
                temp.append(Character.toUpperCase(c));
                upper = false;
            } else {
                temp.append(Character.toLowerCase(c));
            }
        }
        return anyLetter ? temp.toString() : "";
    }
}
