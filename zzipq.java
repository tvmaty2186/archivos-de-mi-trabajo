package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzipq {
    private final List zza;
    private final List zzb;

    public /* synthetic */ zzipq(int i2, int i3, zzipp zzippVar) {
        this.zza = zzipc.zza(i2);
        this.zzb = zzipc.zza(i3);
    }

    public final zzipq zza(zzipo zzipoVar) {
        this.zza.add(zzipoVar);
        return this;
    }

    public final zzipq zzb(zzipo zzipoVar) {
        this.zzb.add(zzipoVar);
        return this;
    }

    public final zzipr zzc() {
        return new zzipr(this.zza, this.zzb, null);
    }
}
