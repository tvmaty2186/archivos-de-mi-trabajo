package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbig extends zzcha {
    final /* synthetic */ zzbim zza;

    public zzbig(zzbim zzbimVar) {
        Objects.requireNonNull(zzbimVar);
        this.zza = zzbimVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcha, java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        this.zza.zzb();
        return super.cancel(z);
    }
}
