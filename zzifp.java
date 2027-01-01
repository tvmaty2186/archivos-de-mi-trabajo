package com.google.android.gms.internal.ads;

import defpackage.gha;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzifp extends zzifq {
    final /* synthetic */ zzifx zza;
    private int zzb;
    private final int zzc;

    public zzifp(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zza = zzifxVar;
        this.zzb = 0;
        this.zzc = zzifxVar.zzb();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb < this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzifs
    public final byte zza() {
        int i2 = this.zzb;
        if (i2 < this.zzc) {
            this.zzb = i2 + 1;
            return this.zza.zza(i2);
        }
        gha.e();
        return (byte) 0;
    }
}
