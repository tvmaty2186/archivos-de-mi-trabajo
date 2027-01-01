package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.Clock;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.k5c;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzdda implements zzdfq, zzdex, zzdew {
    zzcbe zza;
    zzcbe zzb;
    private final Context zzc;
    private final zzflq zzd;

    @Nullable
    private final zzcly zze;
    private final Clock zzf;
    private final zzeaw zzg;

    @Nullable
    private final String zzh;
    private final zzdct zzi;

    public zzdda(Context context, zzflq zzflqVar, @Nullable zzcly zzclyVar, zzcak zzcakVar, @Nullable zzfmb zzfmbVar, Clock clock, zzeaw zzeawVar, zzdct zzdctVar) {
        this.zzc = context;
        this.zzd = zzflqVar;
        this.zze = zzclyVar;
        this.zzf = clock;
        this.zzg = zzeawVar;
        this.zzi = zzdctVar;
        this.zzh = zzfmbVar.zzb.zzb.zzb;
    }

    private final void zze(boolean z, boolean z2) {
        zzcly zzclyVar;
        Activity activityZzj;
        zzcal zzcalVar = this.zzd.zzad;
        if (zzcalVar == null) {
            return;
        }
        if (z) {
            String str = zzcalVar.zze;
            if (!TextUtils.isEmpty(str)) {
                Bundle bundleF = k5c.f("targetPackage", str);
                bundleF.putString("referrer", zzcalVar.zzg);
                bundleF.putBundle("extra_query_params", zzcalVar.zzh);
                if (z2 && (zzclyVar = this.zze) != null && (activityZzj = zzclyVar.zzj()) != null && activityZzj.getWindow() != null && activityZzj.getWindow().getDecorView() != null) {
                    bundleF.putBinder("window_token", activityZzj.getWindow().getDecorView().getWindowToken());
                }
                zzf(bundleF, "ppfla");
                return;
            }
        }
        zzf(null, "ppwla");
    }

    private final void zzf(@Nullable Bundle bundle, String str) {
        try {
            zzdcz zzdczVar = new zzdcz(this, str, this.zzf.elapsedRealtime());
            ArrayList arrayList = new ArrayList();
            if (bundle != null) {
                arrayList.add(bundle);
            }
            this.zzi.zza(this.zzc, arrayList, zzdczVar);
        } catch (Throwable th) {
            zzi(th, "invokeHsdpPrewarmOrPrefetch");
        }
    }

    private final void zzi(Throwable th, String str) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoS)).booleanValue()) {
            if (this.zzb == null) {
                this.zzb = zzcbc.zzc(this.zzc);
            }
            this.zzb.zzh(th, "HsdpServiceUnsampled.".concat(str));
        } else {
            if (this.zza == null) {
                this.zza = zzcbc.zza(this.zzc);
            }
            this.zza.zzh(th, "HsdpService.".concat(str));
        }
    }

    private final boolean zzj() {
        zzcal zzcalVar;
        return ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoN)).booleanValue() && (zzcalVar = this.zzd.zzad) != null && zzcalVar.zzd;
    }

    private final boolean zzk(int i2) {
        zzcal zzcalVar = this.zzd.zzad;
        return (zzcalVar == null || (zzcalVar.zzf & i2) == 0) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.zzdex
    public final void zzc(@Nullable Context context) {
        zzcal zzcalVar = this.zzd.zzad;
        if (zzcalVar == null || !zzj()) {
            return;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoQ)).booleanValue()) {
            String str = zzcalVar.zze;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                this.zzi.zzb(this.zzc, str);
            } catch (Throwable th) {
                zzi(th, "invokeEndSession");
            }
        }
    }

    public final /* synthetic */ void zzd(String str, long j, String str2, Bundle bundle) {
        String string = bundle != null ? new com.google.android.gms.ads.internal.util.client.zzf().zzn(bundle, new JSONObject()).toString() : null;
        zzeaw zzeawVar = this.zzg;
        long jElapsedRealtime = this.zzf.elapsedRealtime() - j;
        String str3 = this.zzh;
        String strEncodeToString = string != null ? Base64.encodeToString(string.getBytes(), 1) : null;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoR)).booleanValue()) {
            zzeav zzeavVarZza = zzeawVar.zza();
            zzeavVarZza.zzc(HandleInvocationsFromAdViewer.KEY_ACTION, str);
            zzeavVarZza.zzc("ppwpfl", String.valueOf(jElapsedRealtime));
            zzeavVarZza.zzc("ppwpfst", str2);
            if (str3 != null) {
                zzeavVarZza.zzc("gqi", str3);
            }
            if (strEncodeToString != null) {
                zzeavVarZza.zzc("ppwpferr", strEncodeToString);
            }
            zzeavVarZza.zzf();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdew
    public final void zzds() {
        zzcal zzcalVar = this.zzd.zzad;
        if (zzcalVar == null || !zzcalVar.zza) {
            return;
        }
        if (zzj()) {
            if (zzk(4)) {
                zze(zzk(8), ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoT)).booleanValue());
                return;
            }
            return;
        }
        if (zzk(256)) {
            ArrayList arrayList = new ArrayList();
            if (zzk(512)) {
                String str = zzcalVar.zzb;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                arrayList.add(str);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdfq
    public final void zzg() {
        zzcal zzcalVar = this.zzd.zzad;
        if (zzcalVar == null || !zzcalVar.zza) {
            return;
        }
        if (zzj()) {
            if (zzk(1)) {
                zze(zzk(2), ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoU)).booleanValue());
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        String str = zzcalVar.zzb;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        arrayList.add(str);
    }

    @Override // com.google.android.gms.internal.ads.zzdex
    public final void zza(@Nullable Context context) {
    }

    @Override // com.google.android.gms.internal.ads.zzdex
    public final void zzb(@Nullable Context context) {
    }
}
