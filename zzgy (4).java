package com.google.android.gms.internal.pal;

import com.google.android.gms.common.internal.ShowFirstParty;
import defpackage.dv9;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
@ShowFirstParty
public final class zzgy extends Exception {
    private final int zza;

    public zzgy(int i2) {
        super(dv9.h("Signal SDK error code: ", i2));
        this.zza = i2;
    }

    public final int zza() {
        return this.zza;
    }
}
