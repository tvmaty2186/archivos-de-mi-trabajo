package com.moloco.sdk.service_locator;

import android.content.SharedPreferences;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.publisher.w;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidActivity;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.StaticAdActivity;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.a0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.c0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.d0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.e0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.m;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.n;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.o;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.p;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.q;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.t;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.u;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.v;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.x;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.y;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.z;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.s;
import defpackage.cd1;
import defpackage.ck6;
import defpackage.dd1;
import defpackage.t76;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.b0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class i implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ i(com.moloco.sdk.xenoss.sdkdevkit.android.core.b bVar) {
        this.a = 24;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.c cVarB;
        int i2 = 19;
        switch (this.a) {
            case 0:
                com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.g gVar = (com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.g) j.c.getValue();
                gVar.getClass();
                return new com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.f(gVar);
            case 1:
                SharedPreferences sharedPreferences = w.b(null).getSharedPreferences("moloco_sdk_preferences", 0);
                sharedPreferences.getClass();
                return new com.moloco.sdk.internal.services.d(sharedPreferences);
            case 2:
                return new com.moloco.sdk.internal.services.usertracker.a((com.moloco.sdk.internal.services.d) k.a.getValue());
            case 3:
                return new com.moloco.sdk.internal.services.usertracker.b(new com.facebook.l(i2), (com.moloco.sdk.internal.services.usertracker.a) l.a.getValue());
            case 4:
                com.moloco.sdk.internal.services.events.c cVar = new com.moloco.sdk.internal.services.events.c();
                cVar.a = com.moloco.sdk.internal.services.events.d.a;
                return cVar;
            case 5:
                b0 b0Var = MraidActivity.D;
                return l.a();
            case 6:
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "MraidActivity", "Skip button shown in MraidActivity", null, false, 12, null);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e.j.invoke();
                return Unit.a;
            case 7:
                return Unit.a;
            case 8:
                return Unit.a;
            case 9:
                return Unit.a;
            case 10:
                Function0 function0 = StaticAdActivity.C;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.a;
            case 11:
                List listI = cd1.i(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.a.e, a0.f, y.f, z.f, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.b0.f, c0.f, d0.f, e0.f, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.j.f, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.i.f, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.h.f, m.e, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.b.f, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.d.f, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.e.f, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.c.f, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.f.f, u.f, v.f, n.e, x.e, o.f, p.f, q.f);
                int iB = t76.b(dd1.o(listI, 10));
                LinkedHashMap linkedHashMap = new LinkedHashMap(iB >= 16 ? iB : 16);
                for (Object obj : listI) {
                    linkedHashMap.put(((t) obj).a(), obj);
                }
                return linkedHashMap;
            case 12:
                return Unit.a;
            case 13:
                return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.q();
            case 14:
                return new s(j.b());
            case 15:
                return androidx.compose.runtime.e.f(Boolean.TRUE, ck6.e);
            case 16:
                return androidx.compose.runtime.e.f(Boolean.TRUE, ck6.e);
            case 17:
                return Unit.a;
            case 18:
                return androidx.compose.runtime.e.f(Float.valueOf(0.0f), ck6.e);
            case 19:
                return Unit.a;
            case 20:
                return Unit.a;
            case 21:
                return Unit.a;
            case 22:
                return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.o.a.a();
            case 23:
                return new com.moloco.sdk.xenoss.sdkdevkit.android.core.b();
            case 24:
                try {
                    String property = System.getProperty("http.agent");
                    return (property == null || StringsKt.V(property)) ? "" : property;
                } catch (Exception e) {
                    MolocoLogger.error$default(MolocoLogger.INSTANCE, "WebBrowserUserAgentService", e.toString(), null, false, 12, null);
                    return "";
                }
            case 25:
                try {
                    cVarB = j.b();
                    break;
                } catch (Exception e2) {
                    MolocoLogger.warn$default(MolocoLogger.INSTANCE, "BestAttemptHttpRequest", "Failed to create PersistentHttpRequest, invoking NonPersistendHttpRequest", e2, false, 8, null);
                    cVarB = (com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.d) com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e.a.getValue();
                }
                return new com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.a(cVarB);
            default:
                return new com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.d(j.a());
        }
    }

    public /* synthetic */ i(int i2) {
        this.a = i2;
    }
}
