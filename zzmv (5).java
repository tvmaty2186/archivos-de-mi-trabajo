package com.google.ads.interactivemedia.v3.internal;

import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzmv extends zzmg {
    final /* synthetic */ TaskCompletionSource zza;

    public zzmv(zzmy zzmyVar, TaskCompletionSource taskCompletionSource) {
        this.zza = taskCompletionSource;
        Objects.requireNonNull(zzmyVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzmh
    public final void zzb(zzmp zzmpVar) {
        this.zza.trySetResult(zzmpVar.zza());
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzmh
    public final void zzc(int i2) {
        this.zza.trySetException(new zzms(i2));
    }
}
