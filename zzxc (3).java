package com.google.ads.interactivemedia.v3.internal;

import com.facebook.g0;
import defpackage.cp;
import defpackage.gha;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
abstract class zzxc implements Iterator {
    zzxd zza;
    zzxd zzb;
    int zzc;
    final /* synthetic */ zzxe zzd;

    public zzxc(zzxe zzxeVar) {
        Objects.requireNonNull(zzxeVar);
        this.zzd = zzxeVar;
        this.zza = zzxeVar.zzd.zzd;
        this.zzb = null;
        this.zzc = zzxeVar.zzc;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza != this.zzd.zzd;
    }

    @Override // java.util.Iterator
    public final void remove() {
        zzxd zzxdVar = this.zzb;
        if (zzxdVar == null) {
            g0.e();
            return;
        }
        zzxe zzxeVar = this.zzd;
        zzxeVar.zzd(zzxdVar, true);
        this.zzb = null;
        this.zzc = zzxeVar.zzc;
    }

    public final zzxd zza() {
        zzxe zzxeVar = this.zzd;
        zzxd zzxdVar = this.zza;
        if (zzxdVar == zzxeVar.zzd) {
            gha.e();
            return null;
        }
        if (zzxeVar.zzc != this.zzc) {
            cp.m();
            return null;
        }
        this.zza = zzxdVar.zzd;
        this.zzb = zzxdVar;
        return zzxdVar;
    }
}
