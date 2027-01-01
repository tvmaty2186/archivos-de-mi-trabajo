package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcue implements zzdex {
    private final zzfnh zza;

    public zzcue(zzfnh zzfnhVar) {
        this.zza = zzfnhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdex
    public final void zza(@Nullable Context context) {
        try {
            this.zza.zzi();
        } catch (zzfmq e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Cannot invoke onPause for the mediation adapter.", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdex
    public final void zzb(@Nullable Context context) {
        try {
            zzfnh zzfnhVar = this.zza;
            zzfnhVar.zzj();
            if (context != null) {
                zzfnhVar.zzp(context);
            }
        } catch (zzfmq e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Cannot invoke onResume for the mediation adapter.", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdex
    public final void zzc(@Nullable Context context) {
        try {
            this.zza.zzf();
        } catch (zzfmq e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Cannot invoke onDestroy for the mediation adapter.", e);
        }
    }
}
