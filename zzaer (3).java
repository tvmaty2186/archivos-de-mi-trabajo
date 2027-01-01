package com.google.ads.interactivemedia.v3.internal;

import defpackage.j2b;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzaer implements Iterator {
    final /* synthetic */ zzaet zza;
    private int zzb;
    private boolean zzc;
    private Iterator zzd;

    public /* synthetic */ zzaer(zzaet zzaetVar, byte[] bArr) {
        Objects.requireNonNull(zzaetVar);
        this.zza = zzaetVar;
        this.zzb = -1;
    }

    private final Iterator zza() {
        if (this.zzd == null) {
            this.zzd = this.zza.zzk().entrySet().iterator();
        }
        return this.zzd;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i2 = this.zzb + 1;
        zzaet zzaetVar = this.zza;
        if (i2 >= zzaetVar.zzj()) {
            return !zzaetVar.zzk().isEmpty() && zza().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.zzc = true;
        int i2 = this.zzb + 1;
        this.zzb = i2;
        zzaet zzaetVar = this.zza;
        return i2 < zzaetVar.zzj() ? (zzaeq) zzaetVar.zzi()[i2] : (Map.Entry) zza().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.zzc) {
            j2b.h("remove() was called before next()");
            return;
        }
        this.zzc = false;
        zzaet zzaetVar = this.zza;
        zzaetVar.zzh();
        int i2 = this.zzb;
        if (i2 >= zzaetVar.zzj()) {
            zza().remove();
        } else {
            this.zzb = i2 - 1;
            zzaetVar.zzg(i2);
        }
    }
}
