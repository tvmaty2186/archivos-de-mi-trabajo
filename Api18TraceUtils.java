package com.facebook.soloader;

import android.annotation.TargetApi;
import android.os.Trace;
import defpackage.js1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@TargetApi(18)
@f
class Api18TraceUtils {
    public static void a(String str, String str2, String str3) {
        String strI = js1.i(str, str2, str3);
        if (strI.length() > 127 && str2 != null) {
            int length = (127 - str.length()) - str3.length();
            StringBuilder sbN = js1.n(str);
            sbN.append(str2.substring(0, length));
            sbN.append(str3);
            strI = sbN.toString();
        }
        Trace.beginSection(strI);
    }
}
