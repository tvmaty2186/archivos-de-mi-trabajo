package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers;

import androidx.core.app.NotificationCompat;
import com.facebook.l;
import com.facebook.q;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.p0;
import defpackage.bg9;
import defpackage.do3;
import defpackage.jl5;
import defpackage.zg0;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a {
    public final /* synthetic */ int a = 0;
    public final Object b;

    public a(com.moloco.sdk.acm.recorder.b bVar) {
        bVar.getClass();
        this.b = bVar;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a
    public final void a(JSONObject jSONObject) throws JSONException {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                com.moloco.sdk.acm.recorder.b bVar = (com.moloco.sdk.acm.recorder.b) obj;
                String string = jSONObject.getString(NotificationCompat.CATEGORY_EVENT);
                String string2 = jSONObject.getString("metricName");
                String string3 = jSONObject.getString("type");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("tags");
                String string4 = jSONObject.getString("value");
                if (Intrinsics.b(string3, "counter")) {
                    MolocoLogger.debug$default(MolocoLogger.INSTANCE, "ACMHandler", do3.j("Count metric recorded: ", string2, " = ", string4), false, 4, null);
                    string2.getClass();
                    com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(string2);
                    string4.getClass();
                    int i3 = Integer.parseInt(string4);
                    if (i3 < 0) {
                        zg0.p("Count cannot be negative");
                    } else {
                        dVar.c = i3;
                        if (jSONObjectOptJSONObject != null) {
                            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                            itKeys.getClass();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                next.getClass();
                                String string5 = jSONObjectOptJSONObject.getString(next);
                                string5.getClass();
                                dVar.a(next, string5);
                            }
                        }
                        ((com.moloco.sdk.acm.recorder.c) bVar).a(dVar);
                    }
                } else if (!Intrinsics.b(string3, "timer")) {
                    MolocoLogger.warn$default(MolocoLogger.INSTANCE, "ACMHandler", jl5.h("Unknown event type: ", string), null, false, 12, null);
                } else {
                    MolocoLogger.debug$default(MolocoLogger.INSTANCE, "ACMHandler", do3.j("Timer metric recorded: ", string2, " = ", string4), false, 4, null);
                    com.moloco.sdk.acm.h hVar = com.moloco.sdk.acm.i.Companion;
                    string2.getClass();
                    hVar.getClass();
                    com.moloco.sdk.acm.i iVar = new com.moloco.sdk.acm.i(string2, new q(new l(14)));
                    string4.getClass();
                    long j = Long.parseLong(string4);
                    if (j < 0) {
                        zg0.p("Count cannot be negative");
                    } else {
                        iVar.b = j;
                        if (jSONObjectOptJSONObject != null) {
                            Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
                            itKeys2.getClass();
                            while (itKeys2.hasNext()) {
                                String next2 = itKeys2.next();
                                next2.getClass();
                                String string6 = jSONObjectOptJSONObject.getString(next2);
                                string6.getClass();
                                iVar.a(next2, string6);
                            }
                        }
                        ((com.moloco.sdk.acm.recorder.c) bVar).b(iVar);
                    }
                }
                break;
            default:
                String string7 = jSONObject.getString("url");
                string7.getClass();
                ((p0) obj).a(string7);
                break;
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a
    public final String b() {
        switch (this.a) {
            case 0:
                return "ACMHandler";
            default:
                return "LaunchUrlHandler";
        }
    }

    public a(p0 p0Var) {
        this.b = p0Var;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a
    public final Set a() {
        switch (this.a) {
            case 0:
                return bg9.a("metric");
            default:
                return bg9.a("launchUrl");
        }
    }
}
