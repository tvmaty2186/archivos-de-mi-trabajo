package com.google.ads.interactivemedia.v3.internal;

import com.google.android.gms.common.internal.ShowFirstParty;
import defpackage.jl5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@ShowFirstParty
public final class zzms extends Exception {
    private final int zza;

    public zzms(int i2) {
        super(jl5.j(new StringBuilder(String.valueOf(i2).length() + 23), "Signal SDK error code: ", i2));
        this.zza = i2;
    }

    public final int zza() {
        return this.zza;
    }
}
