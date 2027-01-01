package com.google.android.gms.internal.auth;

import android.net.Uri;
import defpackage.hl9;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzci {
    private final hl9 zza;

    public zzci(hl9 hl9Var) {
        this.zza = hl9Var;
    }

    public final String zza(Uri uri, String str, String str2, String str3) {
        hl9 hl9Var;
        if (uri != null) {
            hl9Var = (hl9) this.zza.get(uri.toString());
        } else {
            hl9Var = null;
        }
        if (hl9Var == null) {
            return null;
        }
        return (String) hl9Var.get("".concat(str3));
    }
}
