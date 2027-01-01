package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zziep extends zzier {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zziep(zzieq zzieqVar) {
        super(zzieqVar.zza);
        Objects.requireNonNull(zzieqVar);
    }

    @Override // java.util.Iterator
    public final Object next() {
        return zza().zzf;
    }
}
