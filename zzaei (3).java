package com.google.ads.interactivemedia.v3.internal;

import defpackage.gha;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzaei extends zzabo {
    final zzaek zza;
    zzabq zzb;
    final /* synthetic */ zzael zzc;

    public zzaei(zzael zzaelVar) {
        Objects.requireNonNull(zzaelVar);
        this.zzc = zzaelVar;
        this.zza = new zzaek(zzaelVar, null);
        this.zzb = zzb();
    }

    private final zzabq zzb() {
        zzaek zzaekVar = this.zza;
        if (zzaekVar.hasNext()) {
            return zzaekVar.next().iterator();
        }
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb != null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabq
    public final byte zza() {
        zzabq zzabqVar = this.zzb;
        if (zzabqVar == null) {
            gha.e();
            return (byte) 0;
        }
        byte bZza = zzabqVar.zza();
        if (!this.zzb.hasNext()) {
            this.zzb = zzb();
        }
        return bZza;
    }
}
