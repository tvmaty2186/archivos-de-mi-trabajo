package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import defpackage.uy;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcyl implements zzdfq, zzdew {
    private final Context zza;

    @Nullable
    private final zzcly zzb;
    private final zzflq zzc;
    private final VersionInfoParcel zzd;

    @Nullable
    private zzemy zze;
    private boolean zzf;
    private final zzemw zzg;

    public zzcyl(Context context, @Nullable zzcly zzclyVar, zzflq zzflqVar, VersionInfoParcel versionInfoParcel, zzemw zzemwVar) {
        this.zza = context;
        this.zzb = zzclyVar;
        this.zzc = zzflqVar;
        this.zzd = versionInfoParcel;
        this.zzg = zzemwVar;
    }

    private final synchronized void zza() {
        zzcly zzclyVar;
        zzemv zzemvVar;
        zzemu zzemuVar;
        try {
            zzflq zzflqVar = this.zzc;
            if (zzflqVar.zzT && (zzclyVar = this.zzb) != null) {
                if (com.google.android.gms.ads.internal.zzt.zzu().zza(this.zza)) {
                    VersionInfoParcel versionInfoParcel = this.zzd;
                    int i2 = versionInfoParcel.buddyApkVersion;
                    int i3 = versionInfoParcel.clientJarVersion;
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 1 + String.valueOf(i3).length());
                    sb.append(i2);
                    sb.append(".");
                    sb.append(i3);
                    String string = sb.toString();
                    zzfmm zzfmmVar = zzflqVar.zzV;
                    String strZza = zzfmmVar.zza();
                    if (zzfmmVar.zzc() == 1) {
                        zzemuVar = zzemu.VIDEO;
                        zzemvVar = zzemv.DEFINED_BY_JAVASCRIPT;
                    } else {
                        int i4 = zzflqVar.zze;
                        zzemu zzemuVar2 = zzemu.HTML_DISPLAY;
                        zzemvVar = i4 == 1 ? zzemv.ONE_PIXEL : zzemv.BEGIN_TO_RENDER;
                        zzemuVar = zzemuVar2;
                    }
                    com.google.android.gms.ads.internal.zzt.zzu();
                    zzemy zzemyVarZzm = zzems.zzm(string, zzclyVar.zzD(), "", "javascript", strZza, "Google", zzemvVar, zzemuVar, zzflqVar.zzal);
                    this.zze = zzemyVarZzm;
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
                        zzclyVar.zzak(this.zze);
                        com.google.android.gms.ads.internal.zzt.zzu().zzd(zzfwgVarZza);
                        this.zzf = true;
                        zzclyVar.zze("onSdkLoaded", new uy(0));
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private final boolean zzb() {
        return ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgA)).booleanValue() && this.zzg.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzdew
    public final synchronized void zzds() {
        zzcly zzclyVar;
        if (zzb()) {
            this.zzg.zzd();
            return;
        }
        if (!this.zzf) {
            zza();
        }
        if (!this.zzc.zzT || this.zze == null || (zzclyVar = this.zzb) == null) {
            return;
        }
        zzclyVar.zze("onSdkImpression", new uy(0));
    }

    @Override // com.google.android.gms.internal.ads.zzdfq
    public final synchronized void zzg() {
        if (zzb()) {
            this.zzg.zzc();
        } else {
            if (this.zzf) {
                return;
            }
            zza();
        }
    }
}
