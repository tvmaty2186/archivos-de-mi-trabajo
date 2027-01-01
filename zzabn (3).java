package com.google.ads.interactivemedia.v3.internal;

import defpackage.gha;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzabn extends zzabo {
    final /* synthetic */ zzabt zza;
    private int zzb;
    private final int zzc;

    public zzabn(zzabt zzabtVar) {
        Objects.requireNonNull(zzabtVar);
        this.zza = zzabtVar;
        this.zzb = 0;
        this.zzc = zzabtVar.zzc();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb < this.zzc;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabq
    public final byte zza() {
        int i2 = this.zzb;
        if (i2 < this.zzc) {
            this.zzb = i2 + 1;
            return this.zza.zzb(i2);
        }
        gha.e();
        return (byte) 0;
    }
}
