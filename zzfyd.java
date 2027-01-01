package com.google.android.gms.internal.ads;

import android.webkit.WebView;
import com.tapjoy.TJAdUnitConstants;
import defpackage.bxb;
import defpackage.mqb;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfyd {
    private final WebView zza;
    private final zzfye zzb;

    public zzfyd(WebView webView, zzfye zzfyeVar) {
        zzfyx.zzb(webView, "WebView is null");
        this.zza = webView;
        this.zzb = zzfyeVar;
    }

    public final void zza() {
        try {
            if (!bxb.F("WEB_MESSAGE_LISTENER")) {
                this.zzb.zze();
                return;
            }
            try {
                zzb();
                mqb.b(this.zza, this.zzb.zzg(), new HashSet(Arrays.asList(Marker.ANY_MARKER)), new zzfyc(this));
            } catch (Exception e) {
                zzfyu.zza("Error adding WebView listener", e);
                this.zzb.zze();
            }
        } catch (NoClassDefFoundError unused) {
            this.zzb.zze();
        }
    }

    public final void zzb() {
        mqb.g(this.zza, this.zzb.zzg());
    }

    public final /* synthetic */ void zzc(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.zzb.zzf(jSONObject.getString(TJAdUnitConstants.String.METHOD), jSONObject.getJSONObject("data"));
        } catch (JSONException e) {
            zzfyu.zza("Error parsing JS message", e);
        }
    }
}
