package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import defpackage.uy;
import defpackage.v10;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdpa implements zzdfq, com.google.android.gms.ads.internal.overlay.zzr, zzdew {

    @Nullable
    zzemy zza;
    private final Context zzb;

    @Nullable
    private final zzcly zzc;
    private final zzflq zzd;
    private final VersionInfoParcel zze;
    private final zzemw zzf;

    public zzdpa(Context context, @Nullable zzcly zzclyVar, zzflq zzflqVar, VersionInfoParcel versionInfoParcel, zzemw zzemwVar) {
        this.zzb = context;
        this.zzc = zzclyVar;
        this.zzd = zzflqVar;
        this.zze = versionInfoParcel;
        this.zzf = zzemwVar;
    }

    private final boolean zzl() {
        return ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgA)).booleanValue() && this.zzf.zzb();
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdX(int i2) {
        this.zza = null;
    }

    @Override // com.google.android.gms.internal.ads.zzdew
    public final void zzds() {
        zzcly zzclyVar;
        if (zzl()) {
            this.zzf.zzd();
        } else {
            if (this.zza == null || (zzclyVar = this.zzc) == null) {
                return;
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgD)).booleanValue()) {
                zzclyVar.zze("onSdkImpression", new uy(0));
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdfq
    public final void zzg() {
        zzcly zzclyVar;
        zzemv zzemvVar;
        zzemu zzemuVar;
        zzflq zzflqVar = this.zzd;
        if (!zzflqVar.zzT || (zzclyVar = this.zzc) == null) {
            return;
        }
        if (com.google.android.gms.ads.internal.zzt.zzu().zza(this.zzb)) {
            if (zzl()) {
                this.zzf.zzc();
                return;
            }
            VersionInfoParcel versionInfoParcel = this.zze;
            int i2 = versionInfoParcel.buddyApkVersion;
            int i3 = versionInfoParcel.clientJarVersion;
            String strD = v10.d(i2, i3, ".", new StringBuilder(String.valueOf(i2).length() + 1 + String.valueOf(i3).length()));
            zzfmm zzfmmVar = zzflqVar.zzV;
            String strZza = zzfmmVar.zza();
            if (zzfmmVar.zzc() == 1) {
                zzemuVar = zzemu.VIDEO;
                zzemvVar = zzemv.DEFINED_BY_JAVASCRIPT;
            } else {
                zzemvVar = zzflqVar.zzY == 2 ? zzemv.UNSPECIFIED : zzemv.BEGIN_TO_RENDER;
                zzemuVar = zzemu.HTML_DISPLAY;
            }
            zzemu zzemuVar2 = zzemuVar;
            zzemv zzemvVar2 = zzemvVar;
            com.google.android.gms.ads.internal.zzt.zzu();
            zzemy zzemyVarZzm = zzems.zzm(strD, zzclyVar.zzD(), "", "javascript", strZza, "Google", zzemvVar2, zzemuVar2, zzflqVar.zzal);
            this.zza = zzemyVarZzm;
            if (zzemyVarZzm != null) {
                zzfwg zzfwgVarZza = zzemyVarZzm.zza();
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgz)).booleanValue()) {
                    com.google.android.gms.ads.internal.zzt.zzu().zzg(zzfwgVarZza, zzclyVar.zzD());
                    Iterator it = zzclyVar.zzF().iterator();
                    while (it.hasNext()) {
                        com.google.android.gms.ads.internal.zzt.zzu().zzf(zzfwgVarZza, (View) it.next());
                    }
                } else {
                    com.google.android.gms.ads.internal.zzt.zzu().zzg(zzfwgVarZza, zzclyVar.zzE());
                }
                zzclyVar.zzak(this.zza);
                com.google.android.gms.ads.internal.zzt.zzu().zzd(zzfwgVarZza);
                zzclyVar.zze("onSdkLoaded", new uy(0));
            }
        }
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzh() {
        zzcly zzclyVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgD)).booleanValue() || (zzclyVar = this.zzc) == null) {
            return;
        }
        if (this.zza != null || zzl()) {
            if (this.zza != null) {
                zzclyVar.zze("onSdkImpression", new uy(0));
            } else {
                this.zzf.zzd();
            }
        }
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdA() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdW() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdp() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdq() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdr() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdw() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdx() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdy() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdz() {
    }
}
