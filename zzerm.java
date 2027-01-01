package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import defpackage.zu5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzerm implements zzdoz {
    private final Context zza;
    private final zzdxt zzb;
    private final zzfmj zzc;
    private final VersionInfoParcel zzd;
    private final zzflq zze;
    private final zu5 zzf;
    private final zzcly zzg;
    private final zzbqv zzh;
    private final boolean zzi;
    private final zzemc zzj;
    private final zzear zzk;
    private final zzeaw zzl;

    public zzerm(Context context, zzdxt zzdxtVar, zzfmj zzfmjVar, VersionInfoParcel versionInfoParcel, zzflq zzflqVar, zu5 zu5Var, zzcly zzclyVar, zzbqv zzbqvVar, boolean z, zzemc zzemcVar, zzear zzearVar, zzeaw zzeawVar) {
        this.zza = context;
        this.zzb = zzdxtVar;
        this.zzc = zzfmjVar;
        this.zzd = versionInfoParcel;
        this.zze = zzflqVar;
        this.zzf = zu5Var;
        this.zzg = zzclyVar;
        this.zzh = zzbqvVar;
        this.zzi = z;
        this.zzj = zzemcVar;
        this.zzk = zzearVar;
        this.zzl = zzeawVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdoz
    public final void zza(boolean z, Context context, zzdep zzdepVar) {
        boolean z2;
        zzdwy zzdwyVar = (zzdwy) zzheh.zzu(this.zzf);
        try {
            zzflq zzflqVar = this.zze;
            final zzcly zzclyVarZza = this.zzg;
            if (zzclyVarZza.zzaB()) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbG)).booleanValue()) {
                    zzclyVarZza = this.zzb.zza(this.zzc.zzf, null, null);
                    zzbrn.zzb(zzclyVarZza, zzdwyVar.zzk());
                    final zzdxx zzdxxVar = new zzdxx();
                    zzdwyVar.zzl().zzi(zzclyVarZza, true, this.zzi ? this.zzh : null, this.zzk);
                    zzclyVarZza.zzP().zzG(new zzcnv(zzdxxVar, zzclyVarZza) { // from class: com.google.android.gms.internal.ads.zzerl
                        private final /* synthetic */ zzcly zza;

                        {
                            this.zza = zzclyVarZza;
                        }

                        @Override // com.google.android.gms.internal.ads.zzcnv
                        public final /* synthetic */ void zza(boolean z3, int i2, String str, String str2) {
                            zzcly zzclyVar = this.zza;
                            zzclyVar.zzJ();
                            zzclyVar.zzP().zzq();
                        }
                    });
                    zzclyVarZza.zzP().zzH(new zzcnw() { // from class: com.google.android.gms.internal.ads.zzerk
                        @Override // com.google.android.gms.internal.ads.zzcnw
                        public final /* synthetic */ void zza() {
                            zzclyVarZza.zzI();
                        }
                    });
                    zzflv zzflvVar = zzflqVar.zzs;
                    zzclyVarZza.zzau(zzflvVar.zzb, zzflvVar.zza, null);
                }
            }
            zzcly zzclyVar = zzclyVarZza;
            zzclyVar.zzag(true);
            boolean z3 = this.zzi;
            boolean z4 = false;
            boolean zZzc = z3 ? this.zzh.zzc(false) : false;
            com.google.android.gms.ads.internal.zzt.zzc();
            boolean zZzL = com.google.android.gms.ads.internal.util.zzs.zzL(this.zza);
            if (!z3) {
                z2 = z4;
            } else if (this.zzh.zzd()) {
                z4 = true;
                z2 = z4;
            } else {
                z2 = false;
                z4 = true;
            }
            float fZze = z4 ? this.zzh.zze() : 0.0f;
            zzflq zzflqVar2 = this.zze;
            com.google.android.gms.ads.internal.zzl zzlVar = new com.google.android.gms.ads.internal.zzl(zZzc, zZzL, z2, fZze, -1, z, zzflqVar2.zzO, zzflqVar2.zzP);
            if (zzdepVar != null) {
                zzdepVar.zzb();
            }
            com.google.android.gms.ads.internal.zzt.zzb();
            zzdoo zzdooVarZzj = zzdwyVar.zzj();
            int i2 = zzflqVar2.zzQ;
            VersionInfoParcel versionInfoParcel = this.zzd;
            String str = zzflqVar2.zzB;
            zzflv zzflvVar2 = zzflqVar2.zzs;
            com.google.android.gms.ads.internal.overlay.zzn.zza(context, new AdOverlayInfoParcel(null, zzdooVarZzj, null, zzclyVar, i2, versionInfoParcel, str, zzlVar, zzflvVar2.zzb, zzflvVar2.zza, this.zzc.zzg, zzdepVar, zzflqVar2.zzb() ? this.zzj : null, zzclyVar.zzn()), true, this.zzl);
        } catch (zzcmn e) {
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdoz
    @Nullable
    public final zzflq zzb() {
        return this.zze;
    }
}
