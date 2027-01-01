package com.google.android.gms.internal.ads;

import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdnt implements zzipf {
    private final zzdno zza;

    private zzdnt(zzdno zzdnoVar) {
        this.zza = zzdnoVar;
    }

    public static zzdnt zzc(zzdno zzdnoVar) {
        return new zzdnt(zzdnoVar);
    }

    @Nullable
    public final View zza() {
        return this.zza.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    @Nullable
    public final /* synthetic */ Object zzb() {
        return this.zza.zzd();
    }
}
