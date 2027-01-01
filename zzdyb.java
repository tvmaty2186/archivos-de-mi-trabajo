package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdyb implements zzdex {

    @Nullable
    private final zzcly zza;

    public zzdyb(@Nullable zzcly zzclyVar) {
        this.zza = zzclyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdex
    public final void zza(@Nullable Context context) {
        zzcly zzclyVar = this.zza;
        if (zzclyVar != null) {
            zzclyVar.onPause();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdex
    public final void zzb(@Nullable Context context) {
        zzcly zzclyVar = this.zza;
        if (zzclyVar != null) {
            zzclyVar.onResume();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdex
    public final void zzc(@Nullable Context context) {
        zzcly zzclyVar = this.zza;
        if (zzclyVar != null) {
            zzclyVar.destroy();
        }
    }
}
