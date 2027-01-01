package io.adjoe.core.net;

import android.app.Application;
import android.os.Build;
import android.os.Process;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class kg {
    public static JSONObject a(Map map) throws JSONException {
        map.getClass();
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            String strValueOf = String.valueOf(key);
            if (value instanceof Map) {
                jSONObject.put(strValueOf, a((Map) value));
            } else if (value instanceof List) {
                jSONObject.put(strValueOf, a((Collection) value));
            } else if (value instanceof m6) {
                jSONObject.put(strValueOf, ((m6) value).a());
            } else if (value instanceof JSONObject ? true : value instanceof JSONArray) {
                jSONObject.put(strValueOf, value);
            } else if (value instanceof Integer) {
                jSONObject.put(strValueOf, ((Number) value).intValue());
            } else if (value instanceof Long) {
                jSONObject.put(strValueOf, ((Number) value).longValue());
            } else if (value instanceof Boolean) {
                jSONObject.put(strValueOf, ((Boolean) value).booleanValue());
            } else if (value instanceof Float) {
                jSONObject.put(strValueOf, ((Number) value).floatValue());
            } else if (value instanceof Double) {
                jSONObject.put(strValueOf, ((Number) value).doubleValue());
            } else {
                jSONObject.put(strValueOf, String.valueOf(value));
            }
        }
        return jSONObject;
    }

    public static JSONArray a(Collection collection) throws JSONException {
        collection.getClass();
        JSONArray jSONArray = new JSONArray();
        for (Object obj : collection) {
            if (obj instanceof Map) {
                jSONArray.put(a((Map) obj));
            } else if (obj instanceof Collection) {
                jSONArray.put(a((Collection) obj));
            } else if (obj instanceof m6) {
                jSONArray.put(((m6) obj).a());
            } else if (obj instanceof JSONObject ? true : obj instanceof JSONArray) {
                jSONArray.put(obj);
            } else if (obj instanceof Integer) {
                jSONArray.put(((Number) obj).intValue());
            } else if (obj instanceof Long) {
                jSONArray.put(((Number) obj).longValue());
            } else if (obj instanceof Boolean) {
                jSONArray.put(((Boolean) obj).booleanValue());
            } else if (obj instanceof Float) {
                jSONArray.put(((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                jSONArray.put(((Number) obj).doubleValue());
            } else {
                jSONArray.put(String.valueOf(obj));
            }
        }
        return jSONArray;
    }

    public static boolean a(String str) {
        String processName;
        Collection collectionL0;
        str.getClass();
        if (kotlin.text.d.y(str, "java", false) || kotlin.text.d.y(str, "android", false)) {
            return true;
        }
        String str2 = null;
        if (Build.VERSION.SDK_INT >= 28) {
            processName = Application.getProcessName();
        } else {
            try {
                Object objInvoke = Class.forName("android.app.ActivityThread").getDeclaredMethod("currentProcessName", null).invoke(null, null);
                objInvoke.getClass();
                processName = (String) objInvoke;
            } catch (Exception unused) {
                processName = "PID" + Process.myPid();
            }
        }
        if (processName != null) {
            List<String> listSplit = new Regex(":").split(processName, 0);
            if (!listSplit.isEmpty()) {
                ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        if (listIterator.previous().length() != 0) {
                            collectionL0 = CollectionsKt.l0(listSplit, listIterator.nextIndex() + 1);
                            break;
                        }
                    } else {
                        collectionL0 = EmptyList.INSTANCE;
                        break;
                    }
                }
            } else {
                collectionL0 = EmptyList.INSTANCE;
                break;
            }
            String[] strArr = (String[]) collectionL0.toArray(new String[0]);
            if (strArr.length != 0) {
                str2 = strArr[0];
            }
        }
        if (str2 == null) {
            return false;
        }
        return !StringsKt.M(str, str2, false);
    }
}
