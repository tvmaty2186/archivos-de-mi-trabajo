package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer;

import android.webkit.ValueCallback;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.a0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.l;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.s;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.t;
import com.tapjoy.TJAdUnitConstants;
import defpackage.qpb;
import io.ktor.http.HttpStatusCode;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class f implements ValueCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ h b;
    public final /* synthetic */ WebView c;
    public final /* synthetic */ Object d;

    public /* synthetic */ f(h hVar, Object obj, WebView webView, int i2) {
        this.a = i2;
        this.b = hVar;
        this.d = obj;
        this.c = webView;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        int i2 = this.a;
        WebView webView = this.c;
        Object obj2 = this.d;
        h hVar = this.b;
        switch (i2) {
            case 0:
                com.moloco.sdk.acm.recorder.b bVar = hVar.b;
                f0 f0Var = hVar.f;
                WebResourceResponse webResourceResponse = (WebResourceResponse) obj2;
                boolean z = Boolean.parseBoolean((String) obj);
                MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                MolocoLogger.info$default(molocoLogger, "TemplateWebViewClientImpl", "[" + Thread.currentThread().getName() + "] Content isRequired with http error: " + z, null, false, 12, null);
                if (!z) {
                    MolocoLogger.info$default(molocoLogger, "TemplateWebViewClientImpl", "Content is not required, not setting unrecoverable error", null, false, 12, null);
                    com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.WebviewHtmlAdError.c());
                    dVar.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "failure");
                    dVar.a("required", TJAdUnitConstants.String.FALSE);
                    dVar.a(com.moloco.sdk.internal.client_metrics_data.d.Reason.c(), String.valueOf(webResourceResponse.getStatusCode()));
                    dVar.a("is_loaded", String.valueOf(((Boolean) f0Var.getValue()).booleanValue()));
                    ((com.moloco.sdk.acm.recorder.c) bVar).a(dVar);
                } else if (((Boolean) f0Var.getValue()).booleanValue()) {
                    com.moloco.sdk.acm.d dVar2 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.WebviewHtmlAdIgnoredError.c());
                    dVar2.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "failure");
                    dVar2.a("required", "true");
                    dVar2.a(com.moloco.sdk.internal.client_metrics_data.d.Reason.c(), String.valueOf(webResourceResponse.getStatusCode()));
                    dVar2.a("is_loaded", String.valueOf(((Boolean) f0Var.getValue()).booleanValue()));
                    ((com.moloco.sdk.acm.recorder.c) bVar).a(dVar2);
                    MolocoLogger.info$default(molocoLogger, "TemplateWebViewClientImpl", "Webview is already showing but received HTTP " + webResourceResponse.getStatusCode() + ", not setting unrecoverable error", null, false, 12, null);
                } else {
                    int statusCode = webResourceResponse.getStatusCode();
                    HttpStatusCode.c.getClass();
                    if ((statusCode == HttpStatusCode.q.a || statusCode == HttpStatusCode.o.a || statusCode < 400 || statusCode >= 500) && hVar.d()) {
                        hVar.a(String.valueOf(webResourceResponse.getStatusCode()), webResourceResponse.getStatusCode(), webView);
                    } else {
                        hVar.b(String.valueOf(webResourceResponse.getStatusCode()), webResourceResponse.getStatusCode(), l.WEBVIEW_REQUIRED_CONTENT_HTTP_ERROR);
                        MolocoLogger.warn$default(molocoLogger, "TemplateWebViewClientImpl", "Setting unrecoverable error: " + hVar.j.a.getValue(), null, false, 12, null);
                    }
                }
                f0 f0Var2 = hVar.n;
                Boolean bool = Boolean.FALSE;
                f0Var2.getClass();
                f0Var2.k(null, bool);
                break;
            default:
                com.moloco.sdk.acm.recorder.b bVar2 = hVar.b;
                f0 f0Var3 = hVar.f;
                qpb qpbVar = (qpb) obj2;
                boolean z2 = Boolean.parseBoolean((String) obj);
                MolocoLogger molocoLogger2 = MolocoLogger.INSTANCE;
                MolocoLogger.info$default(molocoLogger2, "TemplateWebViewClientImpl", "[" + Thread.currentThread().getName() + "] Content type with webview error is required: " + z2, null, false, 12, null);
                if (!z2) {
                    MolocoLogger.info$default(molocoLogger2, "TemplateWebViewClientImpl", "Content is not required, not setting unrecoverable error", null, false, 12, null);
                    com.moloco.sdk.acm.d dVar3 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.WebviewHtmlAdError.c());
                    dVar3.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "failure");
                    dVar3.a("required", TJAdUnitConstants.String.FALSE);
                    dVar3.a(com.moloco.sdk.internal.client_metrics_data.d.Reason.c(), String.valueOf(qpbVar.a()));
                    dVar3.a("status_code", String.valueOf(qpbVar.b()));
                    dVar3.a("is_loaded", String.valueOf(((Boolean) f0Var3.getValue()).booleanValue()));
                    ((com.moloco.sdk.acm.recorder.c) bVar2).a(dVar3);
                } else if (((Boolean) f0Var3.getValue()).booleanValue()) {
                    MolocoLogger.info$default(molocoLogger2, "TemplateWebViewClientImpl", "Webview is already showing and received error: " + ((Object) qpbVar.a()), null, false, 12, null);
                    String string = qpbVar.a().toString();
                    string.getClass();
                    t tVar = (t) ((Map) t.d.getValue()).get(string);
                    if (tVar == null) {
                        tVar = s.e;
                    }
                    if (tVar.c) {
                        hVar.b(qpbVar.a().toString(), qpbVar.b(), l.WEBVIEW_RECEIVED_ERROR);
                    } else {
                        com.moloco.sdk.acm.d dVar4 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.WebviewHtmlAdIgnoredError.c());
                        dVar4.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "failure");
                        dVar4.a("required", "true");
                        dVar4.a(com.moloco.sdk.internal.client_metrics_data.d.Reason.c(), String.valueOf(qpbVar.a()));
                        dVar4.a("status_code", String.valueOf(qpbVar.b()));
                        dVar4.a("is_loaded", String.valueOf(((Boolean) f0Var3.getValue()).booleanValue()));
                        ((com.moloco.sdk.acm.recorder.c) bVar2).a(dVar4);
                        MolocoLogger.info$default(molocoLogger2, "TemplateWebViewClientImpl", "Webview is already showing but received " + ((Object) qpbVar.a()) + ", not setting unrecoverable error", null, false, 12, null);
                    }
                } else {
                    String string2 = qpbVar.a().toString();
                    string2.getClass();
                    t tVar2 = (t) ((Map) t.d.getValue()).get(string2);
                    if (tVar2 == null) {
                        tVar2 = s.e;
                    }
                    String strA = tVar2.a();
                    a0 a0Var = a0.f;
                    if (Intrinsics.b(strA, "net::ERR_FAILED") && hVar.c) {
                        com.moloco.sdk.acm.d dVar5 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.WebviewHtmlAdIgnoredError.c());
                        dVar5.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "failure");
                        dVar5.a("required", "true");
                        dVar5.a(com.moloco.sdk.internal.client_metrics_data.d.Reason.c(), String.valueOf(qpbVar.a()));
                        dVar5.a("status_code", String.valueOf(qpbVar.b()));
                        dVar5.a("is_loaded", String.valueOf(((Boolean) f0Var3.getValue()).booleanValue()));
                        ((com.moloco.sdk.acm.recorder.c) bVar2).a(dVar5);
                        MolocoLogger.info$default(molocoLogger2, "TemplateWebViewClientImpl", "Ignoring error: " + ((Object) qpbVar.a()) + " with code: " + qpbVar.b() + " since it's marked to be ignored pre load", null, false, 12, null);
                    } else if (tVar2.b && hVar.d()) {
                        hVar.a(qpbVar.a().toString(), qpbVar.b(), webView);
                    } else {
                        hVar.b(qpbVar.a().toString(), qpbVar.b(), l.WEBVIEW_RECEIVED_ERROR);
                    }
                }
                f0 f0Var4 = hVar.n;
                Boolean bool2 = Boolean.FALSE;
                f0Var4.getClass();
                f0Var4.k(null, bool2);
                break;
        }
    }
}
