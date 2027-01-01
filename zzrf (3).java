package com.google.ads.interactivemedia.v3.internal;

import defpackage.gha;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzrf extends zzsa {
    private final Object zza;
    private boolean zzb;

    public zzrf(Object obj) {
        this.zza = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.zzb;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.zzb) {
            gha.e();
            return null;
        }
        this.zzb = true;
        return this.zza;
    }
}
