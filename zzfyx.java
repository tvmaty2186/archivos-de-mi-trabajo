package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import defpackage.j2b;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfyx {
    public static void zza() {
        if (zzfwd.zzb()) {
            return;
        }
        j2b.h("Method called before OM SDK activation");
    }

    public static void zzb(Object obj, String str) {
        if (obj != null) {
            return;
        }
        zg0.p(str);
    }

    public static void zzc(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            zg0.p(str2);
        }
    }

    public static void zzd(String str, int i2, String str2) {
        if (str.length() <= 256) {
            return;
        }
        zg0.p("CustomReferenceData is greater than 256 characters");
    }
}
