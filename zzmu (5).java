package com.google.ads.interactivemedia.v3.internal;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzmu extends zzmi {
    final /* synthetic */ TaskCompletionSource zza;

    public zzmu(zzmy zzmyVar, TaskCompletionSource taskCompletionSource) {
        this.zza = taskCompletionSource;
        Objects.requireNonNull(zzmyVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzmj
    public final void zzb(Bundle bundle) {
        this.zza.trySetResult(bundle.getString("newToken"));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzmj
    public final void zzc(int i2) {
        this.zza.trySetException(new zzms(i2));
    }
}
