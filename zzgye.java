package com.google.android.gms.internal.ads;

import defpackage.cp;
import defpackage.gha;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
abstract class zzgye implements Iterator {
    int zzb;
    int zzc;
    int zzd;
    final /* synthetic */ zzgyi zze;

    public /* synthetic */ zzgye(zzgyi zzgyiVar, byte[] bArr) {
        Objects.requireNonNull(zzgyiVar);
        this.zze = zzgyiVar;
        this.zzb = zzgyiVar.zzs();
        this.zzc = zzgyiVar.zzf();
        this.zzd = -1;
    }

    private final void zzb() {
        if (this.zze.zzs() == this.zzb) {
            return;
        }
        cp.m();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzc >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        zzb();
        if (!hasNext()) {
            gha.e();
            return null;
        }
        int i2 = this.zzc;
        this.zzd = i2;
        Object objZza = zza(i2);
        this.zzc = this.zze.zzg(this.zzc);
        return objZza;
    }

    @Override // java.util.Iterator
    public final void remove() {
        zzb();
        zzgvz.zzi(this.zzd >= 0, "no calls to next() since the last call to remove()");
        this.zzb += 32;
        int i2 = this.zzd;
        zzgyi zzgyiVar = this.zze;
        zzgyiVar.remove(zzgyiVar.zzo(i2));
        this.zzc--;
        this.zzd = -1;
    }

    public abstract Object zza(int i2);
}
