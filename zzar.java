package com.google.android.gms.ads.nonagon.signalgeneration;

import androidx.annotation.Nullable;
import com.google.android.gms.internal.ads.zzdmy;
import com.google.android.gms.internal.ads.zzhed;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzar implements zzhed {
    final /* synthetic */ zzdmy zza;

    public zzar(zzdmy zzdmyVar) {
        this.zza = zzdmyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        this.zza.zzb(th.getMessage());
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* synthetic */ void zzb(@Nullable Object obj) {
        this.zza.zza((zzbc) obj);
    }
}
