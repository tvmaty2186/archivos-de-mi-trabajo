package com.google.android.gms.internal.ads;

import android.os.Build;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.mbridge.msdk.MBridgeConstans;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.ij6;
import java.util.Date;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class zzfyk {
    private final String zza;
    private zzfzp zzb;
    private long zzc;
    private int zzd;

    public zzfyk(String str) {
        zzp();
        this.zza = str;
        this.zzb = new zzfzp(null);
    }

    public void zzb() {
        this.zzb.clear();
    }

    public final void zzc(WebView webView) {
        this.zzb = new zzfzp(webView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final WebView zzd() {
        return (WebView) this.zzb.get();
    }

    public final boolean zze() {
        return this.zzb.get() != 0;
    }

    public final void zzf(boolean z) {
        if (zze()) {
            zzfxy.zza().zzf(zzd(), this.zza, true != z ? "backgrounded" : "foregrounded");
        }
    }

    public final void zzg(boolean z) {
        if (zze()) {
            zzfxy.zza().zzg(zzd(), this.zza, true != z ? "unlocked" : "locked");
        }
    }

    public final void zzh(String str, long j) {
        if (j >= this.zzc) {
            this.zzd = 2;
            zzfxy.zza().zze(zzd(), this.zza, str);
        }
    }

    public final void zzi(String str, long j) {
        if (j < this.zzc || this.zzd == 3) {
            return;
        }
        this.zzd = 3;
        zzfxy.zza().zze(zzd(), this.zza, str);
    }

    public final void zzj(zzfwh zzfwhVar) {
        zzfxy.zza().zzb(zzd(), this.zza, zzfwhVar.zzb());
    }

    public void zzk(zzfwk zzfwkVar, zzfwi zzfwiVar) {
        zzl(zzfwkVar, zzfwiVar, null);
    }

    public final void zzl(zzfwk zzfwkVar, zzfwi zzfwiVar, JSONObject jSONObject) {
        String strZzh = zzfwkVar.zzh();
        JSONObject jSONObject2 = new JSONObject();
        zzfyt.zzc(jSONObject2, "environment", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        zzfyt.zzc(jSONObject2, "adSessionType", zzfwiVar.zzi());
        JSONObject jSONObject3 = new JSONObject();
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        zzfyt.zzc(jSONObject3, "deviceType", ij6.q(new StringBuilder(String.valueOf(str).length() + 2 + String.valueOf(str2).length()), str, "; ", str2));
        zzfyt.zzc(jSONObject3, "osVersion", Integer.toString(Build.VERSION.SDK_INT));
        zzfyt.zzc(jSONObject3, "os", "Android");
        zzfyt.zzc(jSONObject2, "deviceInfo", jSONObject3);
        zzfyt.zzc(jSONObject2, "deviceCategory", zzfyq.zzb().toString());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        zzfyt.zzc(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject4 = new JSONObject();
        zzfyt.zzc(jSONObject4, HandleInvocationsFromAdViewer.KEY_OM_PARTNER, zzfwiVar.zzc().zzb());
        zzfyt.zzc(jSONObject4, HandleInvocationsFromAdViewer.KEY_OM_PARTNER_VERSION, zzfwiVar.zzc().zzc());
        zzfyt.zzc(jSONObject2, "omidNativeInfo", jSONObject4);
        JSONObject jSONObject5 = new JSONObject();
        zzfyt.zzc(jSONObject5, "libraryVersion", "1.6.9-google_20260729");
        zzfyt.zzc(jSONObject5, "appId", zzfxw.zza().zzb().getApplicationContext().getPackageName());
        zzfyt.zzc(jSONObject2, MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject5);
        if (zzfwiVar.zzg() != null) {
            zzfyt.zzc(jSONObject2, "contentUrl", zzfwiVar.zzg());
        }
        if (zzfwiVar.zzh() != null) {
            zzfyt.zzc(jSONObject2, "customReferenceData", zzfwiVar.zzh());
        }
        JSONObject jSONObject6 = new JSONObject();
        Iterator it = zzfwiVar.zzd().iterator();
        if (it.hasNext()) {
            throw null;
        }
        zzfxy.zza().zzc(zzd(), strZzh, jSONObject2, jSONObject6, jSONObject);
    }

    public final void zzm() {
        zzfxy.zza().zzd(zzd(), this.zza);
    }

    public final void zzn(@NonNull Date date) {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        zzfyt.zzc(jSONObject, "timestamp", Long.valueOf(date.getTime()));
        zzfxy.zza().zzi(zzd(), jSONObject);
    }

    public final void zzo(float f) {
        zzfxy.zza().zzh(zzd(), this.zza, f);
    }

    public final void zzp() {
        this.zzc = System.nanoTime();
        this.zzd = 1;
    }

    public void zza() {
    }
}
