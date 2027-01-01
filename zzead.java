package com.google.android.gms.internal.ads;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.PlatformVersion;
import com.mbridge.msdk.MBridgeConstans;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.bxb;
import defpackage.ho3;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzead implements zzdhi, zzdfq, zzdef, zzdmv {
    private final zzear zza;
    private final zzebb zzb;
    private final Context zzc;

    public zzead(zzear zzearVar, zzebb zzebbVar, Context context) {
        this.zza = zzearVar;
        this.zzb = zzebbVar;
        this.zzc = context;
    }

    private final void zzc(Bundle bundle, zzgzb zzgzbVar) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcV)).booleanValue() || bundle == null) {
            return;
        }
        bundle.putLong(zzeaf.PUBLIC_API_CALLBACK.zza(), com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis());
        zzear zzearVar = this.zza;
        zzearVar.zzh();
        if (bundle.containsKey("ls")) {
            zzearVar.zzd("ls", true != bundle.getBoolean("ls") ? MBridgeConstans.ENDCARD_URL_TYPE_PL : "1");
        }
        int size = zzgzbVar.size();
        for (int i2 = 0; i2 < size; i2++) {
            zzeag zzeagVar = (zzeag) zzgzbVar.get(i2);
            long j = bundle.getLong(zzeagVar.zzb().zza(), -1L);
            long j2 = bundle.getLong(zzeagVar.zzc().zza(), -1L);
            if (j > 0 && j2 > 0) {
                zzearVar.zzd(zzeagVar.zza(), String.valueOf(j2 - j));
            }
        }
        zzf(bundle.getBundle("client_sig_latency_key"));
        zzf(bundle.getBundle("gms_sig_latency_key"));
    }

    private final void zzf(@Nullable Bundle bundle) {
        if (bundle == null) {
            return;
        }
        for (String str : bundle.keySet()) {
            long j = bundle.getLong(str);
            if (j >= 0) {
                this.zza.zzd(str, String.valueOf(j));
            }
        }
    }

    private final void zzh() {
        List<ApplicationExitInfo> historicalProcessExitReasons;
        if (((Boolean) zzbly.zzd.zze()).booleanValue() || com.google.android.gms.ads.internal.zzt.zzh().zze(true) || !PlatformVersion.isAtLeastR()) {
            return;
        }
        String str = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzln);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            Context context = this.zzc;
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager == null || (historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(context.getPackageName(), 0, 1)) == null || historicalProcessExitReasons.isEmpty()) {
                return;
            }
            int reason = ho3.d(historicalProcessExitReasons.get(0)).getReason();
            for (String str2 : zzgwo.zza(zzgvn.zzd(',')).zze(zzgvn.zzc()).zzd().zzf(str)) {
                try {
                    if (Integer.parseInt(str2) == reason) {
                        zzebb zzebbVar = this.zzb;
                        Map mapZza = zzebbVar.zza();
                        mapZza.put(HandleInvocationsFromAdViewer.KEY_ACTION, "aei");
                        mapZza.put("aeir", String.valueOf(reason));
                        zzebbVar.zzf(mapZza);
                        return;
                    }
                } catch (NumberFormatException unused) {
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 53);
                    sb.append("Invalid number format in appExitInfoReasonAllowlist: ");
                    sb.append(str2);
                    com.google.android.gms.ads.internal.util.zze.zza(sb.toString());
                }
            }
        } catch (NoClassDefFoundError | NoSuchMethodError | RuntimeException e) {
            com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "CsiAdLoadListener.maybeLogAppExitInfo");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdmv
    public final void zzd(@Nullable com.google.android.gms.ads.nonagon.signalgeneration.zzbc zzbcVar) {
        String str;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzig)).booleanValue()) {
            if (zzbcVar == null) {
                zzear zzearVar = this.zza;
                zzearVar.zzc().put(HandleInvocationsFromAdViewer.KEY_ACTION, "sgs");
                zzearVar.zzc().put("request_id", "-1");
                this.zzb.zzb(zzearVar.zzc());
                return;
            }
            zzcch zzcchVar = zzbcVar.zzc;
            if (zzcchVar != null) {
                zzc(zzcchVar.zzm, zzeag.zza);
            }
            try {
                JSONObject jSONObject = new JSONObject(zzbcVar.zzb);
                zzear zzearVar2 = this.zza;
                zzearVar2.zzc().put(HandleInvocationsFromAdViewer.KEY_ACTION, "sgs");
                Map mapZzc = zzearVar2.zzc();
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlu)).booleanValue()) {
                    try {
                        str = jSONObject.getJSONObject(HandleInvocationsFromAdViewer.KEY_EXTRAS).getBoolean("accept_3p_cookie") ? "1" : MBridgeConstans.ENDCARD_URL_TYPE_PL;
                    } catch (JSONException e) {
                        int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzg("Error retrieving JSONObject from the requestJson, ", e);
                        str = "na";
                    }
                } else {
                    str = "na";
                }
                mapZzc.put("tpc", str);
                zzcch zzcchVar2 = zzbcVar.zzc;
                if (zzcchVar2 != null) {
                    this.zza.zzb(zzcchVar2.zza);
                }
                zzear zzearVar3 = this.zza;
                zzearVar3.zzi();
                this.zzb.zzb(zzearVar3.zzc());
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlm)).booleanValue()) {
                    zzh();
                }
            } catch (JSONException unused) {
                zzear zzearVar4 = this.zza;
                zzearVar4.zzc().put(HandleInvocationsFromAdViewer.KEY_ACTION, "sgf");
                zzearVar4.zzc().put("sgf_reason", "request_invalid");
                this.zzb.zzb(zzearVar4.zzc());
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdef
    public final void zzdK(com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzear zzearVar = this.zza;
        zzearVar.zzc().put(HandleInvocationsFromAdViewer.KEY_ACTION, "ftl");
        zzearVar.zzd("ftl", String.valueOf(zzeVar.zza));
        zzearVar.zzd("ed", zzeVar.zzc);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziv)).booleanValue()) {
            zzearVar.zzd("emsg", zzeVar.zzb);
        }
        zzearVar.zzi();
        this.zzb.zzb(zzearVar.zzc());
    }

    @Override // com.google.android.gms.internal.ads.zzdhi
    public final void zzdQ(zzcch zzcchVar) {
        this.zza.zzb(zzcchVar.zza);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzll)).booleanValue()) {
            zzh();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdhi
    public final void zzdR(zzfmb zzfmbVar) {
        this.zza.zza(zzfmbVar);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlk)).booleanValue()) {
            zzh();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdmv
    public final void zze(@Nullable String str) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzig)).booleanValue()) {
            zzear zzearVar = this.zza;
            zzearVar.zzc().put(HandleInvocationsFromAdViewer.KEY_ACTION, "sgf");
            zzearVar.zzd("sgf_reason", str);
            zzearVar.zzi();
            this.zzb.zzb(zzearVar.zzc());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdfq
    public final void zzg() {
        zzear zzearVar = this.zza;
        zzearVar.zzc().put(HandleInvocationsFromAdViewer.KEY_ACTION, "loaded");
        zzc(zzearVar.zze(), zzeag.zzb);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoy)).booleanValue()) {
            zzearVar.zzc().put("mafe", true != bxb.F("MUTE_AUDIO") ? MBridgeConstans.ENDCARD_URL_TYPE_PL : "1");
        }
        zzearVar.zzi();
        this.zzb.zzb(zzearVar.zzc());
    }
}
