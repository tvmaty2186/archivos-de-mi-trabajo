package com.google.android.gms.internal.ads;

import defpackage.jl5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzrc extends Exception {
    public final int zza;
    public final boolean zzb;

    public zzrc(int i2, boolean z) {
        super(jl5.j(new StringBuilder(String.valueOf(i2).length() + 26), "AudioOutput write failed: ", i2));
        this.zzb = z;
        this.zza = i2;
    }
}
