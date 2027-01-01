package defpackage;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.a;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class oc4 {
    public static final Lazy a = a.b(new qy3(6));

    public static Serializable a(JsonElement jsonElement) {
        if (jsonElement == null || jsonElement.isJsonNull()) {
            return null;
        }
        if (jsonElement.isJsonPrimitive()) {
            JsonPrimitive asJsonPrimitive = jsonElement.getAsJsonPrimitive();
            if (asJsonPrimitive.isBoolean()) {
                return Boolean.valueOf(asJsonPrimitive.getAsBoolean());
            }
            if (!asJsonPrimitive.isNumber()) {
                return asJsonPrimitive.getAsString();
            }
            Number asNumber = asJsonPrimitive.getAsNumber();
            String string = asNumber.toString();
            if (StringsKt.M(string, ".", false) || StringsKt.M(string, "e", false) || StringsKt.M(string, "E", false)) {
                return Float.valueOf(asNumber.floatValue());
            }
            long jLongValue = asNumber.longValue();
            return (-2147483648L > jLongValue || jLongValue > 2147483647L) ? Long.valueOf(jLongValue) : Integer.valueOf((int) jLongValue);
        }
        if (jsonElement.isJsonObject()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Set<Map.Entry<String, JsonElement>> setEntrySet = jsonElement.getAsJsonObject().entrySet();
            setEntrySet.getClass();
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(entry.getKey(), a((JsonElement) entry.getValue()));
            }
            return linkedHashMap;
        }
        if (!jsonElement.isJsonArray()) {
            return jsonElement.toString();
        }
        JsonArray asJsonArray = jsonElement.getAsJsonArray();
        asJsonArray.getClass();
        ArrayList arrayList = new ArrayList(dd1.o(asJsonArray, 10));
        Iterator<JsonElement> it2 = asJsonArray.iterator();
        while (it2.hasNext()) {
            arrayList.add(a(it2.next()));
        }
        return arrayList;
    }
}
