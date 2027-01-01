package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.moloco.sdk.internal.MolocoLogger;
import defpackage.abc;
import defpackage.jl5;
import defpackage.ki1;
import defpackage.ow2;
import defpackage.oz;
import defpackage.pa2;
import defpackage.u82;
import defpackage.uq1;
import io.ktor.http.BadContentTypeFormatException;
import io.ktor.http.ContentType;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class e implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a {
    public final com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.f a;
    public final uq1 b;

    public e(com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.f fVar) {
        fVar.getClass();
        this.a = fVar;
        pa2 pa2Var = ow2.a;
        this.b = abc.b(u82.b);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a
    public final void a(JSONObject jSONObject) throws BadContentTypeFormatException, JSONException {
        String string = jSONObject.getString(NotificationCompat.CATEGORY_EVENT);
        boolean zB = Intrinsics.b(string, "sendGet");
        uq1 uq1Var = this.b;
        if (zB) {
            String string2 = jSONObject.getString("url");
            string2.getClass();
            ki1.C(uq1Var, null, null, new f.a(this, string2, null), 3);
        } else {
            if (!Intrinsics.b(string, "sendPost")) {
                MolocoLogger.error$default(MolocoLogger.INSTANCE, "HttpEventHandler", jl5.h("Unsupported event type: ", string), null, false, 12, null);
                Unit unit = Unit.a;
                return;
            }
            String string3 = jSONObject.getString("url");
            String string4 = jSONObject.getString(TtmlNode.TAG_BODY);
            ContentType.f.getClass();
            String strOptString = jSONObject.optString("contentType", ContentType.g.toString());
            strOptString.getClass();
            ContentType contentTypeA = ContentType.Companion.a(strOptString);
            string3.getClass();
            string4.getClass();
            ki1.C(uq1Var, null, null, new f.b(string4, this, string3, contentTypeA, null), 3);
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a
    public final String b() {
        return "HttpEventHandler";
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a
    public final Set a() {
        return oz.Q(new String[]{"sendGet", "sendPost"});
    }
}
