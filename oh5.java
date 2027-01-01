package defpackage;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class oh5 {
    public static final Pattern a = Pattern.compile("\\b((?:seg-\\d+(?:_\\d+)?|\\d+)\\.js)");

    /* JADX WARN: Code duplicated, block: B:18:0x005e  */
    public static final String a(String str, ReadableArray readableArray) {
        String strI;
        String string;
        readableArray.getClass();
        StringBuilder sb = new StringBuilder(str);
        sb.append(", stack:\n");
        int size = readableArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            ReadableMap map = readableArray.getMap(i2);
            if (map != null) {
                sb.append(map.getString("methodName"));
                sb.append("@");
                if (!map.hasKey("file") || map.isNull("file") || map.getType("file") != ReadableType.String || (string = map.getString("file")) == null) {
                    strI = "";
                } else {
                    Matcher matcher = a.matcher(string);
                    if (matcher.find()) {
                        strI = do3.i(matcher.group(1), ":");
                    } else {
                        strI = "";
                    }
                }
                sb.append(strI);
                if (map.hasKey("lineNumber") && !map.isNull("lineNumber") && map.getType("lineNumber") == ReadableType.Number) {
                    sb.append(map.getInt("lineNumber"));
                } else {
                    sb.append(-1);
                }
                if (map.hasKey("column") && !map.isNull("column") && map.getType("column") == ReadableType.Number) {
                    sb.append(":");
                    sb.append(map.getInt("column"));
                }
                sb.append("\n");
            }
        }
        return sb.toString();
    }
}
