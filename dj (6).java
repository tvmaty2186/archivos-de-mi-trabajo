package com.bytedance.sdk.openadsdk.jw;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.utils.ifb;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class dj extends ycx {
    public static sya ycx;

    public static String ycx(com.bytedance.sdk.component.ul.zb.sya syaVar, String str) {
        sya syaVarYcx;
        Map map;
        if (!ifb.sya() || (syaVarYcx = zb.ycx("net")) == null || (map = (Map) syaVarYcx.ycx(1, str)) == null) {
            return str;
        }
        String str2 = (String) map.get("url");
        if (!TextUtils.isEmpty(str2)) {
            str = str2;
        }
        Map map2 = (Map) map.get("header");
        if (map2 != null) {
            for (String str3 : map2.keySet()) {
                syaVar.zb(str3, (String) map2.get(str3));
            }
        }
        return str;
    }
}
