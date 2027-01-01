package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhow {
    private HashMap zza = new HashMap();

    public final zzhox zza() {
        if (this.zza == null) {
            j2b.h("cannot call build() twice");
            return null;
        }
        zzhox zzhoxVar = new zzhox(Collections.unmodifiableMap(this.zza), null);
        this.zza = null;
        return zzhoxVar;
    }
}
