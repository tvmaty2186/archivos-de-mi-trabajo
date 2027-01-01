package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzyo extends zzahd {
    final /* synthetic */ zzza zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzyo(zzza zzzaVar, zzahr zzahrVar) {
        super(zzahrVar);
        Objects.requireNonNull(zzzaVar);
        this.zza = zzzaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzahd, com.google.android.gms.internal.ads.zzahr
    public final long zza() {
        return this.zza.zzR();
    }
}
