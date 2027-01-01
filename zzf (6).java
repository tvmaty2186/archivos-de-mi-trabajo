package com.google.android.gms.ads.internal;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.ads.zzbji;
import com.google.android.gms.internal.ads.zzbjr;
import com.google.android.gms.internal.ads.zzbvc;
import com.google.android.gms.internal.ads.zzbvg;
import com.google.android.gms.internal.ads.zzbvj;
import com.google.android.gms.internal.ads.zzbvm;
import com.google.android.gms.internal.ads.zzcgc;
import com.google.android.gms.internal.ads.zzcgv;
import com.google.android.gms.internal.ads.zzcgy;
import com.google.android.gms.internal.ads.zzeav;
import com.google.android.gms.internal.ads.zzeaw;
import com.google.android.gms.internal.ads.zzfrj;
import com.google.android.gms.internal.ads.zzfrw;
import com.google.android.gms.internal.ads.zzhdo;
import com.google.android.gms.internal.ads.zzheh;
import com.google.android.gms.internal.ads.zzher;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.zu5;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzf {
    private Context zza;
    private long zzb = 0;

    public static final /* synthetic */ zu5 zzd(Long l, zzeaw zzeawVar, zzfrj zzfrjVar, zzfrw zzfrwVar, JSONObject jSONObject) throws JSONException {
        boolean zOptBoolean = jSONObject.optBoolean("isSuccessful", false);
        if (zOptBoolean) {
            zzt.zzh().zzp().zzh(jSONObject.getString("appSettingsJson"));
            if (l != null) {
                zzf(zzeawVar, "cld_s", zzt.zzk().elapsedRealtime() - l.longValue());
            }
        }
        String strOptString = jSONObject.optString("errorReason", "");
        if (!TextUtils.isEmpty(strOptString)) {
            zzfrjVar.zzk(strOptString);
        }
        zzfrjVar.zzd(zOptBoolean);
        zzfrwVar.zzb(zzfrjVar.zzm());
        return zzheh.zza(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzf(zzeaw zzeawVar, String str, long j) {
        if (zzeawVar != null) {
            if (((Boolean) zzba.zzc().zzd(zzbjr.zzoA)).booleanValue()) {
                zzeav zzeavVarZza = zzeawVar.zza();
                zzeavVarZza.zzc(HandleInvocationsFromAdViewer.KEY_ACTION, "lat_init");
                zzeavVarZza.zzc(str, Long.toString(j));
                zzeavVarZza.zzd();
            }
        }
    }

    public final void zza(Context context, VersionInfoParcel versionInfoParcel, String str, @Nullable Runnable runnable, zzfrw zzfrwVar, @Nullable zzeaw zzeawVar, @Nullable Long l, boolean z) {
        zzc(context, versionInfoParcel, true, null, str, null, runnable, zzfrwVar, zzeawVar, l, z);
    }

    public final void zzb(Context context, VersionInfoParcel versionInfoParcel, String str, zzcgc zzcgcVar, zzfrw zzfrwVar, boolean z) {
        zzc(context, versionInfoParcel, false, zzcgcVar, zzcgcVar != null ? zzcgcVar.zze() : null, str, null, zzfrwVar, null, null, z);
    }

    public final void zzc(Context context, VersionInfoParcel versionInfoParcel, boolean z, @Nullable zzcgc zzcgcVar, String str, @Nullable String str2, @Nullable Runnable runnable, zzfrw zzfrwVar, @Nullable final zzeaw zzeawVar, @Nullable final Long l, boolean z2) {
        zzfrj zzfrjVar;
        Exception exc;
        PackageInfo packageInfo;
        final zzfrw zzfrwVar2 = zzfrwVar;
        if (zzt.zzk().elapsedRealtime() - this.zzb < DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Not retrying to fetch app settings");
            return;
        }
        this.zzb = zzt.zzk().elapsedRealtime();
        if (zzcgcVar != null && !TextUtils.isEmpty(zzcgcVar.zzd())) {
            if (zzt.zzk().currentTimeMillis() - zzcgcVar.zzb() <= ((Long) zzba.zzc().zzd(zzbjr.zzfq)).longValue() && zzcgcVar.zzc()) {
                return;
            }
        }
        if (context == null) {
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Context not provided to fetch application settings");
            return;
        }
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            int i4 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("App settings could not be fetched. Required parameters missing");
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = context;
        }
        this.zza = applicationContext;
        final zzfrj zzfrjVarZzn = zzfrj.zzn(context, 4);
        zzfrjVarZzn.zza();
        zzbvm zzbvmVarZzb = zzt.zzr().zzb(this.zza, versionInfoParcel, zzfrwVar2);
        zzbvg zzbvgVar = zzbvj.zza;
        zzbvc zzbvcVarZza = zzbvmVarZzb.zza("google.afma.config.fetchAppSettings", zzbvgVar, zzbvgVar);
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.put(MBridgeConstans.APP_ID, str);
                } else if (!TextUtils.isEmpty(str2)) {
                    jSONObject.put("ad_unit_id", str2);
                }
                jSONObject.put("is_init", z);
                jSONObject.put("pn", context.getPackageName());
                zzbji zzbjiVar = zzbjr.zza;
                jSONObject.put("experiment_ids", TextUtils.join(",", zzba.zzb().zze()));
                jSONObject.put("js", versionInfoParcel.afmaVersion);
                if (((Boolean) zzba.zzc().zzd(zzbjr.zzli)).booleanValue()) {
                    jSONObject.put("inspector_enabled", z2);
                }
                try {
                    ApplicationInfo applicationInfo = this.zza.getApplicationInfo();
                    if (applicationInfo != null && (packageInfo = Wrappers.packageManager(context).getPackageInfo(applicationInfo.packageName, 0)) != null) {
                        jSONObject.put("version", packageInfo.versionCode);
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    com.google.android.gms.ads.internal.util.zze.zza("Error fetching PackageInfo.");
                }
                zu5 zu5VarZzb = zzbvcVarZza.zzb(jSONObject);
                try {
                    zzhdo zzhdoVar = new zzhdo(this) { // from class: com.google.android.gms.ads.internal.zzd
                        @Override // com.google.android.gms.internal.ads.zzhdo
                        public final /* synthetic */ zu5 zza(Object obj) {
                            return zzf.zzd(l, zzeawVar, zzfrjVarZzn, zzfrwVar2, (JSONObject) obj);
                        }
                    };
                    zzfrjVar = zzfrjVarZzn;
                    zzfrwVar2 = zzfrwVar2;
                    try {
                        zzher zzherVar = zzcgv.zzh;
                        zu5 zu5VarZzj = zzheh.zzj(zu5VarZzb, zzhdoVar, zzherVar);
                        if (runnable != null) {
                            zu5VarZzb.addListener(runnable, zzherVar);
                        }
                        if (l != null) {
                            zu5VarZzb.addListener(new Runnable(this) { // from class: com.google.android.gms.ads.internal.zze
                                @Override // java.lang.Runnable
                                public final /* synthetic */ void run() {
                                    zzf.zzf(zzeawVar, "cld_r", zzt.zzk().elapsedRealtime() - l.longValue());
                                }
                            }, zzherVar);
                        }
                        if (((Boolean) zzba.zzc().zzd(zzbjr.zziT)).booleanValue()) {
                            zzcgy.zzb(zu5VarZzj, "ConfigLoader.maybeFetchNewAppSettings");
                        } else {
                            zzcgy.zza(zu5VarZzj, "ConfigLoader.maybeFetchNewAppSettings", zzherVar);
                        }
                    } catch (Exception e) {
                        e = e;
                        exc = e;
                        int i5 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzg("Error requesting application settings", exc);
                        zzfrjVar.zzj(exc);
                        zzfrjVar.zzd(false);
                        zzfrwVar2.zzb(zzfrjVar.zzm());
                    }
                } catch (Exception e2) {
                    e = e2;
                    zzfrjVar = zzfrjVarZzn;
                    zzfrwVar2 = zzfrwVar2;
                }
            } catch (Exception e3) {
                exc = e3;
                zzfrjVar = zzfrjVarZzn;
                int i6 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzg("Error requesting application settings", exc);
                zzfrjVar.zzj(exc);
                zzfrjVar.zzd(false);
                zzfrwVar2.zzb(zzfrjVar.zzm());
            }
        } catch (Exception e4) {
            e = e4;
            zzfrjVar = zzfrjVarZzn;
        }
    }
}
