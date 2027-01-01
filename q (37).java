package com.moloco.sdk.internal.services;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import defpackage.pq1;
import java.util.Locale;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class q {
    public final Context a;
    public final Lazy b = kotlin.a.b(new com.moloco.sdk.acm.services.d(this, 7));

    public q(Context context) {
        this.a = context;
    }

    public final a0 a() {
        String networkOperatorName;
        boolean z;
        String str;
        String str2 = Build.MANUFACTURER;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = Build.MODEL;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = Build.HARDWARE;
        String str5 = str4 != null ? str4 : "";
        boolean zBooleanValue = ((Boolean) this.b.getValue()).booleanValue();
        Build.VERSION.RELEASE.getClass();
        String str6 = str4;
        int i2 = Build.VERSION.SDK_INT;
        String language = Locale.getDefault().getLanguage();
        language.getClass();
        TelephonyManager telephonyManager = (TelephonyManager) pq1.getSystemService(this.a, TelephonyManager.class);
        if (telephonyManager == null || (networkOperatorName = telephonyManager.getNetworkOperatorName()) == null) {
            networkOperatorName = "";
        }
        float f = Resources.getSystem().getDisplayMetrics().density;
        long jCurrentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        if (str6 == null) {
            str6 = "";
        }
        String str7 = Build.BRAND;
        if (str7 == null) {
            z = zBooleanValue;
            str = "";
        } else {
            z = zBooleanValue;
            str = str7;
        }
        return new a0(str2, str3, str5, z, i2, language, networkOperatorName, f, jCurrentTimeMillis, str6, str);
    }
}
