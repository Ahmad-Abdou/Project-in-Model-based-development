package mealPlanner;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

// Reads JSON into maps, lists, strings, doubles and booleans, so no extra library is needed.
final class Json {
    private static final int MAX_DEPTH = 100;

    private final String text;
    private int position;
    private int depth;

    private Json(String text) {
        this.text = text;
    }

    static Object parse(String text) {
        var json = new Json(text);
        Object value = json.value();
        json.space();
        if (json.position < text.length()) {
            throw json.error();
        }
        return value;
    }

    static String write(Object value) {
        if (value instanceof Map<?, ?> map) {
            return map.entrySet().stream().map(entry -> write(entry.getKey()) + ":" + write(entry.getValue()))
                    .collect(java.util.stream.Collectors.joining(",", "{", "}"));
        }
        if (value instanceof List<?> list) {
            return list.stream().map(Json::write).collect(java.util.stream.Collectors.joining(",", "[", "]"));
        }
        if (!(value instanceof String string)) {
            return String.valueOf(value);
        }
        var quoted = new StringBuilder("\"");
        for (char c : string.toCharArray()) {
            if (c == '"' || c == '\\') {
                quoted.append('\\').append(c);
            } else if (c < ' ') {
                quoted.append(String.format("\\u%04x", (int) c));
            } else {
                quoted.append(c);
            }
        }
        return quoted.append('"').toString();
    }

    private Object value() {
        space();
        if (++depth > MAX_DEPTH || position >= text.length()) {
            throw error();
        }
        try {
            return switch (text.charAt(position)) {
                case '{' -> object();
                case '[' -> array();
                case '"' -> string();
                default -> literal();
            };
        } finally {
            depth--;
        }
    }

    private Map<String, Object> object() {
        var result = new LinkedHashMap<String, Object>();
        position++;
        if (accept('}')) {
            return result;
        }
        do {
            space();
            String key = string();
            expect(':');
            result.put(key, value());
        } while (accept(','));
        expect('}');
        return result;
    }

    private List<Object> array() {
        var result = new ArrayList<Object>();
        position++;
        if (accept(']')) {
            return result;
        }
        do {
            result.add(value());
        } while (accept(','));
        expect(']');
        return result;
    }

    private String string() {
        expect('"');
        var result = new StringBuilder();
        while (position < text.length()) {
            char c = text.charAt(position++);
            if (c == '"') {
                return result.toString();
            }
            if (c != '\\') {
                result.append(c);
                continue;
            }
            if (position >= text.length()) {
                break;
            }
            char escaped = text.charAt(position++);
            switch (escaped) {
                case 'n' -> result.append('\n');
                case 't' -> result.append('\t');
                case 'r' -> result.append('\r');
                case 'b' -> result.append('\b');
                case 'f' -> result.append('\f');
                case '"', '\\', '/' -> result.append(escaped);
                case 'u' -> {
                    if (position + 4 > text.length()) {
                        throw error();
                    }
                    result.append((char) Integer.parseInt(text.substring(position, position + 4), 16));
                    position += 4;
                }
                default -> throw error();
            }
        }
        throw error();
    }

    private Object literal() {
        int start = position;
        while (position < text.length() && ",]} \t\r\n".indexOf(text.charAt(position)) < 0) {
            position++;
        }
        String word = text.substring(start, position);
        return switch (word) {
            case "true" -> true;
            case "false" -> false;
            case "null" -> null;
            default -> {
                if (!word.matches("-?[0-9]+(\\.[0-9]+)?([eE][+-]?[0-9]+)?")) {
                    throw error();
                }
                yield Double.valueOf(word);
            }
        };
    }

    private boolean accept(char expected) {
        space();
        if (position < text.length() && text.charAt(position) == expected) {
            position++;
            return true;
        }
        return false;
    }

    private void expect(char expected) {
        if (!accept(expected)) {
            throw error();
        }
    }

    private void space() {
        while (position < text.length() && Character.isWhitespace(text.charAt(position))) {
            position++;
        }
    }

    private IllegalArgumentException error() {
        return new IllegalArgumentException("The reply is not valid JSON near position " + position + ".");
    }
}
