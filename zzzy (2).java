package com.google.android.gms.internal.ads;

import android.net.Uri;
import defpackage.ij6;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzzy extends zzat {
    public final zzgzb zzc;

    public zzzy(String str, Uri uri, List list) {
        super(str, null, false, 1);
        this.zzc = zzgzb.zzp(list);
    }

    @Override // com.google.android.gms.internal.ads.zzat, java.lang.Throwable
    public final String getMessage() {
        zzgzb zzgzbVar = this.zzc;
        String message = super.getMessage();
        if (zzgzbVar.isEmpty()) {
            return message;
        }
        int length = message.length();
        String strValueOf = String.valueOf(zzgzbVar);
        return ij6.q(new StringBuilder(length + 17 + strValueOf.length()), message, "\nsniff failures: ", strValueOf);
    }
}
