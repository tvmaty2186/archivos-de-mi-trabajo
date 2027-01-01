package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import defpackage.js1;
import defpackage.uy;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhu {
    private static final uy zza = new uy(0);

    public static synchronized Uri zza(String str) {
        Uri uri;
        uy uyVar = zza;
        uri = (Uri) uyVar.get(str);
        if (uri == null) {
            uri = Uri.parse("content://com.google.android.gms.phenotype/" + Uri.encode(str));
            uyVar.put(str, uri);
        }
        return uri;
    }

    public static String zza(Context context, String str) {
        if (!str.contains(SubSlotAdStatusManager.SPLIT_S)) {
            return js1.i(str, SubSlotAdStatusManager.SPLIT_S, context.getPackageName());
        }
        zg0.p("The passed in package cannot already have a subpackage: ".concat(str));
        return null;
    }

    public static boolean zza(String str, String str2) {
        if (str.equals("eng") || str.equals("userdebug")) {
            return str2.contains("dev-keys") || str2.contains("test-keys");
        }
        return false;
    }
}
