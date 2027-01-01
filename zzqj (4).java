package com.google.ads.interactivemedia.v3.internal;

import defpackage.cp;
import defpackage.gha;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzqj implements Iterator {
    final /* synthetic */ zzqk zza;
    private int zzb;
    private int zzc;
    private int zzd;
    private int zze;

    public zzqj(zzqk zzqkVar) {
        Objects.requireNonNull(zzqkVar);
        this.zza = zzqkVar;
        this.zzb = zzqkVar.zzb.zzm();
        this.zzc = -1;
        zzql zzqlVar = zzqkVar.zzb;
        this.zzd = zzqlVar.zzd;
        this.zze = zzqlVar.zzc;
    }

    private final void zza() {
        if (this.zza.zzb.zzd == this.zzd) {
            return;
        }
        cp.m();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        zza();
        return this.zzb != -2 && this.zze > 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            gha.e();
            return null;
        }
        zzqk zzqkVar = this.zza;
        Object objZza = zzqkVar.zza(this.zzb);
        this.zzc = this.zzb;
        this.zzb = zzqkVar.zzb.zzn()[this.zzb];
        this.zze--;
        return objZza;
    }

    @Override // java.util.Iterator
    public final void remove() {
        zza();
        zzpn.zze(this.zzc != -1, "no calls to next() since the last call to remove()");
        int i2 = this.zzc;
        zzql zzqlVar = this.zza.zzb;
        zzqlVar.zzh(i2, zzqm.zzb(zzqlVar.zza[i2]));
        if (this.zzb == zzqlVar.zzc) {
            this.zzb = this.zzc;
        }
        this.zzc = -1;
        this.zzd = zzqlVar.zzd;
    }
}
