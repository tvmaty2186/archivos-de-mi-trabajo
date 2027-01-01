package com.bytedance.sdk.openadsdk.core.ul;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb {
    private static final ConcurrentHashMap<String, Object> ycx = new ConcurrentHashMap<>();

    public static Map<String, List<String>> ycx(Cursor cursor) {
        HashMap map = new HashMap();
        if (cursor != null) {
            try {
                String[] columnNames = cursor.getColumnNames();
                while (cursor.getCount() > 0 && cursor.moveToNext()) {
                    for (String str : columnNames) {
                        if (!map.containsKey(str)) {
                            map.put(str, new LinkedList());
                        }
                        ((List) map.get(str)).add(cursor.getString(cursor.getColumnIndex(str)));
                    }
                }
                cursor.close();
                return map;
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V6i8=", "b9oJtyK4aNeUT8VomBisOw==", "WPs/hgyuXcitS8c=", 102);
                cursor.close();
            }
        }
        return map;
    }

    public static long zb(Context context, String str, ContentValues contentValues) {
        long jZb;
        if (contentValues == null || TextUtils.isEmpty(str)) {
            return 0L;
        }
        synchronized (ycx(str)) {
            try {
                try {
                    jZb = ycx.ycx(context).ycx().zb(str, null, contentValues);
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V6i8=", "b9oJtyK4aNeUT8VomBisOw==", "UuA+kBGoRtW1WtNcmBQ=", 39);
                    return 0L;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return jZb;
    }

    public static int ycx(Context context, String str, String str2, String[] strArr) {
        int iYcx;
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        synchronized (ycx(str)) {
            try {
                try {
                    iYcx = ycx.ycx(context).ycx().ycx(str, str2, strArr);
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V6i8=", "b9oJtyK4aNeUT8VomBisOw==", "X+shkBe5", 54);
                    return 0;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iYcx;
    }

    public static int ycx(Context context, String str, ContentValues contentValues, String str2, String[] strArr) {
        int iYcx;
        if (contentValues == null || TextUtils.isEmpty(str)) {
            return 0;
        }
        synchronized (ycx(str)) {
            try {
                try {
                    iYcx = ycx.ycx(context).ycx().ycx(str, contentValues, str2, strArr);
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V6i8=", "b9oJtyK4aNeUT8VomBisOw==", "Tv4plBe5", 68);
                    return 0;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iYcx;
    }

    public static Map<String, List<String>> ycx(Context context, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        Map<String, List<String>> mapYcx;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (ycx(str)) {
            try {
                try {
                    mapYcx = ycx(ycx.ycx(context).ycx().ycx(str, strArr, str2, strArr2, str3, str4, str5));
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V6i8=", "b9oJtyK4aNeUT8VomBisOw==", "Svsohxo=", 83);
                    return null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return mapYcx;
    }

    public static void ycx(Context context, String str, ContentValues contentValues) {
        if (contentValues == null || TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (ycx(str)) {
            try {
                ycx.ycx(context).ycx().ycx(str, (String) null, contentValues);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V6i8=", "b9oJtyK4aNeUT8VomBisOw==", "UuA+kBGo", 26);
            }
        }
    }

    private static Object ycx(String str) {
        Object obj;
        ConcurrentHashMap<String, Object> concurrentHashMap = ycx;
        Object obj2 = concurrentHashMap.get(str);
        if (obj2 != null) {
            return obj2;
        }
        synchronized (zb.class) {
            try {
                obj = concurrentHashMap.get(str);
                if (obj == null) {
                    obj = new Object();
                    concurrentHashMap.put(str, obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
