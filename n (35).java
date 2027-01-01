package com.moloco.sdk.internal.publisher;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.n0;
import com.moloco.sdk.internal.o0;
import com.moloco.sdk.internal.ortb.model.i1;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.Banner;
import com.moloco.sdk.publisher.BannerAdShowListener;
import com.moloco.sdk.publisher.MediationInfo;
import com.moloco.sdk.publisher.MolocoAdKt;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.T$b;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.p0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.s0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.A;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h1;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.abc;
import defpackage.b46;
import defpackage.b54;
import defpackage.bs3;
import defpackage.cv9;
import defpackage.e62;
import defpackage.e94;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l57;
import defpackage.m55;
import defpackage.n41;
import defpackage.ow2;
import defpackage.oz;
import defpackage.pa2;
import defpackage.rj9;
import defpackage.u44;
import defpackage.uq1;
import defpackage.wr6;
import defpackage.ws1;
import defpackage.yt9;
import io.adjoe.utils.widget.bottomsheet.AdjoeBottomSheetConstant;
import java.util.Locale;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
public final class n<L extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t> extends Banner implements e0 {
    public static final /* synthetic */ int z = 0;
    public final Context a;
    public final com.moloco.sdk.internal.services.p b;
    public final com.moloco.sdk.internal.services.events.a c;
    public final String d;
    public final boolean e;
    public final p0 f;
    public final b54 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b f1668h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e62 f1669i;
    public final com.moloco.sdk.internal.b j;
    public final com.moloco.sdk.internal.z k;
    public final com.moloco.sdk.internal.services.x l;
    public final com.moloco.sdk.acm.recorder.b m;
    public final s0 n;
    public final AdFormatType o;
    public boolean p;
    public final com.moloco.sdk.acm.i q;
    public com.moloco.sdk.acm.i r;
    public final uq1 s;
    public final u t;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.q u;
    public com.facebook.d v;
    public BannerAdShowListener w;
    public final o x;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t y;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<com.moloco.sdk.internal.ortb.model.z, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h> {
        public b(Object obj) {
            super(1, obj, n.class, "recreateXenossAd", "recreateXenossAd(Lcom/moloco/sdk/internal/ortb/model/Bid;)Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/AdLoad;", 0);
        }

        /* JADX WARN: Code duplicated, block: B:72:0x0173 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:73:0x0175  */
        /* JADX WARN: Code duplicated, block: B:75:0x017b  */
        /* JADX WARN: Code duplicated, block: B:76:0x0184  */
        /* JADX WARN: Code duplicated, block: B:78:0x0188  */
        /* JADX WARN: Code duplicated, block: B:81:0x0197  */
        /* JADX WARN: Code duplicated, block: B:83:0x019a  */
        /* JADX WARN: Code duplicated, block: B:84:0x019c  */
        /* JADX WARN: Code duplicated, block: B:88:0x01a9  */
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h invoke(com.moloco.sdk.internal.ortb.model.z zVar) {
            int iB;
            int iIntValue;
            int iB2;
            Integer num;
            int iB3;
            int i2;
            Integer num2;
            cv9 cv9VarIsLoaded;
            com.moloco.sdk.internal.ortb.model.x xVar;
            com.moloco.sdk.internal.ortb.model.x xVar2;
            zVar.getClass();
            final n nVar = (n) this.receiver;
            com.moloco.sdk.internal.z zVar2 = nVar.k;
            Context context = nVar.a;
            uq1 uq1Var = nVar.s;
            Regex regex = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.g0.a;
            String str = zVar.a;
            str.getClass();
            nVar.p = StringsKt.M(str, "<VAST", true);
            nVar.b(null);
            C c = (C) nVar.g.invoke(nVar.a, nVar.c, zVar, nVar.f, nVar.f1668h, nVar.j, nVar.l, nVar.u);
            u uVar = nVar.t;
            uVar.a = c;
            com.moloco.sdk.internal.ortb.model.b0 b0Var = zVar.d;
            uVar.b = b0Var.d;
            String str2 = zVar.c;
            uVar.c = str2 != null ? new s(str2) : null;
            i1 i1Var = b0Var.e;
            uVar.f = (i1Var == null || (xVar2 = i1Var.a) == null) ? null : xVar2.b;
            uVar.g = (i1Var == null || (xVar = i1Var.a) == null) ? null : xVar.a;
            uVar.f1681h = (i1Var != null ? i1Var.a : null) != null;
            c.setAdShowListener(nVar.y);
            if (nVar.c()) {
                MolocoLogger.debug$default(MolocoLogger.INSTANCE, "BannerViewImpl", "Using ImpressionViewVisibilityTracker to track ad display state (MREC video / adaptive banner).", false, 4, null);
                yt9 yt9Var = uVar.d;
                if (yt9Var != null) {
                    yt9Var.h(null);
                }
                C c2 = uVar.a;
                if (c2 != null && (cv9VarIsLoaded = c2.isLoaded()) != null) {
                    s0 s0Var = nVar.n;
                    s0Var.getClass();
                    uVar.d = kotlinx.coroutines.flow.e.o(new bs3(new bs3(new kotlinx.coroutines.flow.a0(cv9VarIsLoaded, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0.d(new n41(new T$b(nVar, s0Var, null))), new c(null)), new d(null), 0), new e(nVar, uVar, null), 1), uq1Var);
                }
            } else {
                MolocoLogger.debug$default(MolocoLogger.INSTANCE, "BannerViewImpl", "Banner: Using isAdShowing function to track ad display state.", false, 4, null);
                yt9 yt9Var2 = uVar.d;
                if (yt9Var2 != null) {
                    yt9Var2.h(null);
                }
                C c3 = uVar.a;
                uVar.d = kotlinx.coroutines.flow.e.o(new bs3(new bs3((nVar.e || c3 == null) ? nVar.getIsViewShown() : c3.l(), new f(null), 0), new g(nVar, uVar, null), 1), uq1Var);
            }
            Integer num3 = zVar.g;
            Integer num4 = zVar.f1645h;
            boolean z = nVar.p;
            zVar2.getClass();
            boolean z2 = zVar2 instanceof com.moloco.sdk.internal.x;
            boolean z3 = z2 || (zVar2 instanceof com.moloco.sdk.internal.v);
            if (z3) {
                iB = (z || num3 == null) ? -1 : h1.b(num3.intValue());
            } else {
                iB = h1.b(zVar2.a);
            }
            if (z3) {
                if (num4 != null) {
                    iIntValue = num4.intValue();
                } else {
                    iB2 = 0;
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iB, iB2);
                layoutParams.gravity = 1;
                nVar.addView(c, layoutParams);
                if (z2 || (zVar2 instanceof com.moloco.sdk.internal.v)) {
                    if (z2) {
                        num2 = ((com.moloco.sdk.internal.x) zVar2).c;
                        if (num2 != null) {
                            iB3 = h1.b(num2.intValue());
                        } else {
                            iB3 = -1;
                        }
                    } else if ((zVar2 instanceof com.moloco.sdk.internal.v) || (num = ((com.moloco.sdk.internal.v) zVar2).c) == null) {
                        iB3 = -1;
                    } else {
                        iB3 = h1.b(num.intValue());
                    }
                    if (iB2 > 0) {
                        i2 = iB2;
                    } else {
                        i2 = -2;
                    }
                    nVar.setLayoutParams(new FrameLayout.LayoutParams(iB3, i2));
                }
                if (uVar.f1681h) {
                    context.getClass();
                    final A a = new A(context);
                    a.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    a.setBackgroundColor(0);
                    final kotlinx.coroutines.flow.b0 b0VarD = e94.d(0, 0, null, 7);
                    ki1.C(uq1Var, null, null, new i(b0VarD, nVar, null), 3);
                    a.setOnTouchListener(new View.OnTouchListener() { // from class: com.moloco.sdk.internal.publisher.x

                        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
                        @DebugMetadata(c = "com.moloco.sdk.internal.publisher.InitializationHandler", f = "InitializationHandler.kt", i = {}, l = {85}, m = "awaitAdFactory", n = {}, s = {})
                        public final class b extends ContinuationImpl {
                            public /* synthetic */ Object a;
                            public final /* synthetic */ j0 b;
                            public int c;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public b(j0 j0Var, Continuation<? super b> continuation) {
                                super(continuation);
                                this.b = j0Var;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            @Nullable
                            public final Object invokeSuspend(@NotNull Object obj) {
                                this.a = obj;
                                this.c |= Integer.MIN_VALUE;
                                return this.b.c(this);
                            }
                        }

                        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
                        @DebugMetadata(c = "com.moloco.sdk.internal.publisher.InitializationHandler$awaitAdFactory$adFactory$1", f = "InitializationHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                        public final class c extends SuspendLambda implements Function2<com.moloco.sdk.internal.h, Continuation<? super Boolean>, Object> {
                            public int a;
                            public /* synthetic */ Object b;

                            public c(Continuation<? super c> continuation) {
                                super(2, continuation);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                            public final Object invoke(com.moloco.sdk.internal.h hVar, Continuation<? super Boolean> continuation) {
                                return ((c) create(hVar, continuation)).invokeSuspend(Unit.a);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                c cVar = new c(continuation);
                                cVar.b = obj;
                                return cVar;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                m55.getCOROUTINE_SUSPENDED();
                                if (this.a == 0) {
                                    kotlin.b.b(obj);
                                    return Boxing.boxBoolean(((com.moloco.sdk.internal.h) this.b) != null);
                                }
                                j2b.h("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        }

                        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
                        @DebugMetadata(c = "com.moloco.sdk.internal.publisher.InitializationHandler", f = "InitializationHandler.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3}, l = {150, AdjoeBottomSheetConstant.WINDOW_BACKGROUND_ALPHA, 183, 184, 192}, m = "handleInitializationResult", n = {"result", "trackingApi", "metricsRecorder", "initTimerEvent", "latency", "result", "metricsRecorder", "initTimerEvent", "this", "trackingApi", "metricsRecorder", "initTimerEvent", "$this$handleInitializationResult_u24lambda_u240", "latency", "this", "metricsRecorder", "initTimerEvent", "$this$handleInitializationResult_u24lambda_u240"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3"})
                        public final class d extends ContinuationImpl {
                            public Object a;
                            public Object b;
                            public Object c;
                            public Object d;
                            public Object e;
                            public long f;
                            public /* synthetic */ Object g;

                            /* JADX INFO: renamed from: h, reason: collision with root package name */
                            public final /* synthetic */ j0 f1682h;

                            /* JADX INFO: renamed from: i, reason: collision with root package name */
                            public int f1683i;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public d(j0 j0Var, Continuation<? super d> continuation) {
                                super(continuation);
                                this.f1682h = j0Var;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            @Nullable
                            public final Object invokeSuspend(@NotNull Object obj) {
                                this.g = obj;
                                this.f1683i |= Integer.MIN_VALUE;
                                return j0.a(this.f1682h, null, 0L, null, null, null, this);
                            }
                        }

                        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
                        @DebugMetadata(c = "com.moloco.sdk.internal.publisher.InitializationHandler", f = "InitializationHandler.kt", i = {0, 0, 0, 1}, l = {112, Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE, 120}, m = "initialize", n = {"this", "metricsRecorder", "clientFailureType", "clientFailureType"}, s = {"L$0", "L$1", "L$2", "L$0"})
                        public final class e extends ContinuationImpl {
                            public Object a;
                            public Object b;
                            public Object c;
                            public /* synthetic */ Object d;
                            public final /* synthetic */ j0 e;
                            public int f;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public e(j0 j0Var, Continuation<? super e> continuation) {
                                super(continuation);
                                this.e = j0Var;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            @Nullable
                            public final Object invokeSuspend(@NotNull Object obj) {
                                this.d = obj;
                                this.f |= Integer.MIN_VALUE;
                                return this.e.b(null, null, null, null, this);
                            }
                        }

                        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
                        @DebugMetadata(c = "com.moloco.sdk.internal.publisher.InitializationHandler$startInitialization$2", f = "InitializationHandler.kt", i = {0, 0, 1}, l = {134, 138}, m = "invokeSuspend", n = {"acmInitTimer", "startTime", "result"}, s = {"L$0", "J$0", "L$0"})
                        public final class f extends SuspendLambda implements Function2<ws1, Continuation<? super n0>, Object> {
                            public Object a;
                            public long b;
                            public int c;
                            public final /* synthetic */ com.moloco.sdk.acm.recorder.b d;
                            public final /* synthetic */ j0 e;
                            public final /* synthetic */ String f;
                            public final /* synthetic */ MediationInfo g;

                            /* JADX INFO: renamed from: h, reason: collision with root package name */
                            public final /* synthetic */ com.moloco.sdk.internal.services.init.k f1684h;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public f(com.moloco.sdk.acm.recorder.b bVar, j0 j0Var, String str, MediationInfo mediationInfo, com.moloco.sdk.internal.services.init.k kVar, Continuation<? super f> continuation) {
                                super(2, continuation);
                                this.d = bVar;
                                this.e = j0Var;
                                this.f = str;
                                this.g = mediationInfo;
                                this.f1684h = kVar;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                            public final Object invoke(ws1 ws1Var, Continuation<? super n0> continuation) {
                                return ((f) create(ws1Var, continuation)).invokeSuspend(Unit.a);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                return new f(this.d, this.e, this.f, this.g, this.f1684h, continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) throws Throwable {
                                com.moloco.sdk.acm.i iVarC;
                                long j;
                                Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                                int i2 = this.c;
                                if (i2 == 0) {
                                    kotlin.b.b(obj);
                                    MolocoLogger.info$default(MolocoLogger.INSTANCE, "InitializationHandler", "startInitialization switch to Dispatchers.IO", null, false, 12, null);
                                    iVarC = ((com.moloco.sdk.acm.recorder.c) this.d).c(com.moloco.sdk.internal.client_metrics_data.e.SDKInit.c());
                                    this.e.a.getClass();
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    com.moloco.sdk.service_locator.f fVar = com.moloco.sdk.service_locator.f.a;
                                    com.moloco.sdk.internal.services.init.j jVar = (com.moloco.sdk.internal.services.init.j) com.moloco.sdk.service_locator.f.e.getValue();
                                    String str = this.f;
                                    MediationInfo mediationInfo = this.g;
                                    this.a = iVarC;
                                    this.b = jCurrentTimeMillis;
                                    this.c = 1;
                                    obj = jVar.c(str, mediationInfo, this);
                                    if (obj != coroutine_suspended) {
                                        j = jCurrentTimeMillis;
                                    }
                                }
                                if (i2 != 1) {
                                    if (i2 != 2) {
                                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    n0 n0Var = (n0) this.a;
                                    kotlin.b.b(obj);
                                    return n0Var;
                                }
                                j = this.b;
                                iVarC = (com.moloco.sdk.acm.i) this.a;
                                kotlin.b.b(obj);
                                com.moloco.sdk.acm.i iVar = iVarC;
                                n0 n0Var2 = (n0) obj;
                                this.e.a.getClass();
                                long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
                                j0 j0Var = this.e;
                                com.moloco.sdk.internal.services.init.k kVar = this.f1684h;
                                com.moloco.sdk.acm.recorder.b bVar = this.d;
                                this.a = n0Var2;
                                this.c = 2;
                                return j0.a(j0Var, n0Var2, jCurrentTimeMillis2, kVar, bVar, iVar, this) == coroutine_suspended ? coroutine_suspended : n0Var2;
                            }
                        }

                        @Override // android.view.View.OnTouchListener
                        public final boolean onTouch(View view, MotionEvent motionEvent) {
                            n nVar2 = nVar;
                            ki1.C(nVar2.s, null, null, new n.j(motionEvent, a, nVar2, b0VarD, null), 3);
                            return false;
                        }
                    });
                    nVar.addView(a, new FrameLayout.LayoutParams(-1, iB2));
                }
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.b bVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.b(nVar.f, context);
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams2.gravity = 8388691;
                bVar.setPadding(12, 0, 0, 12);
                bVar.setPrivacyUrl("https://cdn-f.adsmoloco.com/moloco-cdn/advertising-policy.html");
                bVar.setOnButtonRenderedListener(new y(nVar, 0));
                bVar.setLayoutParams(layoutParams2);
                nVar.addView(bVar);
                return c;
            }
            iIntValue = zVar2.b;
            iB2 = h1.b(iIntValue);
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iB, iB2);
            layoutParams3.gravity = 1;
            nVar.addView(c, layoutParams3);
            if (z2) {
                if (z2) {
                    num2 = ((com.moloco.sdk.internal.x) zVar2).c;
                    if (num2 != null) {
                        iB3 = h1.b(num2.intValue());
                    } else {
                        iB3 = -1;
                    }
                } else if (zVar2 instanceof com.moloco.sdk.internal.v) {
                    iB3 = -1;
                } else {
                    iB3 = -1;
                }
                if (iB2 > 0) {
                    i2 = iB2;
                } else {
                    i2 = -2;
                }
                nVar.setLayoutParams(new FrameLayout.LayoutParams(iB3, i2));
            } else {
                if (z2) {
                    num2 = ((com.moloco.sdk.internal.x) zVar2).c;
                    if (num2 != null) {
                        iB3 = h1.b(num2.intValue());
                    } else {
                        iB3 = -1;
                    }
                } else if (zVar2 instanceof com.moloco.sdk.internal.v) {
                    iB3 = -1;
                } else {
                    iB3 = -1;
                }
                if (iB2 > 0) {
                    i2 = iB2;
                } else {
                    i2 = -2;
                }
                nVar.setLayoutParams(new FrameLayout.LayoutParams(iB3, i2));
            }
            if (uVar.f1681h) {
                context.getClass();
                final A a2 = new A(context);
                a2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                a2.setBackgroundColor(0);
                final kotlinx.coroutines.flow.b0 b0VarD2 = e94.d(0, 0, null, 7);
                ki1.C(uq1Var, null, null, new i(b0VarD2, nVar, null), 3);
                a2.setOnTouchListener(new View.OnTouchListener() { // from class: com.moloco.sdk.internal.publisher.x

                    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
                    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.InitializationHandler", f = "InitializationHandler.kt", i = {}, l = {85}, m = "awaitAdFactory", n = {}, s = {})
                    public final class b extends ContinuationImpl {
                        public /* synthetic */ Object a;
                        public final /* synthetic */ j0 b;
                        public int c;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public b(j0 j0Var, Continuation<? super b> continuation) {
                            super(continuation);
                            this.b = j0Var;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @Nullable
                        public final Object invokeSuspend(@NotNull Object obj) {
                            this.a = obj;
                            this.c |= Integer.MIN_VALUE;
                            return this.b.c(this);
                        }
                    }

                    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
                    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.InitializationHandler$awaitAdFactory$adFactory$1", f = "InitializationHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    public final class c extends SuspendLambda implements Function2<com.moloco.sdk.internal.h, Continuation<? super Boolean>, Object> {
                        public int a;
                        public /* synthetic */ Object b;

                        public c(Continuation<? super c> continuation) {
                            super(2, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public final Object invoke(com.moloco.sdk.internal.h hVar, Continuation<? super Boolean> continuation) {
                            return ((c) create(hVar, continuation)).invokeSuspend(Unit.a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            c cVar = new c(continuation);
                            cVar.b = obj;
                            return cVar;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            m55.getCOROUTINE_SUSPENDED();
                            if (this.a == 0) {
                                kotlin.b.b(obj);
                                return Boxing.boxBoolean(((com.moloco.sdk.internal.h) this.b) != null);
                            }
                            j2b.h("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }

                    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
                    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.InitializationHandler", f = "InitializationHandler.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3}, l = {150, AdjoeBottomSheetConstant.WINDOW_BACKGROUND_ALPHA, 183, 184, 192}, m = "handleInitializationResult", n = {"result", "trackingApi", "metricsRecorder", "initTimerEvent", "latency", "result", "metricsRecorder", "initTimerEvent", "this", "trackingApi", "metricsRecorder", "initTimerEvent", "$this$handleInitializationResult_u24lambda_u240", "latency", "this", "metricsRecorder", "initTimerEvent", "$this$handleInitializationResult_u24lambda_u240"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3"})
                    public final class d extends ContinuationImpl {
                        public Object a;
                        public Object b;
                        public Object c;
                        public Object d;
                        public Object e;
                        public long f;
                        public /* synthetic */ Object g;

                        /* JADX INFO: renamed from: h, reason: collision with root package name */
                        public final /* synthetic */ j0 f1682h;

                        /* JADX INFO: renamed from: i, reason: collision with root package name */
                        public int f1683i;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public d(j0 j0Var, Continuation<? super d> continuation) {
                            super(continuation);
                            this.f1682h = j0Var;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @Nullable
                        public final Object invokeSuspend(@NotNull Object obj) {
                            this.g = obj;
                            this.f1683i |= Integer.MIN_VALUE;
                            return j0.a(this.f1682h, null, 0L, null, null, null, this);
                        }
                    }

                    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
                    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.InitializationHandler", f = "InitializationHandler.kt", i = {0, 0, 0, 1}, l = {112, Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE, 120}, m = "initialize", n = {"this", "metricsRecorder", "clientFailureType", "clientFailureType"}, s = {"L$0", "L$1", "L$2", "L$0"})
                    public final class e extends ContinuationImpl {
                        public Object a;
                        public Object b;
                        public Object c;
                        public /* synthetic */ Object d;
                        public final /* synthetic */ j0 e;
                        public int f;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public e(j0 j0Var, Continuation<? super e> continuation) {
                            super(continuation);
                            this.e = j0Var;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @Nullable
                        public final Object invokeSuspend(@NotNull Object obj) {
                            this.d = obj;
                            this.f |= Integer.MIN_VALUE;
                            return this.e.b(null, null, null, null, this);
                        }
                    }

                    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
                    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.InitializationHandler$startInitialization$2", f = "InitializationHandler.kt", i = {0, 0, 1}, l = {134, 138}, m = "invokeSuspend", n = {"acmInitTimer", "startTime", "result"}, s = {"L$0", "J$0", "L$0"})
                    public final class f extends SuspendLambda implements Function2<ws1, Continuation<? super n0>, Object> {
                        public Object a;
                        public long b;
                        public int c;
                        public final /* synthetic */ com.moloco.sdk.acm.recorder.b d;
                        public final /* synthetic */ j0 e;
                        public final /* synthetic */ String f;
                        public final /* synthetic */ MediationInfo g;

                        /* JADX INFO: renamed from: h, reason: collision with root package name */
                        public final /* synthetic */ com.moloco.sdk.internal.services.init.k f1684h;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public f(com.moloco.sdk.acm.recorder.b bVar, j0 j0Var, String str, MediationInfo mediationInfo, com.moloco.sdk.internal.services.init.k kVar, Continuation<? super f> continuation) {
                            super(2, continuation);
                            this.d = bVar;
                            this.e = j0Var;
                            this.f = str;
                            this.g = mediationInfo;
                            this.f1684h = kVar;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public final Object invoke(ws1 ws1Var, Continuation<? super n0> continuation) {
                            return ((f) create(ws1Var, continuation)).invokeSuspend(Unit.a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            return new f(this.d, this.e, this.f, this.g, this.f1684h, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) throws Throwable {
                            com.moloco.sdk.acm.i iVarC;
                            long j;
                            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                            int i2 = this.c;
                            if (i2 == 0) {
                                kotlin.b.b(obj);
                                MolocoLogger.info$default(MolocoLogger.INSTANCE, "InitializationHandler", "startInitialization switch to Dispatchers.IO", null, false, 12, null);
                                iVarC = ((com.moloco.sdk.acm.recorder.c) this.d).c(com.moloco.sdk.internal.client_metrics_data.e.SDKInit.c());
                                this.e.a.getClass();
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                com.moloco.sdk.service_locator.f fVar = com.moloco.sdk.service_locator.f.a;
                                com.moloco.sdk.internal.services.init.j jVar = (com.moloco.sdk.internal.services.init.j) com.moloco.sdk.service_locator.f.e.getValue();
                                String str = this.f;
                                MediationInfo mediationInfo = this.g;
                                this.a = iVarC;
                                this.b = jCurrentTimeMillis;
                                this.c = 1;
                                obj = jVar.c(str, mediationInfo, this);
                                if (obj != coroutine_suspended) {
                                    j = jCurrentTimeMillis;
                                }
                            }
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                n0 n0Var = (n0) this.a;
                                kotlin.b.b(obj);
                                return n0Var;
                            }
                            j = this.b;
                            iVarC = (com.moloco.sdk.acm.i) this.a;
                            kotlin.b.b(obj);
                            com.moloco.sdk.acm.i iVar = iVarC;
                            n0 n0Var2 = (n0) obj;
                            this.e.a.getClass();
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
                            j0 j0Var = this.e;
                            com.moloco.sdk.internal.services.init.k kVar = this.f1684h;
                            com.moloco.sdk.acm.recorder.b bVar = this.d;
                            this.a = n0Var2;
                            this.c = 2;
                            return j0.a(j0Var, n0Var2, jCurrentTimeMillis2, kVar, bVar, iVar, this) == coroutine_suspended ? coroutine_suspended : n0Var2;
                        }
                    }

                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        n nVar2 = nVar;
                        ki1.C(nVar2.s, null, null, new n.j(motionEvent, a2, nVar2, b0VarD2, null), 3);
                        return false;
                    }
                });
                nVar.addView(a2, new FrameLayout.LayoutParams(-1, iB2));
            }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.b bVar2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.b(nVar.f, context);
            FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams4.gravity = 8388691;
            bVar2.setPadding(12, 0, 0, 12);
            bVar2.setPrivacyUrl("https://cdn-f.adsmoloco.com/moloco-cdn/advertising-policy.html");
            bVar2.setOnButtonRenderedListener(new y(nVar, 0));
            bVar2.setLayoutParams(layoutParams4);
            nVar.addView(bVar2);
            return c;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.BannerViewImpl$listenToAdDisplayState$1$1", f = "Banner.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class c extends SuspendLambda implements u44 {
        public int a;
        public /* synthetic */ boolean b;
        public /* synthetic */ boolean c;

        public c(Continuation<? super c> continuation) {
            super(3, continuation);
        }

        public final Object a(boolean z, boolean z2, Continuation<? super Boolean> continuation) {
            c cVar = new c(continuation);
            cVar.b = z;
            cVar.c = z2;
            return cVar.invokeSuspend(Unit.a);
        }

        @Override // defpackage.u44
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), (Continuation) obj3);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a == 0) {
                kotlin.b.b(obj);
                return Boxing.boxBoolean(this.b && this.c);
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.BannerViewImpl$listenToAdDisplayState$1$2", f = "Banner.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class d extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {
        public int a;
        public /* synthetic */ boolean b;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        public final Object a(boolean z, Continuation<? super Boolean> continuation) {
            return ((d) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(continuation);
            dVar.b = ((Boolean) obj).booleanValue();
            return dVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Boolean) obj).booleanValue(), (Continuation) obj2);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a == 0) {
                kotlin.b.b(obj);
                return Boxing.boxBoolean(!this.b);
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.BannerViewImpl$listenToAdDisplayState$1$3", f = "Banner.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class e extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
        public int a;
        public /* synthetic */ boolean b;
        public final /* synthetic */ n<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t> c;
        public final /* synthetic */ u d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(n<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t> nVar, u uVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.c = nVar;
            this.d = uVar;
        }

        public final Object a(boolean z, Continuation<? super Unit> continuation) {
            return ((e) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.c, this.d, continuation);
            eVar.b = ((Boolean) obj).booleanValue();
            return eVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Boolean) obj).booleanValue(), (Continuation) obj2);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String string;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j creativeType;
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            boolean z = this.b;
            n<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t> nVar = this.c;
            u uVar = nVar.t;
            uVar.e = z;
            if (z) {
                com.moloco.sdk.acm.i iVar = nVar.r;
                if (iVar != null) {
                    C c = uVar.a;
                    if (c == null || (creativeType = c.getCreativeType()) == null || (string = creativeType.name()) == null) {
                        string = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.UNKNOWN.toString();
                    }
                    String lowerCase = string.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    com.moloco.sdk.acm.recorder.b bVar = nVar.m;
                    String strC = com.moloco.sdk.internal.client_metrics_data.d.AdType.c();
                    String lowerCase2 = nVar.o.name().toLowerCase(Locale.ROOT);
                    lowerCase2.getClass();
                    iVar.a(strC, lowerCase2);
                    iVar.a(com.moloco.sdk.internal.client_metrics_data.d.CreativeType.c(), lowerCase);
                    ((com.moloco.sdk.acm.recorder.c) bVar).b(iVar);
                }
                String strD = n.d(this.c);
                MolocoLogger.debug$default(MolocoLogger.INSTANCE, "BannerViewImpl", "Banner parent view type: ".concat(strD), false, 4, null);
                n<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t> nVar2 = this.c;
                com.facebook.d dVar = nVar2.v;
                if (dVar != null) {
                    dVar.e(MolocoAdKt.createAdInfo$default(nVar2.d, null, null, 6, null), strD);
                }
            } else {
                com.facebook.d dVar2 = nVar.v;
                if (dVar2 != null) {
                    dVar2.onAdHidden(MolocoAdKt.createAdInfo$default(nVar.d, null, null, 6, null));
                }
                yt9 yt9Var = this.d.d;
                if (yt9Var != null) {
                    yt9Var.h(null);
                }
            }
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.BannerViewImpl$listenToAdDisplayState$1$4", f = "Banner.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class f extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {
        public int a;
        public /* synthetic */ boolean b;

        public f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        public final Object a(boolean z, Continuation<? super Boolean> continuation) {
            return ((f) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(continuation);
            fVar.b = ((Boolean) obj).booleanValue();
            return fVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Boolean) obj).booleanValue(), (Continuation) obj2);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a == 0) {
                kotlin.b.b(obj);
                return Boxing.boxBoolean(!this.b);
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.BannerViewImpl$listenToAdDisplayState$1$5", f = "Banner.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class g extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
        public int a;
        public /* synthetic */ boolean b;
        public final /* synthetic */ n<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t> c;
        public final /* synthetic */ u d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(n<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t> nVar, u uVar, Continuation<? super g> continuation) {
            super(2, continuation);
            this.c = nVar;
            this.d = uVar;
        }

        public final Object a(boolean z, Continuation<? super Unit> continuation) {
            return ((g) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g gVar = new g(this.c, this.d, continuation);
            gVar.b = ((Boolean) obj).booleanValue();
            return gVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Boolean) obj).booleanValue(), (Continuation) obj2);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String string;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j creativeType;
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            boolean z = this.b;
            n<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t> nVar = this.c;
            if (z) {
                com.moloco.sdk.acm.i iVar = nVar.r;
                if (iVar != null) {
                    C c = nVar.t.a;
                    if (c == null || (creativeType = c.getCreativeType()) == null || (string = creativeType.name()) == null) {
                        string = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.UNKNOWN.toString();
                    }
                    String lowerCase = string.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    com.moloco.sdk.acm.recorder.b bVar = nVar.m;
                    String strC = com.moloco.sdk.internal.client_metrics_data.d.AdType.c();
                    String lowerCase2 = nVar.o.name().toLowerCase(Locale.ROOT);
                    lowerCase2.getClass();
                    iVar.a(strC, lowerCase2);
                    iVar.a(com.moloco.sdk.internal.client_metrics_data.d.CreativeType.c(), lowerCase);
                    ((com.moloco.sdk.acm.recorder.c) bVar).b(iVar);
                }
                String strD = n.d(this.c);
                MolocoLogger.debug$default(MolocoLogger.INSTANCE, "BannerViewImpl", "Banner parent view type: ".concat(strD), false, 4, null);
                n<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t> nVar2 = this.c;
                com.facebook.d dVar = nVar2.v;
                if (dVar != null) {
                    dVar.e(MolocoAdKt.createAdInfo$default(nVar2.d, null, null, 6, null), strD);
                }
            } else {
                com.facebook.d dVar2 = nVar.v;
                if (dVar2 != null) {
                    dVar2.onAdHidden(MolocoAdKt.createAdInfo$default(nVar.d, null, null, 6, null));
                }
                yt9 yt9Var = this.d.d;
                if (yt9Var != null) {
                    yt9Var.h(null);
                }
            }
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.BannerViewImpl$load$1", f = "Banner.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class h extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ n<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t> b;
        public final /* synthetic */ String c;
        public final /* synthetic */ AdLoad.Listener d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(n<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t> nVar, String str, AdLoad.Listener listener, Continuation<? super h> continuation) {
            super(2, continuation);
            this.b = nVar;
            this.c = str;
            this.d = listener;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((h) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.b, this.c, this.d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            this.b.x.load(this.c, this.d);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.BannerViewImpl$recreateXenossAd$touchInterceptor$1$1", f = "Banner.kt", i = {}, l = {Sdk.SDKError.Reason.MRAID_UNRECOGNIZED_COMMAND_VALUE}, m = "invokeSuspend", n = {}, s = {})
    public final class i extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ rj9 b;
        public final /* synthetic */ n<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(rj9 rj9Var, n<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t> nVar, Continuation<? super i> continuation) {
            super(2, continuation);
            this.b = rj9Var;
            this.c = nVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((i) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.b, this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                rj9 rj9Var = this.b;
                a0 a0Var = new a0(this.c, 0);
                this.a = 1;
                if (rj9Var.collect(a0Var, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            l57.j();
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.BannerViewImpl$recreateXenossAd$touchInterceptor$1$2$1", f = "Banner.kt", i = {}, l = {330}, m = "invokeSuspend", n = {}, s = {})
    public final class j extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ MotionEvent b;
        public final /* synthetic */ A c;
        public final /* synthetic */ n<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t> d;
        public final /* synthetic */ wr6 e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(MotionEvent motionEvent, A a, n<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t> nVar, wr6 wr6Var, Continuation<? super j> continuation) {
            super(2, continuation);
            this.b = motionEvent;
            this.c = a;
            this.d = nVar;
            this.e = wr6Var;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((j) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.b, this.c, this.d, this.e, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x009a  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objA;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                MotionEvent motionEvent = this.b;
                if (motionEvent != null) {
                    A a = this.c;
                    n<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t> nVar = this.d;
                    wr6 wr6Var = this.e;
                    com.moloco.sdk.internal.services.x xVar = nVar.l;
                    u uVar = nVar.t;
                    String str = uVar.g;
                    String str2 = uVar.f;
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.q qVar = nVar.u;
                    this.a = 1;
                    int i3 = A.a;
                    o0 o0Var = (o0) com.moloco.sdk.internal.a.a.getValue();
                    a.getClass();
                    if (motionEvent.getAction() == 0) {
                        int[] iArr = new int[2];
                        a.getLocationOnScreen(iArr);
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.model.a aVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.model.a(oz.w(iArr), oz.G(iArr), a.getHeight(), a.getWidth(), (int) (motionEvent.getX() + oz.w(iArr)), (int) (motionEvent.getY() + oz.G(iArr)));
                        if (str != null) {
                            Boxing.boxBoolean(o0Var.a(str, System.currentTimeMillis(), null));
                        }
                        if (str2 == null || (objA = xVar.a(str2, aVar, qVar, wr6Var, this)) != m55.getCOROUTINE_SUSPENDED()) {
                            objA = Unit.a;
                        }
                    } else {
                        objA = Unit.a;
                    }
                    if (objA == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Context context, com.moloco.sdk.internal.services.p pVar, com.moloco.sdk.internal.services.events.a aVar, String str, boolean z2, p0 p0Var, m.a aVar2, m.b bVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b bVar2, e62 e62Var, com.moloco.sdk.internal.b bVar3, com.moloco.sdk.internal.z zVar, com.moloco.sdk.internal.services.x xVar, com.moloco.sdk.acm.recorder.b bVar4, s0 s0Var, AdFormatType adFormatType) {
        super(context);
        str.getClass();
        aVar2.getClass();
        bVar.getClass();
        bVar4.getClass();
        adFormatType.getClass();
        this.a = context;
        this.b = pVar;
        this.c = aVar;
        this.d = str;
        this.e = z2;
        this.f = p0Var;
        this.g = aVar2;
        this.f1668h = bVar2;
        this.f1669i = e62Var;
        this.j = bVar3;
        this.k = zVar;
        this.l = xVar;
        this.m = bVar4;
        this.n = s0Var;
        this.o = adFormatType;
        com.moloco.sdk.acm.recorder.c cVar = (com.moloco.sdk.acm.recorder.c) bVar4;
        com.moloco.sdk.acm.i iVarC = cVar.c(com.moloco.sdk.internal.client_metrics_data.e.CreateToLoad.c());
        String strC = com.moloco.sdk.internal.client_metrics_data.d.AdType.c();
        String lowerCase = adFormatType.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        iVarC.a(strC, lowerCase);
        this.q = iVarC;
        pa2 pa2Var = ow2.a;
        uq1 uq1VarB = abc.b(b46.a);
        this.s = uq1VarB;
        u uVar = new u();
        uVar.a = null;
        uVar.b = null;
        uVar.c = null;
        uVar.d = null;
        uVar.e = false;
        uVar.f = null;
        uVar.g = null;
        uVar.f1681h = false;
        this.t = uVar;
        this.u = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.q();
        this.x = p.a(uq1VarB, new y(this, 1), str, new b(this), adFormatType, (com.moloco.sdk.internal.services.i) com.moloco.sdk.service_locator.a.a.getValue(), cVar, new z(this, 3));
        this.y = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t) bVar.invoke(new b0(this));
    }

    public static final String d(n nVar) {
        Object parent = nVar.getParent();
        while (parent != null) {
            String simpleName = parent.getClass().getSimpleName();
            if (StringsKt.M(simpleName, "RecyclerView", false) || StringsKt.M(simpleName, "ScrollView", false) || StringsKt.M(simpleName, "ListView", false) || StringsKt.M(simpleName, "ViewPager", false) || StringsKt.M(simpleName, "HorizontalScrollView", false) || StringsKt.M(simpleName, "AndroidComposeView", false)) {
                return simpleName;
            }
            View view = parent instanceof View ? (View) parent : null;
            parent = view != null ? view.getParent() : null;
        }
        return "none";
    }

    @Override // com.moloco.sdk.internal.publisher.e0
    public final void a(long j2, long j3) {
        this.f1669i.a(j2, j3);
    }

    public final void b(com.moloco.sdk.internal.e0 e0Var) {
        boolean zBooleanValue;
        com.facebook.d dVar;
        com.facebook.d dVar2;
        u uVar = this.t;
        yt9 yt9Var = uVar.d;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        uVar.d = null;
        if (c()) {
            MolocoLogger.debug$default(MolocoLogger.INSTANCE, "BannerViewImpl", "isAdShowing state set from ImpressionViewVisibilityTracker (MREC video / adaptive banner).", false, 4, null);
            zBooleanValue = uVar.e;
        } else {
            MolocoLogger.debug$default(MolocoLogger.INSTANCE, "BannerViewImpl", "Banner: isAdShowing state set from isAdShowing function.", false, 4, null);
            C c2 = uVar.a;
            zBooleanValue = ((Boolean) ((this.e || c2 == null) ? getIsViewShown() : c2.l()).getValue()).booleanValue();
        }
        C c3 = uVar.a;
        if (c3 != null) {
            c3.destroy();
        }
        uVar.a = null;
        if (e0Var != null && (dVar2 = this.v) != null) {
            ((com.moloco.sdk.internal.publisher.b) dVar2.b).b(e0Var);
        }
        if (zBooleanValue && (dVar = this.v) != null) {
            dVar.onAdHidden(MolocoAdKt.createAdInfo$default(this.d, null, null, 6, null));
        }
        uVar.b = null;
        if (c()) {
            uVar.e = false;
        }
        uVar.c = null;
    }

    public final boolean c() {
        boolean z2 = this.p;
        AdFormatType adFormatType = this.o;
        adFormatType.getClass();
        return (adFormatType == AdFormatType.MREC && z2) || (adFormatType == AdFormatType.INLINE_ADAPTIVE_BANNER || adFormatType == AdFormatType.ANCHORED_ADAPTIVE_BANNER);
    }

    @Override // com.moloco.sdk.publisher.Destroyable
    public final void destroy() {
        abc.m(this.s, null);
        b(null);
        setAdShowListener(null);
        this.v = null;
    }

    @Override // com.moloco.sdk.publisher.Banner
    @Nullable
    public BannerAdShowListener getAdShowListener() {
        return this.w;
    }

    /* JADX INFO: renamed from: getCreateAdObjectDuration-UwyO8pc, reason: not valid java name */
    public long m482getCreateAdObjectDurationUwyO8pc() {
        return this.f1669i.b;
    }

    @Override // com.moloco.sdk.publisher.AdLoad
    public final boolean isLoaded() {
        return this.x.k;
    }

    @Override // com.moloco.sdk.publisher.AdLoad
    public final void load(String str, AdLoad.Listener listener) {
        str.getClass();
        com.moloco.sdk.acm.recorder.c cVar = (com.moloco.sdk.acm.recorder.c) this.m;
        cVar.b(this.q);
        this.r = cVar.c(com.moloco.sdk.internal.client_metrics_data.e.LoadToShow.c());
        ki1.C(this.s, null, null, new h(this, str, listener, null), 3);
    }

    @Override // com.moloco.sdk.publisher.Banner
    public void setAdShowListener(@Nullable BannerAdShowListener bannerAdShowListener) {
        com.facebook.d dVar = new com.facebook.d(bannerAdShowListener, this.b, this.c, new z(this, 0), new z(this, 1), this.o, this.m, new z(this, 2));
        this.v = dVar;
        this.w = (BannerAdShowListener) dVar.c;
    }

    /* JADX INFO: renamed from: setCreateAdObjectDuration-LRDsOJo, reason: not valid java name */
    public void m483setCreateAdObjectDurationLRDsOJo(long j2) {
        this.f1669i.b = j2;
    }
}
