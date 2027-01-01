package com.google.ads.interactivemedia.omid.library.adsession;

import android.net.Uri;
import android.webkit.WebView;
import com.google.ads.interactivemedia.v3.internal.zzbs;
import com.google.ads.interactivemedia.v3.internal.zzda;
import com.tapjoy.TJAdUnitConstants;
import defpackage.lqb;
import defpackage.npb;
import defpackage.rh5;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzi implements lqb {
    final /* synthetic */ zzj zza;

    public zzi(zzj zzjVar) {
        Objects.requireNonNull(zzjVar);
        this.zza = zzjVar;
    }

    @Override // defpackage.lqb
    public final void onPostMessage(WebView webView, npb npbVar, Uri uri, boolean z, rh5 rh5Var) {
        try {
            JSONObject jSONObject = new JSONObject(npbVar.a());
            String string = jSONObject.getString(TJAdUnitConstants.String.METHOD);
            String string2 = jSONObject.getJSONObject("data").getString("adSessionId");
            if (string.equals("startSession")) {
                this.zza.zzf(string2);
            } else if (string.equals("finishSession")) {
                this.zza.zzg(string2);
            } else {
                zzbs.zza.getClass();
            }
        } catch (JSONException e) {
            zzda.zza("Error parsing JS message in JavaScriptSessionService.", e);
        }
    }
}
