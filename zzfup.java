package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzfup extends zzbhm {

    @Nullable
    private zzfuk zza;

    @Nullable
    private String zzb;

    public zzfup(zzfuk zzfukVar, String str) {
        this.zza = zzfukVar;
        this.zzb = str;
    }

    @Override // com.google.android.gms.internal.ads.zzbhn
    public final void zza(zzbhk zzbhkVar) {
        zzfuk zzfukVar = this.zza;
        if (zzfukVar == null) {
            return;
        }
        zzfukVar.zza(zzbhkVar);
        this.zza = null;
        this.zzb = null;
    }

    @Override // com.google.android.gms.internal.ads.zzbhn
    public final void zzb(int i2) {
        this.zza = null;
        this.zzb = null;
    }

    @Override // com.google.android.gms.internal.ads.zzbhn
    public final void zzc(com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzfuk zzfukVar = this.zza;
        if (zzfukVar == null) {
            return;
        }
        String string = zzeVar.zzb().toString();
        String str = this.zzb;
        StringBuilder sb = new StringBuilder(string.length() + 60 + String.valueOf(str).length());
        sb.append("Failed to load app open ad with error parcel: ");
        sb.append(string);
        sb.append(" for ad unit: ");
        sb.append(str);
        com.google.android.gms.ads.internal.util.client.zzo.zzi(sb.toString());
        ((zzfvj) zzfukVar).zza.zzI(zzeVar);
        this.zza = null;
        this.zzb = null;
    }
}
