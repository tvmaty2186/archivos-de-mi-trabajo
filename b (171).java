package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer;

import android.webkit.JavascriptInterface;
import androidx.core.app.NotificationCompat;
import com.facebook.login.j;
import com.moloco.sdk.BuildConfig;
import com.moloco.sdk.internal.MolocoLogger;
import defpackage.jl5;
import defpackage.yz0;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b {
    public final j a;

    public b(j jVar) {
        this.a = jVar;
    }

    @JavascriptInterface
    public final void log(@NotNull String str) {
        str.getClass();
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateJavascript", str, null, false, 12, null);
    }

    @JavascriptInterface
    public final void onEvent(@NotNull String str) throws JSONException {
        String str2;
        com.moloco.sdk.acm.i iVar;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a aVar;
        str.getClass();
        j jVar = this.a;
        com.moloco.sdk.acm.recorder.b bVar = (com.moloco.sdk.acm.recorder.b) jVar.b;
        com.moloco.sdk.acm.recorder.c cVar = (com.moloco.sdk.acm.recorder.c) bVar;
        com.moloco.sdk.acm.i iVarC = cVar.c(com.moloco.sdk.internal.client_metrics_data.e.WebviewEventHandled.c());
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString(NotificationCompat.CATEGORY_EVENT);
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.debug$default(molocoLogger, "CompositeEventHandler", jl5.h("Event received: ", string), false, 4, null);
        List list = (List) ((Map) ((Lazy) jVar.c).getValue()).get(string);
        if (list == null || list.isEmpty()) {
            MolocoLogger.error$default(molocoLogger, "CompositeEventHandler", jl5.h("Event not handled: ", string), null, false, 12, null);
            com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.WebviewEventHandled.c());
            com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.Result;
            dVar.a(dVar2.c(), "failure");
            com.moloco.sdk.internal.client_metrics_data.d dVar3 = com.moloco.sdk.internal.client_metrics_data.d.Reason;
            dVar.a(dVar3.c(), "no_handler");
            string.getClass();
            dVar.a(NotificationCompat.CATEGORY_EVENT, string);
            cVar.a(dVar);
            iVarC.a(dVar2.c(), "failure");
            iVarC.a(dVar3.c(), "no_handler");
            iVarC.a(NotificationCompat.CATEGORY_EVENT, string);
            cVar.b(iVarC);
            return;
        }
        if (list.size() > 1) {
            str2 = "failure";
            MolocoLogger.warn$default(molocoLogger, "CompositeEventHandler", yz0.h("Found multiple event handlers for event: ", string, ", using first one"), null, false, 12, null);
            com.moloco.sdk.acm.d dVar4 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.WebviewEventMultipleHandlers.c());
            dVar4.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), str2);
            string.getClass();
            dVar4.a(NotificationCompat.CATEGORY_EVENT, string);
            cVar.a(dVar4);
        } else {
            str2 = "failure";
        }
        com.moloco.sdk.acm.i iVarC2 = cVar.c(com.moloco.sdk.internal.client_metrics_data.e.WebviewEventHandlerLatency.c());
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a aVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a) CollectionsKt.P(list);
        try {
            aVar2.a(jSONObject);
            iVar = iVarC2;
            try {
                aVar = aVar2;
                try {
                    MolocoLogger.info$default(molocoLogger, "CompositeEventHandler", "Event handled: " + string, null, false, 12, null);
                    string.getClass();
                    iVar.a(NotificationCompat.CATEGORY_EVENT, string);
                    iVar.a("handler", aVar.b());
                    com.moloco.sdk.internal.client_metrics_data.d dVar5 = com.moloco.sdk.internal.client_metrics_data.d.Result;
                    iVar.a(dVar5.c(), "success");
                    ((com.moloco.sdk.acm.recorder.c) bVar).b(iVar);
                    com.moloco.sdk.acm.d dVar6 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.WebviewEventHandled.c());
                    dVar6.a(dVar5.c(), "success");
                    dVar6.a("handler", aVar.b());
                    dVar6.a(NotificationCompat.CATEGORY_EVENT, string);
                    ((com.moloco.sdk.acm.recorder.c) bVar).a(dVar6);
                    iVarC.a(dVar5.c(), "success");
                    iVarC.a("handler", aVar.b());
                    iVarC.a(NotificationCompat.CATEGORY_EVENT, string);
                    ((com.moloco.sdk.acm.recorder.c) bVar).b(iVarC);
                } catch (Exception e) {
                    e = e;
                    Exception exc = e;
                    MolocoLogger.warn$default(MolocoLogger.INSTANCE, "CompositeEventHandler", jl5.h("Event handling failed: ", string), exc, false, 8, null);
                    string.getClass();
                    iVar.a(NotificationCompat.CATEGORY_EVENT, string);
                    iVar.a("handler", aVar.b());
                    com.moloco.sdk.internal.client_metrics_data.d dVar7 = com.moloco.sdk.internal.client_metrics_data.d.Reason;
                    iVar.a(dVar7.c(), exc.getClass().getSimpleName());
                    com.moloco.sdk.internal.client_metrics_data.d dVar8 = com.moloco.sdk.internal.client_metrics_data.d.Result;
                    iVar.a(dVar8.c(), str2);
                    cVar.b(iVar);
                    com.moloco.sdk.acm.d dVar9 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.WebviewEventHandled.c());
                    dVar9.a(dVar8.c(), str2);
                    dVar9.a(dVar7.c(), exc.getClass().getSimpleName());
                    dVar9.a("handler", aVar.b());
                    dVar9.a(NotificationCompat.CATEGORY_EVENT, string);
                    cVar.a(dVar9);
                    iVarC.a(dVar8.c(), str2);
                    iVarC.a(dVar7.c(), exc.getClass().getSimpleName());
                    iVarC.a("handler", aVar.b());
                    iVarC.a(NotificationCompat.CATEGORY_EVENT, string);
                    cVar.b(iVarC);
                }
            } catch (Exception e2) {
                e = e2;
                aVar = aVar2;
                Exception exc2 = e;
                MolocoLogger.warn$default(MolocoLogger.INSTANCE, "CompositeEventHandler", jl5.h("Event handling failed: ", string), exc2, false, 8, null);
                string.getClass();
                iVar.a(NotificationCompat.CATEGORY_EVENT, string);
                iVar.a("handler", aVar.b());
                com.moloco.sdk.internal.client_metrics_data.d dVar10 = com.moloco.sdk.internal.client_metrics_data.d.Reason;
                iVar.a(dVar10.c(), exc2.getClass().getSimpleName());
                com.moloco.sdk.internal.client_metrics_data.d dVar11 = com.moloco.sdk.internal.client_metrics_data.d.Result;
                iVar.a(dVar11.c(), str2);
                cVar.b(iVar);
                com.moloco.sdk.acm.d dVar12 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.WebviewEventHandled.c());
                dVar12.a(dVar11.c(), str2);
                dVar12.a(dVar10.c(), exc2.getClass().getSimpleName());
                dVar12.a("handler", aVar.b());
                dVar12.a(NotificationCompat.CATEGORY_EVENT, string);
                cVar.a(dVar12);
                iVarC.a(dVar11.c(), str2);
                iVarC.a(dVar10.c(), exc2.getClass().getSimpleName());
                iVarC.a("handler", aVar.b());
                iVarC.a(NotificationCompat.CATEGORY_EVENT, string);
                cVar.b(iVarC);
            }
        } catch (Exception e3) {
            e = e3;
            iVar = iVarC2;
        }
    }

    @JavascriptInterface
    @NotNull
    public final String sdkVersion() {
        return BuildConfig.SDK_VERSION_NAME;
    }
}
