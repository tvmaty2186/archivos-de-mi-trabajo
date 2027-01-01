package com.google.android.gms.internal.ads;

import defpackage.gha;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zziiv extends zzifq {
    final zziix zza;
    zzifs zzb;
    final /* synthetic */ zziiy zzc;

    public zziiv(zziiy zziiyVar) {
        Objects.requireNonNull(zziiyVar);
        this.zzc = zziiyVar;
        this.zza = new zziix(zziiyVar, null);
        this.zzb = zzb();
    }

    private final zzifs zzb() {
        zziix zziixVar = this.zza;
        if (zziixVar.hasNext()) {
            return zziixVar.next().iterator();
        }
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb != null;
    }

    @Override // com.google.android.gms.internal.ads.zzifs
    public final byte zza() {
        zzifs zzifsVar = this.zzb;
        if (zzifsVar == null) {
            gha.e();
            return (byte) 0;
        }
        byte bZza = zzifsVar.zza();
        if (!this.zzb.hasNext()) {
            this.zzb = zzb();
        }
        return bZza;
    }
}
