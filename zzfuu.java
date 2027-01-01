package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzfuu extends com.google.android.gms.ads.internal.client.zzbj {

    @Nullable
    private com.google.android.gms.ads.internal.client.zzbu zza;

    @Nullable
    private zzfuk zzb;

    @Nullable
    private String zzc;

    public zzfuu(com.google.android.gms.ads.internal.client.zzbu zzbuVar, zzfuk zzfukVar, String str) {
        this.zza = zzbuVar;
        this.zzb = zzfukVar;
        this.zzc = str;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbk
    public final void zza() {
        zzfuk zzfukVar = this.zzb;
        com.google.android.gms.ads.internal.client.zzbu zzbuVar = this.zza;
        if (zzbuVar == null || zzfukVar == null) {
            return;
        }
        zzfukVar.zza(zzbuVar);
        this.zza = null;
        this.zzb = null;
        this.zzc = null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbk
    public final void zzb(com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzfuk zzfukVar = this.zzb;
        if (this.zza == null || zzfukVar == null) {
            return;
        }
        String string = zzeVar.zzb().toString();
        String str = this.zzc;
        StringBuilder sb = new StringBuilder(string.length() + 57 + String.valueOf(str).length());
        sb.append("Failed to load interstitial ad with error: ");
        sb.append(string);
        sb.append(" for ad unit: ");
        sb.append(str);
        com.google.android.gms.ads.internal.util.client.zzo.zzi(sb.toString());
        ((zzfvj) zzfukVar).zza.zzI(zzeVar);
        this.zza = null;
        this.zzb = null;
        this.zzc = null;
    }
}
