package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.mbridge.msdk.MBridgeConstans;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzemw {
    private final Context zza;
    private final VersionInfoParcel zzb;
    private final zzflq zzc;

    @Nullable
    private final zzcly zzd;
    private final zzeaw zze;

    @Nullable
    private zzfwu zzf;

    public zzemw(Context context, VersionInfoParcel versionInfoParcel, zzflq zzflqVar, @Nullable zzcly zzclyVar, zzeaw zzeawVar) {
        this.zza = context;
        this.zzb = versionInfoParcel;
        this.zzc = zzflqVar;
        this.zzd = zzclyVar;
        this.zze = zzeawVar;
    }

    public final synchronized boolean zza(boolean z) {
        zzcly zzclyVar;
        zzflq zzflqVar = this.zzc;
        if (zzflqVar.zzT) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgx)).booleanValue()) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgA)).booleanValue() && (zzclyVar = this.zzd) != null) {
                    if (this.zzf != null) {
                        int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzi("Omid javascript session service already started for ad.");
                        return false;
                    }
                    if (!com.google.android.gms.ads.internal.zzt.zzu().zza(this.zza)) {
                        int i3 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzi("Unable to initialize omid.");
                        return false;
                    }
                    if (zzflqVar.zzV.zzb()) {
                        zzfwu zzfwuVarZzh = com.google.android.gms.ads.internal.zzt.zzu().zzh(this.zzb, zzclyVar.zzD(), true);
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgB)).booleanValue()) {
                            zzeaw zzeawVar = this.zze;
                            String str = zzfwuVarZzh != null ? "1" : MBridgeConstans.ENDCARD_URL_TYPE_PL;
                            zzeav zzeavVarZza = zzeawVar.zza();
                            zzeavVarZza.zzc("omid_js_session_success", str);
                            zzeavVarZza.zzd();
                        }
                        if (zzfwuVarZzh == null) {
                            int i4 = com.google.android.gms.ads.internal.util.zze.zza;
                            com.google.android.gms.ads.internal.util.client.zzo.zzi("Unable to create javascript session service.");
                            return false;
                        }
                        int i5 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzh("Created omid javascript session service.");
                        this.zzf = zzfwuVarZzh;
                        zzclyVar.zzal(this);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final synchronized boolean zzb() {
        return this.zzf != null;
    }

    public final synchronized void zzc() {
        zzcly zzclyVar;
        try {
            zzfwu zzfwuVar = this.zzf;
            if (zzfwuVar == null || (zzclyVar = this.zzd) == null) {
                return;
            }
            Iterator it = zzclyVar.zzF().iterator();
            while (it.hasNext()) {
                com.google.android.gms.ads.internal.zzt.zzu().zzj(zzfwuVar, (View) it.next());
            }
            zzclyVar.zze("onSdkLoaded", zzgze.zza());
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void zzd() {
        zzcly zzclyVar;
        if (this.zzf == null || (zzclyVar = this.zzd) == null) {
            return;
        }
        zzclyVar.zze("onSdkImpression", zzgze.zza());
    }

    public final synchronized void zze(zzfwt zzfwtVar) {
        zzcly zzclyVar;
        zzfwu zzfwuVar = this.zzf;
        if (zzfwuVar == null || (zzclyVar = this.zzd) == null) {
            return;
        }
        com.google.android.gms.ads.internal.zzt.zzu().zzi(zzfwuVar, zzfwtVar);
        this.zzf = null;
        zzclyVar.zzal(null);
    }

    public final synchronized void zzf(View view) {
        zzfwu zzfwuVar = this.zzf;
        if (zzfwuVar != null) {
            com.google.android.gms.ads.internal.zzt.zzu().zzj(zzfwuVar, view);
        }
    }
}
