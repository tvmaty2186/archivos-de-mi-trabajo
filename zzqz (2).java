package com.google.android.gms.internal.pal;

import defpackage.j2b;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzqz {
    private HashMap zza = new HashMap();

    public final zzrb zza() {
        if (this.zza == null) {
            j2b.h("cannot call build() twice");
            return null;
        }
        zzrb zzrbVar = new zzrb(Collections.unmodifiableMap(this.zza), null);
        this.zza = null;
        return zzrbVar;
    }
}
