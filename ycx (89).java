package com.bytedance.sdk.openadsdk.core.widget.ycx;

import android.util.Log;
import android.webkit.CookieManager;
import com.tiktok.util.UrlConst;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    public static Map<String, String> ycx(Map<String, List<String>> map, String str) {
        HashMap map2 = new HashMap();
        if (map != null && !map.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                if (key != null && value != null && !value.isEmpty()) {
                    if (key.equalsIgnoreCase("set-cookie")) {
                        arrayList.addAll(value);
                    } else {
                        map2.put(key, ycx(value));
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                ycx(arrayList, str);
            }
        }
        return map2;
    }

    private static String ycx(List<String> list) {
        if (list != null && !list.isEmpty()) {
            if (list.size() == 1) {
                return list.get(0);
            }
            StringBuilder sb = new StringBuilder();
            for (int i2 = 0; i2 < list.size(); i2++) {
                if (i2 > 0) {
                    sb.append(", ");
                }
                sb.append(list.get(i2));
            }
            return sb.toString();
        }
        return "";
    }

    private static void ycx(List<String> list, String str) {
        CookieManager cookieManager = CookieManager.getInstance();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            try {
                cookieManager.setCookie(UrlConst.HTTPS.concat(String.valueOf(str)), it.next());
                cookieManager.flush();
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+SSRBLl9iZdP1UuFFLc=", "c+sskQauSsiOXNJPmBSy", "U+8jkQ+5WsKUadhShxilOw==", 83);
                Log.e("Cookie", "Failed to set cookie", e);
            }
        }
    }
}
