package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.internal.m0;
import com.moloco.sdk.internal.n0;
import com.moloco.sdk.service_locator.j;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.l;
import com.tapjoy.TJAdUnitConstants;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.abc;
import defpackage.b46;
import defpackage.cd1;
import defpackage.cv9;
import defpackage.gn8;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.u44;
import defpackage.uq1;
import defpackage.ws1;
import io.ktor.http.ContentType;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Charsets;
import kotlinx.coroutines.flow.a0;
import kotlinx.coroutines.flow.b0;
import kotlinx.coroutines.flow.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"SetJavaScriptEnabled", "ViewConstructor"})
public final class c extends WebView {
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.h a;
    public final com.moloco.sdk.acm.recorder.b b;
    public final h c;
    public final uq1 d;
    public final f0 e;
    public final gn8 f;
    public final gn8 g;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.TemplateWebView$loadHtml$2", f = "TemplateWebView.kt", i = {0, 0}, l = {202}, m = "invokeSuspend", n = {"timerEvent", "webViewVersion"}, s = {"L$0", "L$1"})
    public final class b extends SuspendLambda implements Function2<ws1, Continuation<? super n0>, Object> {
        public Object a;
        public Object b;
        public int c;
        public final /* synthetic */ String e;
        public final /* synthetic */ long f;

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.TemplateWebView$loadHtml$2$isLoadOperationTimedOut$1", f = "TemplateWebView.kt", i = {}, l = {208}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements Function2<ws1, Continuation<? super Pair<? extends Boolean, ? extends l>>, Object> {
            public int a;
            public final /* synthetic */ c b;

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.c$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.TemplateWebView$loadHtml$2$isLoadOperationTimedOut$1$1", f = "TemplateWebView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public static final class C0345a extends SuspendLambda implements u44 {
                public int a;
                public /* synthetic */ boolean b;
                public /* synthetic */ Object c;

                public C0345a(Continuation<? super C0345a> continuation) {
                    super(3, continuation);
                }

                public final Object a(boolean z, l lVar, Continuation<? super Pair<Boolean, ? extends l>> continuation) {
                    C0345a c0345a = new C0345a(continuation);
                    c0345a.b = z;
                    c0345a.c = lVar;
                    return c0345a.invokeSuspend(Unit.a);
                }

                @Override // defpackage.u44
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return a(((Boolean) obj).booleanValue(), (l) obj2, (Continuation) obj3);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    m55.getCOROUTINE_SUSPENDED();
                    if (this.a != 0) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                    boolean z = this.b;
                    return new Pair(Boxing.boxBoolean(z), (l) this.c);
                }
            }

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.c$b$a$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.TemplateWebView$loadHtml$2$isLoadOperationTimedOut$1$2", f = "TemplateWebView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public static final class C0346b extends SuspendLambda implements Function2<Pair<? extends Boolean, ? extends l>, Continuation<? super Boolean>, Object> {
                public int a;
                public /* synthetic */ Object b;

                public C0346b(Continuation<? super C0346b> continuation) {
                    super(2, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(Pair<Boolean, ? extends l> pair, Continuation<? super Boolean> continuation) {
                    return ((C0346b) create(pair, continuation)).invokeSuspend(Unit.a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0346b c0346b = new C0346b(continuation);
                    c0346b.b = obj;
                    return c0346b;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    m55.getCOROUTINE_SUSPENDED();
                    if (this.a != 0) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                    Pair pair = (Pair) this.b;
                    return Boxing.boxBoolean(((Boolean) pair.component1()).booleanValue() || ((l) pair.component2()) != null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(c cVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.b = cVar;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(ws1 ws1Var, Continuation<? super Pair<Boolean, ? extends l>> continuation) {
                return ((a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                int i2 = this.a;
                if (i2 != 0) {
                    if (i2 == 1) {
                        kotlin.b.b(obj);
                        return obj;
                    }
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
                h hVar = this.b.c;
                a0 a0Var = new a0(hVar.f, hVar.j, new C0345a(null));
                C0346b c0346b = new C0346b(null);
                this.a = 1;
                Object objK = kotlinx.coroutines.flow.e.k(a0Var, c0346b, this);
                return objK == coroutine_suspended ? coroutine_suspended : objK;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, long j, Continuation<? super b> continuation) {
            super(2, continuation);
            this.e = str;
            this.f = j;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super n0> continuation) {
            return ((b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new b(this.e, this.f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            com.moloco.sdk.acm.i iVarC;
            Object objL;
            String str;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.c;
            if (i2 == 0) {
                kotlin.b.b(obj);
                iVarC = ((com.moloco.sdk.acm.recorder.c) c.this.b).c(com.moloco.sdk.internal.client_metrics_data.e.WebviewLoadAd.c());
                String strB = c.this.b();
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateWebView", jl5.h("Loading ad in webView, with webview version: ", strB), null, false, 12, null);
                try {
                    c.this.loadDataWithBaseURL(null, this.e, "text/html", C.UTF8_NAME, null);
                    long j = this.f;
                    a aVar = new a(c.this, null);
                    this.a = iVarC;
                    this.b = strB;
                    this.c = 1;
                    objL = kotlinx.coroutines.c.l(j, aVar, this);
                    if (objL == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = strB;
                } catch (Exception e) {
                    MolocoLogger.error$default(MolocoLogger.INSTANCE, "TemplateWebView", "loadHtml failed to load the provided html", e, false, 8, null);
                    com.moloco.sdk.acm.recorder.b bVar = c.this.b;
                    com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.WebviewLoadAd.c());
                    com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.Result;
                    dVar.a(dVar2.c(), "failure");
                    com.moloco.sdk.internal.client_metrics_data.d dVar3 = com.moloco.sdk.internal.client_metrics_data.d.Reason;
                    dVar.a(dVar3.c(), "invalid_url");
                    dVar.a("webview_version", strB);
                    ((com.moloco.sdk.acm.recorder.c) bVar).a(dVar);
                    com.moloco.sdk.acm.recorder.b bVar2 = c.this.b;
                    iVarC.a(dVar2.c(), "failure");
                    iVarC.a(dVar3.c(), "invalid_url");
                    iVarC.a("webview_version", strB);
                    ((com.moloco.sdk.acm.recorder.c) bVar2).b(iVarC);
                    return new l0(l.WEBVIEW_DATA_WITH_DEFAULT_BASE_URL_ERROR);
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = (String) this.b;
                iVarC = (com.moloco.sdk.acm.i) this.a;
                kotlin.b.b(obj);
                objL = obj;
            }
            if (objL == null) {
                MolocoLogger.error$default(MolocoLogger.INSTANCE, "TemplateWebView", "Ad failed to load due to timeout", null, false, 12, null);
                com.moloco.sdk.acm.recorder.b bVar3 = c.this.b;
                com.moloco.sdk.acm.d dVar4 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.WebviewLoadAd.c());
                com.moloco.sdk.internal.client_metrics_data.d dVar5 = com.moloco.sdk.internal.client_metrics_data.d.Result;
                dVar4.a(dVar5.c(), "failure");
                com.moloco.sdk.internal.client_metrics_data.d dVar6 = com.moloco.sdk.internal.client_metrics_data.d.Reason;
                dVar4.a(dVar6.c(), "timeout_error");
                dVar4.a("webview_version", str);
                ((com.moloco.sdk.acm.recorder.c) bVar3).a(dVar4);
                com.moloco.sdk.acm.recorder.b bVar4 = c.this.b;
                iVarC.a(dVar5.c(), "failure");
                iVarC.a(dVar6.c(), "timeout_error");
                iVarC.a("webview_version", str);
                ((com.moloco.sdk.acm.recorder.c) bVar4).b(iVarC);
                return new l0(l.WEBVIEW_TIMEOUT_ERROR);
            }
            boolean zBooleanValue = ((Boolean) c.this.c.f.getValue()).booleanValue();
            l lVar = (l) c.this.c.j.a.getValue();
            if (lVar != null) {
                MolocoLogger.error$default(MolocoLogger.INSTANCE, "TemplateWebView", "Ad failed to load due to unrecoverable error: " + lVar.name(), null, false, 12, null);
                com.moloco.sdk.acm.recorder.b bVar5 = c.this.b;
                com.moloco.sdk.acm.d dVar7 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.WebviewLoadAd.c());
                com.moloco.sdk.internal.client_metrics_data.d dVar8 = com.moloco.sdk.internal.client_metrics_data.d.Result;
                dVar7.a(dVar8.c(), "failure");
                com.moloco.sdk.internal.client_metrics_data.d dVar9 = com.moloco.sdk.internal.client_metrics_data.d.Reason;
                dVar7.a(dVar9.c(), lVar.name());
                dVar7.a("webview_version", str);
                ((com.moloco.sdk.acm.recorder.c) bVar5).a(dVar7);
                com.moloco.sdk.acm.recorder.b bVar6 = c.this.b;
                iVarC.a(dVar8.c(), "failure");
                iVarC.a(dVar9.c(), lVar.name());
                iVarC.a("webview_version", str);
                ((com.moloco.sdk.acm.recorder.c) bVar6).b(iVarC);
                return new l0(lVar);
            }
            if (zBooleanValue) {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateWebView", "Ad loaded successfully in webView", null, false, 12, null);
                com.moloco.sdk.acm.recorder.b bVar7 = c.this.b;
                com.moloco.sdk.acm.d dVar10 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.WebviewLoadAd.c());
                com.moloco.sdk.internal.client_metrics_data.d dVar11 = com.moloco.sdk.internal.client_metrics_data.d.Result;
                dVar10.a(dVar11.c(), "success");
                dVar10.a("webview_version", str);
                ((com.moloco.sdk.acm.recorder.c) bVar7).a(dVar10);
                com.moloco.sdk.acm.recorder.b bVar8 = c.this.b;
                iVarC.a(dVar11.c(), "success");
                iVarC.a("webview_version", str);
                ((com.moloco.sdk.acm.recorder.c) bVar8).b(iVarC);
                return new m0(Unit.a);
            }
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "TemplateWebView", "Ad failed to load due to unknown error", null, false, 12, null);
            com.moloco.sdk.acm.recorder.b bVar9 = c.this.b;
            com.moloco.sdk.acm.d dVar12 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.WebviewLoadAd.c());
            com.moloco.sdk.internal.client_metrics_data.d dVar13 = com.moloco.sdk.internal.client_metrics_data.d.Result;
            dVar12.a(dVar13.c(), "failure");
            com.moloco.sdk.internal.client_metrics_data.d dVar14 = com.moloco.sdk.internal.client_metrics_data.d.Reason;
            dVar12.a(dVar14.c(), "unknown_error");
            dVar12.a("webview_version", str);
            ((com.moloco.sdk.acm.recorder.c) bVar9).a(dVar12);
            com.moloco.sdk.acm.recorder.b bVar10 = c.this.b;
            iVarC.a(dVar13.c(), "failure");
            iVarC.a(dVar14.c(), "unknown_error");
            iVarC.a("webview_version", str);
            ((com.moloco.sdk.acm.recorder.c) bVar10).b(iVarC);
            return new l0(l.UNKNOWN_ERROR);
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.TemplateWebView", f = "TemplateWebView.kt", i = {0, 0}, l = {Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE}, m = "performRenderingCheck", n = {"this", TJAdUnitConstants.String.BEACON_PARAMS}, s = {"L$0", "L$1"})
    public final class C0347c extends ContinuationImpl {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public int e;

        public C0347c(Continuation<? super C0347c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return c.a(c.this, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.TemplateWebView$startCollectingPlaylistItemDisplaying$1", f = "TemplateWebView.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {})
    public final class d extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.a c;
        public final /* synthetic */ a d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.a aVar, a aVar2, Continuation<? super d> continuation) {
            super(2, continuation);
            this.c = aVar;
            this.d = aVar2;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((d) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new d(this.c, this.d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            try {
                if (i2 == 0) {
                    kotlin.b.b(obj);
                    c cVar = c.this;
                    b0 b0Var = cVar.a.c;
                    e eVar = new e(cVar, this.c, this.d);
                    this.a = 1;
                    b0Var.getClass();
                    if (b0.k(b0Var, eVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                }
                throw new KotlinNothingValueException();
            } catch (Exception e) {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateWebView", "Error collecting playlist item displaying events", e, false, 8, null);
                return Unit.a;
            }
        }
    }

    public c(Context context, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.i iVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.h hVar, com.moloco.sdk.acm.recorder.b bVar, boolean z) {
        h hVar2 = new h(iVar, bVar, z);
        bVar.getClass();
        super(context);
        this.a = hVar;
        this.b = bVar;
        this.c = hVar2;
        pa2 pa2Var = ow2.a;
        this.d = abc.b(b46.a);
        this.e = abc.d(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.c(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.a.None, true));
        setWebViewClient(hVar2);
        setScrollBarStyle(0);
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        WebSettings settings = getSettings();
        settings.setSupportZoom(false);
        settings.setJavaScriptEnabled(true);
        setSaveEnabled(false);
        settings.setDomStorageEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(true);
        setBackgroundColor(0);
        this.f = hVar2.j;
        this.g = hVar2.f1756h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(c cVar, a aVar, ContinuationImpl continuationImpl) {
        C0347c c0347c;
        String str;
        cVar.getClass();
        if (continuationImpl instanceof C0347c) {
            c0347c = (C0347c) continuationImpl;
            int i2 = c0347c.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0347c.e = i2 - Integer.MIN_VALUE;
            } else {
                c0347c = cVar.new C0347c(continuationImpl);
            }
        } else {
            c0347c = cVar.new C0347c(continuationImpl);
        }
        Object objA = c0347c.c;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c0347c.e;
        try {
            if (i3 == 0) {
                kotlin.b.b(objA);
                i iVar = i.a;
                float f = aVar.c;
                c0347c.a = cVar;
                c0347c.b = aVar;
                c0347c.e = 1;
                objA = iVar.a(cVar, f, c0347c);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                aVar = (a) c0347c.b;
                cVar = (c) c0347c.a;
                kotlin.b.b(objA);
            }
            str = ((Boolean) objA).booleanValue() ? "black" : "rendered";
        } catch (CancellationException unused) {
            return Unit.a;
        } catch (Exception e) {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "TemplateWebView", "Creative rendering check failed to sample WebView", e, false, 8, null);
            str = "capture_failed";
        }
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateWebView", "Black screen creative rendering check: result=".concat(str), null, false, 12, null);
        String strB = cVar.b();
        com.moloco.sdk.acm.recorder.b bVar = cVar.b;
        com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.CreativeRenderingCheck.c());
        dVar.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), str);
        dVar.a(com.moloco.sdk.internal.client_metrics_data.d.CreativeType.c(), aVar.b);
        dVar.a("webview_version", strB);
        ((com.moloco.sdk.acm.recorder.c) bVar).a(dVar);
        try {
            String string = new JSONObject().put("result", str).put("webview_version", strB).toString();
            string.getClass();
            byte[] bytes = string.getBytes(Charsets.UTF_8);
            bytes.getClass();
            com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.f fVarB = j.b();
            String str2 = aVar.a;
            ContentType.Application.a.getClass();
            fVarB.a(str2, bytes, ContentType.Application.b, null);
        } catch (Exception e2) {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "TemplateWebView", "Creative rendering check URL fire failed", e2, false, 8, null);
        }
        return Unit.a;
    }

    public final String b() {
        String str;
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                PackageInfo currentWebViewPackage = WebView.getCurrentWebViewPackage();
                return (currentWebViewPackage == null || (str = currentWebViewPackage.versionName) == null) ? "unknown" : str;
            }
            PackageManager packageManager = getContext().getPackageManager();
            for (String str2 : cd1.i("com.google.android.webview", "com.android.webview", "com.android.chrome")) {
                PackageInfo packageInfo = packageManager.getPackageInfo(str2, 0);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateWebView", "Pre-O, legacy webview version: " + str2 + " → " + packageInfo.versionName, null, false, 12, null);
                String str3 = packageInfo.versionName;
                str3.getClass();
                if (str3.length() > 0) {
                    String str4 = packageInfo.versionName;
                    str4.getClass();
                    return str4;
                }
            }
            return "unknown";
        } catch (Exception e) {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "TemplateWebView", "WebView version retrieval exception", e, false, 8, null);
            return "unknown";
        }
    }

    @Override // android.webkit.WebView
    public final void destroy() {
        ViewParent parent = getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(this);
        }
        removeAllViews();
        super.destroy();
    }

    @NotNull
    public final cv9 getOrientation$moloco_sdk_release() {
        return this.e;
    }

    @NotNull
    public final cv9 getUnrecoverableError() {
        return this.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateWebView", "onDetachedFromWindow called, cancelling viewScope", null, false, 12, null);
        abc.m(this.d, null);
    }
}
