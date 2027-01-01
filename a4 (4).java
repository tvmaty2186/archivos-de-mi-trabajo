package com.pgl.ssdk;

import android.content.Context;
import android.text.TextUtils;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes8.dex */
public class a4 {
    public static int a = 504;
    public static String b;
    private static volatile String c;
    private static Context d;

    public static synchronized void a(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length > 0) {
                Object objMeta = com.pgl.ssdk.ces.a.meta(Sdk.SDKError.Reason.INVALID_IFA_STATUS_VALUE, d, bArr);
                if ((objMeta instanceof Integer) && ((Integer) objMeta).intValue() == 0) {
                    a = 200;
                } else if (objMeta instanceof String) {
                    c = (String) objMeta;
                    a = 200;
                }
            }
        }
    }

    public static void b() {
        Context context = d;
        if (context != null) {
            ar.b(new ao(context, Sdk.SDKError.Reason.MRAID_ERROR_VALUE, null));
            a = 102;
            com.pgl.ssdk.ces.b bVarE = com.pgl.ssdk.ces.b.e();
            if (bVarE != null) {
                bVarE.a("");
            }
        }
    }

    public static void a(Context context, String str) {
        if (d == null) {
            d = context;
        }
        int i2 = a;
        if (i2 == 102 || i2 == 202 || i2 == 200) {
            return;
        }
        b = str;
        a = 102;
        ar.b(new ao(context, Sdk.SDKError.Reason.MRAID_ERROR_VALUE, null));
    }

    public static synchronized String a() {
        try {
            if (TextUtils.isEmpty(c)) {
                c = (String) com.pgl.ssdk.ces.a.meta(303, d, null);
            }
        } catch (Throwable th) {
            throw th;
        }
        return c;
    }
}
