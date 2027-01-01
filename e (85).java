package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.internal.m0;
import com.moloco.sdk.internal.n0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.A$b;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.A$c;
import defpackage.abc;
import defpackage.bs3;
import defpackage.cv9;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.m55;
import defpackage.uq1;
import defpackage.ws1;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.f0;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class e {
    public static com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.b c;
    public static A$b e;
    public static f f;
    public static com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static A$c f1738h;
    public static com.moloco.sdk.acm.db.b k;
    public static com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.c l;
    public static com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.b m;
    public static com.moloco.sdk.acm.recorder.b n;
    public static WeakReference a = new WeakReference(null);
    public static WeakReference b = new WeakReference(null);
    public static Function2 d = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.d.a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Function0 f1739i = new com.moloco.sdk.service_locator.i(7);
    public static Function0 j = new com.moloco.sdk.service_locator.i(8);

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidBaseAd$loadAndReadyMraid$2", f = "MraidBaseAd.kt", i = {}, l = {172}, m = "invokeSuspend", n = {}, s = {})
    public final class a extends SuspendLambda implements Function2<ws1, Continuation<? super n0>, Object> {
        public int a;
        public final /* synthetic */ h b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(h hVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.b = hVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super n0> continuation) {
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
            if (i2 == 0) {
                kotlin.b.b(obj);
                h hVar = this.b;
                i iVar = hVar.g;
                String str = hVar.a;
                this.a = 1;
                v vVar = iVar.e;
                boolean z = iVar.a;
                vVar.getClass();
                obj = abc.v(new v.b(z, vVar, str, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            n0 n0Var = (n0) obj;
            boolean z2 = n0Var instanceof l0;
            if (z2) {
                return n0Var;
            }
            h hVar2 = this.b;
            i iVar2 = hVar2.g;
            iVar2.h("mraidbridge.setSupports(false,false,false,false,true)");
            r rVar = hVar2.b;
            uq1 uq1Var = hVar2.f1740h;
            c0 c0Var = hVar2.j;
            rVar.getClass();
            iVar2.h("mraidbridge.setPlacementType(" + JSONObject.quote(rVar.c()) + ')');
            f0 f0Var = c0Var.f;
            f0 f0Var2 = c0Var.f1737i;
            iVar2.h("mraidbridge.setIsViewable(" + ((Boolean) f0Var.getValue()).booleanValue() + ')');
            iVar2.d(((b0) f0Var2.getValue()).a);
            hVar2.f(t.Default);
            ki1.C(uq1Var, null, null, new b(hVar2, null), 3);
            kotlinx.coroutines.flow.e.o(new bs3(hVar2.g.d, new c(hVar2, null), 1), uq1Var);
            kotlinx.coroutines.flow.e.o(new bs3(c0Var.f, new d(hVar2, null), 1), uq1Var);
            kotlinx.coroutines.flow.e.o(new bs3(f0Var2, new C0337e(hVar2, null), 1), uq1Var);
            iVar2.h("mraidbridge.notifyReadyEvent()");
            h hVar3 = this.b;
            if (n0Var instanceof m0) {
                MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                hVar3.getClass();
                MolocoLogger.info$default(molocoLogger, "MraidBaseAd", "Mraid Html data successfully loaded", null, false, 12, null);
            } else {
                if (!z2) {
                    l2c.g();
                    return null;
                }
                MolocoLogger molocoLogger2 = MolocoLogger.INSTANCE;
                hVar3.getClass();
                MolocoLogger.error$default(molocoLogger2, "MraidBaseAd", "Mraid Html data load failed.", null, false, 12, null);
            }
            hVar3.getClass();
            return n0Var;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidBaseAd$startListeningToErrors$1", f = "MraidBaseAd.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
    public final class b extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ h b;

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidBaseAd$startListeningToErrors$1$error$1", f = "MraidBaseAd.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0336b extends SuspendLambda implements Function2<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d, Continuation<? super Boolean>, Object> {
            public int a;
            public /* synthetic */ Object b;

            public C0336b(Continuation<? super C0336b> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d dVar, Continuation<? super Boolean> continuation) {
                return ((C0336b) create(dVar, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0336b c0336b = new C0336b(continuation);
                c0336b.b = obj;
                return c0336b;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                m55.getCOROUTINE_SUSPENDED();
                if (this.a == 0) {
                    kotlin.b.b(obj);
                    return Boxing.boxBoolean(((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d) this.b) != null);
                }
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(h hVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.b = hVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                cv9 cv9Var = this.b.g.g;
                C0336b c0336b = new C0336b(null);
                this.a = 1;
                obj = kotlinx.coroutines.flow.e.k(cv9Var, c0336b, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d dVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d) obj;
            if (dVar != null) {
                h hVar = this.b;
                int i3 = g.a[hVar.b.ordinal()];
                if (i3 == 1) {
                    hVar.e.invoke(com.facebook.appevents.m.n(dVar));
                } else {
                    if (i3 != 2) {
                        l2c.g();
                        return null;
                    }
                    hVar.e.invoke(com.facebook.appevents.m.a(dVar));
                }
            }
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidBaseAd$startListeningToMraidJsCommands$1", f = "MraidBaseAd.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class c extends SuspendLambda implements Function2<x, Continuation<? super Unit>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ h c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(h hVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.c = hVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(x xVar, Continuation<? super Unit> continuation) {
            return ((c) create(xVar, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.c, continuation);
            cVar.b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            x xVar = (x) this.b;
            if (Intrinsics.b(xVar, o.b)) {
                h hVar = this.c;
                if (((Boolean) hVar.j.f.getValue()).booleanValue()) {
                    hVar.g();
                } else {
                    hVar.g.h("mraidbridge.notifyErrorEvent(" + JSONObject.quote("close") + ", " + JSONObject.quote("Can't close ad when mraid container is not visible to the user") + ')');
                }
            } else if (xVar instanceof u) {
                h hVar2 = this.c;
                u uVar = (u) xVar;
                if (((Boolean) hVar2.j.f.getValue()).booleanValue()) {
                    Function1 function1 = hVar2.d;
                    String string = uVar.b.toString();
                    string.getClass();
                    function1.invoke(string);
                } else {
                    hVar2.g.f(uVar, "Can't open links when mraid container is not visible to the user");
                }
            } else if (!(xVar instanceof w)) {
                boolean z = xVar instanceof s;
                h hVar3 = this.c;
                if (z) {
                    s sVar = (s) xVar;
                    i iVar = hVar3.g;
                    if (hVar3.f) {
                        iVar.f(sVar, "expand() is force blocked for the current ad");
                    } else if (!((Boolean) hVar3.j.f.getValue()).booleanValue()) {
                        iVar.f(sVar, "Can't expand() when mraid container is not visible to the user");
                    } else if (hVar3.f1741i != t.Default) {
                        iVar.f(sVar, "In order to expand() mraid ad, container must be in Default view state");
                    } else if (hVar3.b == r.Interstitial) {
                        iVar.f(sVar, "expand() is not supported for interstitials");
                    } else if (sVar.b != null) {
                        iVar.f(sVar, "Two-part expand is not supported yet");
                    } else {
                        hVar3.a();
                        hVar3.f(t.Expanded);
                    }
                } else {
                    hVar3.g.f(xVar, "unsupported command: ".concat(xVar.a));
                }
            }
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidBaseAd$startListeningToVisualMetricsChanges$1", f = "MraidBaseAd.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class d extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
        public int a;
        public /* synthetic */ boolean b;
        public final /* synthetic */ h c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(h hVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.c = hVar;
        }

        public final Object a(boolean z, Continuation<? super Unit> continuation) {
            return ((d) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.c, continuation);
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
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            boolean z = this.b;
            this.c.g.h("mraidbridge.setIsViewable(" + z + ')');
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidBaseAd$startListeningToVisualMetricsChanges$2", f = "MraidBaseAd.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class C0337e extends SuspendLambda implements Function2<b0, Continuation<? super Unit>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ h c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0337e(h hVar, Continuation<? super C0337e> continuation) {
            super(2, continuation);
            this.c = hVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(b0 b0Var, Continuation<? super Unit> continuation) {
            return ((C0337e) create(b0Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0337e c0337e = new C0337e(this.c, continuation);
            c0337e.b = obj;
            return c0337e;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            this.c.g.d(((b0) this.b).a);
            return Unit.a;
        }
    }
}
