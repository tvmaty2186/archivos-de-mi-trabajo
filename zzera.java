package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzera implements zzdoz {
    final /* synthetic */ zzeng zza;
    final /* synthetic */ zzflq zzb;

    public zzera(zzerb zzerbVar, zzeng zzengVar, zzflq zzflqVar) {
        this.zza = zzengVar;
        this.zzb = zzflqVar;
        Objects.requireNonNull(zzerbVar);
    }

    @Override // com.google.android.gms.internal.ads.zzdoz
    public final void zza(boolean z, Context context, @Nullable zzdep zzdepVar) throws zzdoy {
        try {
            zzfnh zzfnhVar = (zzfnh) this.zza.zzb;
            zzfnhVar.zzs(z);
            zzfnhVar.zzw(context);
        } catch (zzfmq e) {
            throw new zzdoy(e.getCause());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdoz
    @Nullable
    public final zzflq zzb() {
        return this.zzb;
    }
}
