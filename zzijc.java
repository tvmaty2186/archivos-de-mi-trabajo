package com.google.android.gms.internal.ads;

import defpackage.gha;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzijc implements Iterator {
    final /* synthetic */ zzije zza;
    private int zzb;

    public /* synthetic */ zzijc(zzije zzijeVar, byte[] bArr) {
        Objects.requireNonNull(zzijeVar);
        this.zza = zzijeVar;
        this.zzb = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        zzije zzijeVar = this.zza;
        zzijeVar.zzd();
        return this.zzb + 1 < zzijeVar.zzg();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        zzije zzijeVar = this.zza;
        zzijeVar.zzd();
        if (!hasNext()) {
            gha.e();
            return null;
        }
        int i2 = this.zzb + 1;
        this.zzb = i2;
        return (zzijb) zzijeVar.zzf()[i2];
    }
}
