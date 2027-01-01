package com.bytedance.sdk.openadsdk.core.ry;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.settings.ea;
import com.tiktok.util.UrlConst;
import defpackage.js1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lud {
    public static String ycx(String str, String str2) {
        if (TextUtils.isEmpty(str2) || str2.startsWith("http://") || str2.startsWith(UrlConst.HTTPS)) {
            return str2;
        }
        return (TextUtils.isEmpty(str) || str.endsWith("/")) ? js1.i(str, "static/", str2) : js1.i(str, "/static/", str2);
    }

    public static String ycx(String str) {
        return TextUtils.isEmpty(str) ? str : ycx(ea.zb().uh(), str);
    }
}
