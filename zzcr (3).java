package com.google.android.gms.internal.auth;

import android.net.Uri;
import defpackage.uy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcr {
    private static final uy zza = new uy(0);

    public static synchronized Uri zza(String str) {
        uy uyVar = zza;
        Uri uri = (Uri) uyVar.get("com.google.android.gms.auth_account");
        if (uri != null) {
            return uri;
        }
        Uri uri2 = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.auth_account"))));
        uyVar.put("com.google.android.gms.auth_account", uri2);
        return uri2;
    }
}
