package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdcf implements zzdhi, zzdmv {
    private final Context zza;
    private final zzfmj zzb;
    private final VersionInfoParcel zzc;
    private final com.google.android.gms.ads.internal.util.zzg zzd;
    private final zzedh zze;
    private final zzfrw zzf;
    private final zzeec zzg;

    public zzdcf(Context context, zzfmj zzfmjVar, VersionInfoParcel versionInfoParcel, com.google.android.gms.ads.internal.util.zzg zzgVar, zzedh zzedhVar, zzfrw zzfrwVar, zzeec zzeecVar) {
        this.zza = context;
        this.zzb = zzfmjVar;
        this.zzc = versionInfoParcel;
        this.zzd = zzgVar;
        this.zze = zzedhVar;
        this.zzf = zzfrwVar;
        this.zzg = zzeecVar;
    }

    private final void zzc() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfi)).booleanValue()) {
            com.google.android.gms.ads.internal.util.zzg zzgVar = this.zzd;
            Context context = this.zza;
            VersionInfoParcel versionInfoParcel = this.zzc;
            zzfmj zzfmjVar = this.zzb;
            zzfrw zzfrwVar = this.zzf;
            zzeec zzeecVar = this.zzg;
            com.google.android.gms.ads.internal.zzt.zzl().zzb(context, versionInfoParcel, zzfmjVar.zzg, zzgVar.zzi(), zzfrwVar, zzeecVar.zzs());
        }
        this.zze.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzdmv
    public final void zzd(@Nullable com.google.android.gms.ads.nonagon.signalgeneration.zzbc zzbcVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfj)).booleanValue()) {
            zzc();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdhi
    public final void zzdQ(zzcch zzcchVar) {
        zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzdhi
    public final void zzdR(zzfmb zzfmbVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzdmv
    public final void zze(@Nullable String str) {
    }
}
