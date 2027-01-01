package com.mbridge.msdk.config.dynamic.baseview.webview.util;

import android.net.Uri;
import android.text.TextUtils;
import defpackage.dv9;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class a {
    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        Object[] array = uri.getQueryParameterNames().toArray();
        if (!TextUtils.isEmpty(scheme) && scheme.equals("js")) {
            return "javascript:" + uri.getQueryParameter(String.valueOf(array[0]));
        }
        if (TextUtils.isEmpty(scheme) || !scheme.equals("mv")) {
            return str;
        }
        String queryParameter = uri.getQueryParameter(String.valueOf(array[0]));
        String queryParameter2 = array.length > 1 ? uri.getQueryParameter(String.valueOf(array[1])) : "";
        StringBuilder sb = new StringBuilder("javascript:window.WindVane.");
        sb.append(uri.getHost());
        sb.append("(");
        sb.append(queryParameter);
        sb.append(",");
        return dv9.l(sb, queryParameter2, ");");
    }
}
