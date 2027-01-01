package com.google.android.gms.internal.ads;

import com.facebook.g0;
import defpackage.cp;
import defpackage.gha;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
abstract class zzier implements Iterator {
    zzies zza;
    zzies zzb;
    int zzc;
    final /* synthetic */ zziet zzd;

    public zzier(zziet zzietVar) {
        Objects.requireNonNull(zzietVar);
        this.zzd = zzietVar;
        this.zza = zzietVar.zzd.zzd;
        this.zzb = null;
        this.zzc = zzietVar.zzc;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza != this.zzd.zzd;
    }

    @Override // java.util.Iterator
    public final void remove() {
        zzies zziesVar = this.zzb;
        if (zziesVar == null) {
            g0.e();
            return;
        }
        zziet zzietVar = this.zzd;
        zzietVar.zzd(zziesVar, true);
        this.zzb = null;
        this.zzc = zzietVar.zzc;
    }

    public final zzies zza() {
        zziet zzietVar = this.zzd;
        zzies zziesVar = this.zza;
        if (zziesVar == zzietVar.zzd) {
            gha.e();
            return null;
        }
        if (zzietVar.zzc != this.zzc) {
            cp.m();
            return null;
        }
        this.zza = zziesVar.zzd;
        this.zzb = zziesVar;
        return zziesVar;
    }
}
