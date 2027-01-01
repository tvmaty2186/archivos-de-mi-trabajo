package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcnk {
    private final zzcnj zza;
    private final zzcnl zzb;

    public zzcnk(zzcnl zzcnlVar, zzcnj zzcnjVar) {
        this.zza = zzcnjVar;
        this.zzb = zzcnlVar;
    }

    @JavascriptInterface
    public String getClickSignals(String str) {
        if (TextUtils.isEmpty(str)) {
            com.google.android.gms.ads.internal.util.zze.zza("Click string is empty, not proceeding.");
            return "";
        }
        zzcnl zzcnlVar = this.zzb;
        zzbbo zzbboVarZzS = ((zzcns) zzcnlVar).zzS();
        if (zzbboVarZzS == null) {
            com.google.android.gms.ads.internal.util.zze.zza("Signal utils is empty, ignoring.");
            return "";
        }
        zzbbj zzbbjVarZzb = zzbboVarZzS.zzb();
        if (zzbbjVarZzb == null) {
            com.google.android.gms.ads.internal.util.zze.zza("Signals object is empty, ignoring.");
            return "";
        }
        if (zzcnlVar.getContext() != null) {
            return zzbbjVarZzb.zzf(zzcnlVar.getContext(), str, ((zzcnu) zzcnlVar).zzE(), zzcnlVar.zzj());
        }
        com.google.android.gms.ads.internal.util.zze.zza("Context is null, ignoring.");
        return "";
    }

    @JavascriptInterface
    public String getViewSignals() {
        zzcnl zzcnlVar = this.zzb;
        zzbbo zzbboVarZzS = ((zzcns) zzcnlVar).zzS();
        if (zzbboVarZzS == null) {
            com.google.android.gms.ads.internal.util.zze.zza("Signal utils is empty, ignoring.");
            return "";
        }
        zzbbj zzbbjVarZzb = zzbboVarZzS.zzb();
        if (zzbbjVarZzb == null) {
            com.google.android.gms.ads.internal.util.zze.zza("Signals object is empty, ignoring.");
            return "";
        }
        if (zzcnlVar.getContext() != null) {
            return zzbbjVarZzb.zzj(zzcnlVar.getContext(), ((zzcnu) zzcnlVar).zzE(), zzcnlVar.zzj());
        }
        com.google.android.gms.ads.internal.util.zze.zza("Context is null, ignoring.");
        return "";
    }

    @JavascriptInterface
    public String getViewSignalsJson() {
        zzcnl zzcnlVar = this.zzb;
        zzbjr.zza(zzcnlVar.getContext());
        String viewSignals = getViewSignals();
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpM)).booleanValue()) {
            return viewSignals;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ms", viewSignals);
            zzcnx zzcnxVarZzP = ((zzcly) zzcnlVar).zzP();
            zzdcx zzdcxVarZzK = zzcnxVarZzP != null ? zzcnxVarZzP.zzK() : null;
            if (zzdcxVarZzK != null) {
                long jZza = zzdcxVarZzK.zza();
                if (jZza > 0) {
                    jSONObject.put("plcmtid", jZza);
                }
            }
            return jSONObject.toString();
        } catch (JSONException e) {
            com.google.android.gms.ads.internal.util.zze.zzb("Error constructing JSON.", e);
            return "";
        }
    }

    @JavascriptInterface
    public void notify(final String str) {
        if (!TextUtils.isEmpty(str)) {
            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcnh
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zza(str);
                }
            });
        } else {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("URL is empty, ignoring message");
        }
    }

    public final /* synthetic */ void zza(String str) {
        this.zza.zza(Uri.parse(str));
    }
}
