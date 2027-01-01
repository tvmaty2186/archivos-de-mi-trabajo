package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzfwa extends zzcds {

    @Nullable
    private zzcdm zza;

    @Nullable
    private zzfuk zzb;

    @Nullable
    private String zzc;

    public zzfwa(zzcdm zzcdmVar, zzfuk zzfukVar, String str) {
        this.zza = zzcdmVar;
        this.zzb = zzfukVar;
        this.zzc = str;
    }

    @Override // com.google.android.gms.internal.ads.zzcdt
    public final void zze() {
        zzfuk zzfukVar = this.zzb;
        zzcdm zzcdmVar = this.zza;
        if (zzcdmVar == null || zzfukVar == null) {
            return;
        }
        zzfukVar.zza(zzcdmVar);
        this.zza = null;
        this.zzb = null;
        this.zzc = null;
    }

    @Override // com.google.android.gms.internal.ads.zzcdt
    public final void zzf(int i2) {
        this.zza = null;
        this.zzb = null;
        this.zzc = null;
    }

    @Override // com.google.android.gms.internal.ads.zzcdt
    public final void zzg(com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzfuk zzfukVar = this.zzb;
        if (this.zza == null || zzfukVar == null) {
            return;
        }
        String string = zzeVar.zzb().toString();
        String str = this.zzc;
        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 51 + String.valueOf(str).length());
        sb.append("Failed to load rewarded ad with error: ");
        sb.append(string);
        sb.append(", adUnitId: ");
        sb.append(str);
        com.google.android.gms.ads.internal.util.client.zzo.zzi(sb.toString());
        ((zzfvj) zzfukVar).zza.zzI(zzeVar);
        this.zza = null;
        this.zzb = null;
        this.zzc = null;
    }
}
