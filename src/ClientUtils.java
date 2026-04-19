package src;

public class ClientUtils {
    public String[] slideStringBySemi(String data) {
        String[] result = data.split(";");
        return result;
    }

    public String[] slideStringByComma(String data) {
        String[] result = data.split(",");
        return result;
    }

    public String[] slideStringBySpace(String data) {
        String[] result = data.split(" ");
        return result;
    }

    public String fixName(String name) {
        String[] words = name.trim().split("\\s+");
        String result = words[words.length - 1];
        for (int i = 1; i < words.length - 1; i++) {
            result += " " + words[i];
        }
        result += " " + words[0];
        return result;
    }

    public int fixQuantity(int quantity) {
        StringBuilder sb = new StringBuilder(String.valueOf(quantity));
        sb.reverse();
        return Integer.parseInt(sb.toString());
    }
}
