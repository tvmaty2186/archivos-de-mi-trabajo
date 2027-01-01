package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import defpackage.zu5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzeox implements zzdoz {
    private final Context zza;
    private final VersionInfoParcel zzb;
    private final zu5 zzc;
    private final zzflq zzd;
    private final zzcly zze;
    private final zzfmj zzf;
    private final zzbqv zzg;
    private final boolean zzh;
    private final zzemc zzi;
    private final zzeaw zzj;

    public zzeox(Context context, VersionInfoParcel versionInfoParcel, zu5 zu5Var, zzflq zzflqVar, zzcly zzclyVar, zzfmj zzfmjVar, boolean z, zzbqv zzbqvVar, zzemc zzemcVar, zzeaw zzeawVar) {
        this.zza = context;
        this.zzb = versionInfoParcel;
        this.zzc = zu5Var;
        this.zzd = zzflqVar;
        this.zze = zzclyVar;
        this.zzf = zzfmjVar;
        this.zzg = zzbqvVar;
        this.zzh = z;
        this.zzi = zzemcVar;
        this.zzj = zzeawVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdoz
    public final void zza(boolean z, Context context, zzdep zzdepVar) {
        boolean z2;
        zzdnl zzdnlVar = (zzdnl) zzheh.zzu(this.zzc);
        zzcly zzclyVar = this.zze;
        zzclyVar.zzag(true);
        boolean z3 = this.zzh;
        boolean z4 = false;
        boolean zZzc = z3 ? this.zzg.zzc(false) : false;
        com.google.android.gms.ads.internal.zzt.zzc();
        boolean zZzL = com.google.android.gms.ads.internal.util.zzs.zzL(this.zza);
        if (!z3) {
            z2 = z4;
        } else if (this.zzg.zzd()) {
            z4 = true;
            z2 = z4;
        } else {
            z2 = false;
            z4 = true;
        }
        float fZze = z4 ? this.zzg.zze() : 0.0f;
        zzflq zzflqVar = this.zzd;
        com.google.android.gms.ads.internal.zzl zzlVar = new com.google.android.gms.ads.internal.zzl(zZzc, zZzL, z2, fZze, -1, z, zzflqVar.zzO, false);
        if (zzdepVar != null) {
            zzdepVar.zzb();
        }
        com.google.android.gms.ads.internal.zzt.zzb();
        zzdoo zzdooVarZzj = zzdnlVar.zzj();
        int i2 = zzflqVar.zzQ;
        VersionInfoParcel versionInfoParcel = this.zzb;
        String str = zzflqVar.zzB;
        zzflv zzflvVar = zzflqVar.zzs;
        com.google.android.gms.ads.internal.overlay.zzn.zza(context, new AdOverlayInfoParcel(null, zzdooVarZzj, null, zzclyVar, i2, versionInfoParcel, str, zzlVar, zzflvVar.zzb, zzflvVar.zza, this.zzf.zzg, zzdepVar, zzflqVar.zzb() ? this.zzi : null, zzclyVar.zzn()), true, this.zzj);
    }

    @Override // com.google.android.gms.internal.ads.zzdoz
    @Nullable
    public final zzflq zzb() {
        return this.zzd;
    }
}
