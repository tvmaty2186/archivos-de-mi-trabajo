package com.bytedance.sdk.openadsdk.core;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dwi {
    private static volatile dwi ycx;
    private Map<String, Map<String, String>> zb = new ConcurrentHashMap();

    private dwi() {
    }

    public boolean sya(String str, String str2) {
        Map<String, String> map;
        Map<String, Map<String, String>> map2 = this.zb;
        if (map2 == null || !map2.containsKey(str) || (map = this.zb.get(str)) == null) {
            return false;
        }
        map.remove(str2);
        return true;
    }

    public void ycx(String str, String str2, String str3) {
        Map<String, Map<String, String>> map = this.zb;
        if (map == null) {
            return;
        }
        Map<String, String> map2 = map.get(str);
        if (map2 != null) {
            map2.put(str2, str3);
            return;
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.put(str2, str3);
        this.zb.put(str, concurrentHashMap);
    }

    public boolean zb(String str, String str2) {
        Map<String, String> map;
        Map<String, Map<String, String>> map2 = this.zb;
        if (map2 == null || !map2.containsKey(str) || (map = this.zb.get(str)) == null) {
            return false;
        }
        return map.containsKey(str2);
    }

    public static dwi ycx() {
        if (ycx == null) {
            synchronized (dwi.class) {
                try {
                    if (ycx == null) {
                        ycx = new dwi();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ycx;
    }

    public String ycx(String str, String str2) {
        Map<String, String> map;
        Map<String, Map<String, String>> map2 = this.zb;
        if (map2 == null || !map2.containsKey(str) || (map = this.zb.get(str)) == null) {
            return null;
        }
        return map.get(str2);
    }

    public void ycx(String str) {
        Map<String, Map<String, String>> map = this.zb;
        if (map != null && map.containsKey(str)) {
            Map<String, String> map2 = this.zb.get(str);
            if (map2 != null) {
                map2.clear();
            }
            this.zb.remove(str);
        }
    }
}
