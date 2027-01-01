package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import defpackage.zu5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzenq implements zzdoz {
    private final VersionInfoParcel zza;
    private final zu5 zzb;
    private final zzflq zzc;
    private final zzcly zzd;
    private final zzfmj zze;
    private final zzbqv zzf;
    private final boolean zzg;
    private final zzemc zzh;
    private final zzeaw zzi;

    public zzenq(VersionInfoParcel versionInfoParcel, zu5 zu5Var, zzflq zzflqVar, zzcly zzclyVar, zzfmj zzfmjVar, boolean z, zzbqv zzbqvVar, zzemc zzemcVar, zzeaw zzeawVar) {
        this.zza = versionInfoParcel;
        this.zzb = zu5Var;
        this.zzc = zzflqVar;
        this.zzd = zzclyVar;
        this.zze = zzfmjVar;
        this.zzg = z;
        this.zzf = zzbqvVar;
        this.zzh = zzemcVar;
        this.zzi = zzeawVar;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006c  */
    @Override // com.google.android.gms.internal.ads.zzdoz
    public final void zza(boolean z, Context context, zzdep zzdepVar) {
        boolean z2;
        zzcwb zzcwbVar = (zzcwb) zzheh.zzu(this.zzb);
        zzcly zzclyVar = this.zzd;
        zzclyVar.zzag(true);
        boolean z3 = this.zzg;
        boolean zZzc = z3 ? this.zzf.zzc(true) : true;
        boolean z4 = false;
        if (!z3) {
            z2 = z4;
        } else if (this.zzf.zzd()) {
            z4 = true;
            z2 = z4;
        } else {
            z2 = false;
            z4 = true;
        }
        float fZze = z4 ? this.zzf.zze() : 0.0f;
        zzflq zzflqVar = this.zzc;
        com.google.android.gms.ads.internal.zzl zzlVar = new com.google.android.gms.ads.internal.zzl(zZzc, true, z2, fZze, -1, z, zzflqVar.zzO, false);
        if (zzdepVar != null) {
            zzdepVar.zzb();
        }
        com.google.android.gms.ads.internal.zzt.zzb();
        zzdoo zzdooVarZzj = zzcwbVar.zzj();
        int i2 = zzflqVar.zzQ;
        if (i2 == -1) {
            com.google.android.gms.ads.internal.client.zzx zzxVar = this.zze.zzk;
            if (zzxVar == null) {
                int i3 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzd("Error setting app open orientation; no targeting orientation available.");
            } else {
                int i4 = zzxVar.zza;
                if (i4 == 1) {
                    i2 = 7;
                } else if (i4 == 2) {
                    i2 = 6;
                } else {
                    int i5 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzd("Error setting app open orientation; no targeting orientation available.");
                }
            }
        }
        VersionInfoParcel versionInfoParcel = this.zza;
        String str = zzflqVar.zzB;
        zzflv zzflvVar = zzflqVar.zzs;
        com.google.android.gms.ads.internal.overlay.zzn.zza(context, new AdOverlayInfoParcel(null, zzdooVarZzj, null, zzclyVar, i2, versionInfoParcel, str, zzlVar, zzflvVar.zzb, zzflvVar.zza, this.zze.zzg, zzdepVar, zzflqVar.zzb() ? this.zzh : null, zzclyVar.zzn()), true, this.zzi);
    }

    @Override // com.google.android.gms.internal.ads.zzdoz
    @Nullable
    public final zzflq zzb() {
        return this.zzc;
    }
}
