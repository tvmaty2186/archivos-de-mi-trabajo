package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lt {
    public static String ycx(String str) {
        if (!com.bytedance.sdk.component.utils.syc.sya() || TextUtils.isEmpty(str)) {
            return str;
        }
        com.bytedance.sdk.openadsdk.core.model.jc jcVar = new com.bytedance.sdk.openadsdk.core.model.jc(com.bytedance.sdk.openadsdk.core.jc.zb().xkz());
        StringBuilder sb = new StringBuilder(str);
        Iterator<String> it = jcVar.zb().iterator();
        while (it.hasNext()) {
            if (sb.toString().contains(it.next())) {
                if (sb.toString().contains("?")) {
                    sb.append("&");
                    sb.append(jcVar.ycx());
                } else {
                    sb.append("?");
                    sb.append(jcVar.ycx());
                }
            }
        }
        return sb.toString();
    }
}
