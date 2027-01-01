package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid;

import android.content.Context;
import android.webkit.JavascriptInterface;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.p;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.t;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.y;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.b.a;
import com.tiktok.util.UrlConst;
import defpackage.ki1;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c {
    public final Context a;
    public final b b;

    public c(Context context, b bVar) {
        this.a = context;
        this.b = bVar;
    }

    @JavascriptInterface
    public final void close() {
        b bVar = this.b;
        if (bVar.g == t.Expanded) {
            bVar.g = t.Default;
        }
    }

    @JavascriptInterface
    public final void expand(@NotNull String str) {
        str.getClass();
    }

    @JavascriptInterface
    public final void open(@NotNull String str) throws JSONException {
        str.getClass();
        String string = new JSONObject(str).getString("url");
        string.getClass();
        b bVar = this.b;
        d dVar = bVar.e;
        JSONObject jSONObject = new JSONObject();
        if (kotlin.text.d.y(string, "itms-apps://", false)) {
            string = kotlin.text.d.u(string, "itms-apps://", UrlConst.HTTPS, false);
        }
        jSONObject.put(NotificationCompat.CATEGORY_EVENT, "clickthrough");
        jSONObject.put("contentType", CampaignEx.JSON_KEY_MRAID);
        jSONObject.put("url", string);
        try {
            bVar.c.a(jSONObject);
            dVar.getClass();
            dVar.d("mraidbridge.nativeCallComplete(" + JSONObject.quote("open") + ')');
            MolocoLogger.debug$default(MolocoLogger.INSTANCE, "TAG", "Ad clicked: ".concat(string), false, 4, null);
        } catch (Exception unused) {
            dVar.getClass();
            dVar.d("mraidbridge.notifyErrorEvent(" + JSONObject.quote("open") + ", " + JSONObject.quote("Can't open links when mraid container is not visible to the user") + ')');
        }
    }

    @JavascriptInterface
    public final void resize(@NotNull String str) {
        str.getClass();
    }

    @JavascriptInterface
    public final void setOrientationProperties(@NotNull String str) {
        str.getClass();
        try {
            JSONObject jSONObject = new JSONObject(str);
            boolean zOptBoolean = jSONObject.optBoolean("allowOrientationChange", true);
            String strOptString = jSONObject.optString("forceOrientation", "none");
            MolocoLogger.debug$default(MolocoLogger.INSTANCE, "MraidJsEventReceiver", "Orientation Set from JSON: " + zOptBoolean + ", " + strOptString, false, 4, null);
            p.a.getClass();
            p pVarA = y.a(strOptString);
            if (pVarA != null) {
                b bVar = this.b;
                ki1.C(bVar.d, null, null, bVar.new a(zOptBoolean, pVarA, null), 3);
            }
        } catch (Exception e) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "MraidJsEventReceiver", "Error parsing orientation properties JSON", e, false, 8, null);
        }
    }
}
