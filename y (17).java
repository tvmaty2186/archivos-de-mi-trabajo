package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.content.Context;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.ortb.model.c1;
import com.moloco.sdk.internal.ortb.model.i1;
import com.moloco.sdk.internal.ortb.model.k1;
import com.moloco.sdk.internal.scheduling.d$a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g;
import defpackage.abc;
import defpackage.bs3;
import defpackage.cv9;
import defpackage.gn8;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.m55;
import defpackage.mc2;
import defpackage.nc2;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.uq1;
import defpackage.vr9;
import defpackage.ws1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class y implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h {
    public final kotlinx.coroutines.flow.f0 a;
    public final gn8 b;
    public final /* synthetic */ b c;
    public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.core.services.i d;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.MraidAdLoad$load$1", f = "MraidAdLoad.kt", i = {0}, l = {60, 80}, m = "invokeSuspend", n = {"decDeferred"}, s = {"L$0"})
    public final class a extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public Object a;
        public int b;
        public /* synthetic */ Object c;
        public final /* synthetic */ t0 d;
        public final /* synthetic */ g e;
        public final /* synthetic */ long f;

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.y$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.MraidAdLoad$load$1$decDeferred$1", f = "MraidAdLoad.kt", i = {}, l = {48}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0368a extends SuspendLambda implements Function2<ws1, Continuation<? super h0>, Object> {
            public int a;
            public final /* synthetic */ long b;
            public final /* synthetic */ h0 c;
            public final /* synthetic */ t0 d;

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.y$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.MraidAdLoad$load$1$decDeferred$1$1", f = "MraidAdLoad.kt", i = {}, l = {51}, m = "invokeSuspend", n = {}, s = {})
            public static final class C0369a extends SuspendLambda implements Function2<ws1, Continuation<? super h0>, Object> {
                public Object a;
                public int b;
                public final /* synthetic */ h0 c;
                public final /* synthetic */ t0 d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0369a(h0 h0Var, t0 t0Var, Continuation<? super C0369a> continuation) {
                    super(2, continuation);
                    this.c = h0Var;
                    this.d = t0Var;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(ws1 ws1Var, Continuation<? super h0> continuation) {
                    return ((C0369a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0369a(this.c, this.d, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) throws Throwable {
                    h0 h0Var;
                    com.moloco.sdk.internal.ortb.model.b0 b0Var;
                    Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                    int i2 = this.b;
                    String str = null;
                    if (i2 == 0) {
                        kotlin.b.b(obj);
                        h0 h0Var2 = this.c;
                        if (h0Var2 == null) {
                            return null;
                        }
                        t0 t0Var = this.d;
                        try {
                            l0 l0Var = t0Var.c;
                            com.moloco.sdk.internal.ortb.model.z zVar = t0Var.b;
                            if (zVar != null && (b0Var = zVar.d) != null) {
                                str = b0Var.b;
                            }
                            this.a = h0Var2;
                            this.b = 1;
                            Object objA = l0Var.a(h0Var2, str, this);
                            if (objA == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            obj = objA;
                            h0Var = h0Var2;
                        } catch (Exception unused) {
                            return h0Var2;
                        }
                    } else {
                        if (i2 != 1) {
                            j2b.h("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        h0Var = (h0) this.a;
                        try {
                            kotlin.b.b(obj);
                        } catch (Exception unused2) {
                            return h0Var;
                        }
                    }
                    return (h0) obj;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0368a(long j, h0 h0Var, t0 t0Var, Continuation<? super C0368a> continuation) {
                super(2, continuation);
                this.b = j;
                this.c = h0Var;
                this.d = t0Var;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(ws1 ws1Var, Continuation<? super h0> continuation) {
                return ((C0368a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0368a(this.b, this.c, this.d, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                int i2 = this.a;
                if (i2 == 0) {
                    kotlin.b.b(obj);
                    long j = this.b;
                    C0369a c0369a = new C0369a(this.c, this.d, null);
                    this.a = 1;
                    obj = c.l(j, c0369a, this);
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
                h0 h0Var = (h0) obj;
                return h0Var == null ? this.c : h0Var;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.MraidAdLoad$load$1$mraidLoadResultDeferred$1", f = "MraidAdLoad.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, s = {})
        public static final class b extends SuspendLambda implements Function2<ws1, Continuation<? super com.moloco.sdk.internal.n0>, Object> {
            public int a;
            public final /* synthetic */ long b;
            public final /* synthetic */ t0 c;

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.y$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.MraidAdLoad$load$1$mraidLoadResultDeferred$1$1", f = "MraidAdLoad.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
            public static final class C0370a extends SuspendLambda implements Function2<ws1, Continuation<? super com.moloco.sdk.internal.n0>, Object> {
                public int a;
                public final /* synthetic */ t0 b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0370a(t0 t0Var, Continuation<? super C0370a> continuation) {
                    super(2, continuation);
                    this.b = t0Var;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(ws1 ws1Var, Continuation<? super com.moloco.sdk.internal.n0> continuation) {
                    return ((C0370a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0370a(this.b, continuation);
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
                    Function1 function1 = this.b.d;
                    this.a = 1;
                    Object objInvoke = function1.invoke(this);
                    return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(long j, t0 t0Var, Continuation<? super b> continuation) {
                super(2, continuation);
                this.b = j;
                this.c = t0Var;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(ws1 ws1Var, Continuation<? super com.moloco.sdk.internal.n0> continuation) {
                return ((b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.b, this.c, continuation);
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
                long j = this.b;
                C0370a c0370a = new C0370a(this.c, null);
                this.a = 1;
                Object objL = c.l(j, c0370a, this);
                return objL == coroutine_suspended ? coroutine_suspended : objL;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(t0 t0Var, g gVar, long j, Continuation<? super a> continuation) {
            super(2, continuation);
            this.d = t0Var;
            this.e = gVar;
            this.f = j;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.d, this.e, this.f, continuation);
            aVar.c = obj;
            return aVar;
        }

        /* JADX WARN: Code duplicated, block: B:52:0x00e5  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v16 */
        /* JADX WARN: Type inference failed for: r1v17 */
        /* JADX WARN: Type inference failed for: r1v7, types: [mc2] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            com.moloco.sdk.internal.ortb.model.b0 b0Var;
            com.moloco.sdk.internal.ortb.model.d dVar;
            com.moloco.sdk.internal.ortb.model.o0 o0Var;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.f fVar;
            t0 t0Var;
            g gVar;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            ?? r1 = this.b;
            try {
                if (r1 == 0) {
                    kotlin.b.b(obj);
                    ws1 ws1Var = (ws1) this.c;
                    t0 t0Var2 = this.d;
                    if (t0Var2.g instanceof com.moloco.sdk.internal.m0) {
                        g gVar2 = this.e;
                        if (gVar2 != null) {
                            gVar2.a();
                        }
                        return Unit.a;
                    }
                    nc2 nc2VarG = ki1.g(ws1Var, null, null, new b(this.f, t0Var2, null), 3);
                    com.moloco.sdk.internal.ortb.model.z zVar = this.d.b;
                    nc2 nc2VarG2 = ki1.g(ws1Var, null, null, new C0368a(this.f, (zVar == null || (b0Var = zVar.d) == null || (dVar = b0Var.a) == null || (o0Var = dVar.f1635i) == null) ? null : com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a.a(o0Var), this.d, null), 3);
                    this.c = nc2VarG2;
                    this.b = 1;
                    obj = nc2VarG.m(this);
                    r1 = nc2VarG2;
                    if (obj == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (r1 == 1) {
                    mc2 mc2Var = (mc2) this.c;
                    kotlin.b.b(obj);
                    r1 = mc2Var;
                } else {
                    if (r1 != 2) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.f) this.a;
                    t0Var = (t0) this.c;
                    kotlin.b.b(obj);
                }
                fVar.getClass();
                com.moloco.sdk.internal.m0 m0Var = new com.moloco.sdk.internal.m0(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.f((h0) obj));
                t0Var.getClass();
                t0Var.g = m0Var;
                this.d.e.j(Boxing.boxBoolean(true));
                gVar = this.e;
                if (gVar != null) {
                    gVar.a();
                }
                return Unit.a;
                com.moloco.sdk.internal.n0 n0Var = (com.moloco.sdk.internal.n0) obj;
                if (n0Var == null) {
                    g gVar3 = this.e;
                    if (gVar3 != null) {
                        gVar3.d(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a.MRAID_AD_LOAD_INTERNAL_TIMEOUT_ERROR);
                    }
                } else {
                    if (!(n0Var instanceof com.moloco.sdk.internal.l0)) {
                        if (!(n0Var instanceof com.moloco.sdk.internal.m0)) {
                            l2c.g();
                            return null;
                        }
                        t0 t0Var3 = this.d;
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.f fVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.f) ((com.moloco.sdk.internal.m0) n0Var).a;
                        this.c = t0Var3;
                        this.a = fVar2;
                        this.b = 2;
                        Object objM = r1.m(this);
                        if (objM != coroutine_suspended) {
                            fVar = fVar2;
                            obj = objM;
                            t0Var = t0Var3;
                            fVar.getClass();
                            com.moloco.sdk.internal.m0 m0Var2 = new com.moloco.sdk.internal.m0(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.f((h0) obj));
                            t0Var.getClass();
                            t0Var.g = m0Var2;
                            this.d.e.j(Boxing.boxBoolean(true));
                            gVar = this.e;
                            if (gVar != null) {
                                gVar.a();
                            }
                        }
                        return coroutine_suspended;
                    }
                    g gVar4 = this.e;
                    if (gVar4 != null) {
                        gVar4.a((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c) ((com.moloco.sdk.internal.l0) n0Var).a);
                    }
                    ((kotlinx.coroutines.d) r1).h(null);
                }
                return Unit.a;
            } catch (TimeoutCancellationException unused) {
                ((kotlinx.coroutines.d) r1).h(null);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a aVar = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a.MRAID_FULLSCREEN_AD_LOAD_INTERNAL_TIMEOUT_ERROR;
                t0 t0Var4 = this.d;
                com.moloco.sdk.internal.l0 l0Var = new com.moloco.sdk.internal.l0(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d.MRAID_WEBVIEW_INTERNAL_TIMEOUT_ERROR);
                t0Var4.getClass();
                t0Var4.g = l0Var;
                g gVar5 = this.e;
                if (gVar5 != null) {
                    gVar5.d(aVar);
                }
                return Unit.a;
            }
        }
    }

    public y(b bVar, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.i iVar) {
        this.c = bVar;
        this.d = iVar;
        kotlinx.coroutines.flow.f0 f0VarD = abc.d(Boolean.FALSE);
        this.a = f0VarD;
        this.b = new gn8(f0VarD);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0072  */
    /* JADX WARN: Code duplicated, block: B:25:0x0084  */
    /* JADX WARN: Code duplicated, block: B:26:0x009b  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:45:0x0114  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public static final Object b(y yVar, ContinuationImpl continuationImpl) throws Throwable {
        b$a$c b_a_c;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j creativeType;
        i1 i1Var;
        com.moloco.sdk.internal.ortb.model.x xVar;
        boolean zB;
        boolean z;
        k1 k1Var;
        C c;
        c1 c1Var;
        b bVar;
        uq1 uq1Var;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C bannerImpl;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C bannerImpl2;
        cv9 cv9VarL;
        cv9 cv9VarIsLoaded;
        y yVar2 = yVar;
        b bVar2 = yVar2.c;
        if (continuationImpl instanceof b$a$c) {
            b_a_c = (b$a$c) continuationImpl;
            int i2 = b_a_c.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                b_a_c.d = i2 - Integer.MIN_VALUE;
            } else {
                b_a_c = new b$a$c(yVar2, continuationImpl);
            }
        } else {
            b_a_c = new b$a$c(yVar2, continuationImpl);
        }
        Object objS = b_a_c.b;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = b_a_c.d;
        if (i3 == 0) {
            kotlin.b.b(objS);
            MolocoLogger.debug$default(MolocoLogger.INSTANCE, bVar2.q, "Preparing banner", false, 4, null);
            creativeType = bVar2.getCreativeType();
            if (creativeType == null) {
                pa2 pa2Var = ow2.a;
                b$a$f b_a_f = new b$a$f(bVar2, null);
                b_a_c.a = yVar2;
                b_a_c.d = 1;
                objS = ki1.S(pa2Var, b_a_f, b_a_c);
                if (objS == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            switch (w.a[creativeType.ordinal()]) {
                case 1:
                    b bVar3 = yVar2.c;
                    com.moloco.sdk.internal.d dVar = (com.moloco.sdk.internal.d) bVar3.m;
                    dVar.getClass();
                    ki1.C(com.moloco.sdk.internal.scheduling.b.a, null, null, new d$a(new vr9(25, bVar3, dVar), null), 3);
                    Context context = bVar3.f1710h;
                    com.moloco.sdk.xenoss.sdkdevkit.android.core.services.i iVar = yVar2.d;
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.u uVar = bVar3.j.a;
                    o0 o0Var = bVar3.k;
                    uq1 uq1Var2 = bVar3.n;
                    bVar3.t = new O(context, iVar, uVar, o0Var, uq1Var2, new n(bVar3.f1711i, uq1Var2, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.p.b(context), com.moloco.sdk.service_locator.a.a(), true, null));
                    break;
                case 2:
                    b bVar4 = yVar2.c;
                    b bVar5 = yVar2.c;
                    bVar4.u = new z(bVar5.f1710h, bVar5.f1711i.a, bVar5.k, bVar5.l, bVar5.n);
                    break;
                case 3:
                    b bVar6 = yVar2.c;
                    com.moloco.sdk.internal.ortb.model.z zVar = bVar6.f1711i;
                    Context context2 = bVar6.f1710h;
                    com.moloco.sdk.internal.services.w wVar = bVar6.o;
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.p pVar = bVar6.p;
                    i1Var = zVar.d.e;
                    if (i1Var != null) {
                        xVar = i1Var.a;
                    } else {
                        xVar = null;
                    }
                    zB = false;
                    if (xVar != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.a aVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.a(context2, wVar, pVar, z, 34);
                    Context context3 = bVar6.f1710h;
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v vVar = bVar6.l;
                    String str = zVar.a;
                    uq1 uq1Var3 = bVar6.n;
                    f fVar = C.a;
                    k1Var = zVar.d.c;
                    if (k1Var != null && (c1Var = k1Var.b) != null) {
                        zB = Intrinsics.b(c1Var.e, Boolean.TRUE);
                    }
                    fVar.getClass();
                    if (zB) {
                        c = C.ENFORCE;
                    } else {
                        c = C.MEASURE;
                    }
                    bVar6.v = new G(context3, vVar, aVar, new i(str, uq1Var3, aVar, c, 16), bVar6.n);
                    break;
                case 4:
                case 5:
                case 6:
                    MolocoLogger.error$default(MolocoLogger.INSTANCE, yVar2.c.q, "Template creative types should not be used with AggregatedBanner. Use TemplateBannerView instead.", null, false, 12, null);
                    break;
                case 7:
                    MolocoLogger.error$default(MolocoLogger.INSTANCE, yVar2.c.q, "Unknown creative type for timeout error", null, false, 12, null);
                    break;
                default:
                    l2c.g();
                    return null;
            }
            bVar = yVar2.c;
            uq1Var = bVar.n;
            bannerImpl = bVar.getBannerImpl();
            if (bannerImpl != null && (cv9VarIsLoaded = bannerImpl.isLoaded()) != null) {
                kotlinx.coroutines.flow.e.o(new bs3(cv9VarIsLoaded, new b$a$d(yVar2, null), 1), uq1Var);
            }
            bannerImpl2 = bVar.getBannerImpl();
            if (bannerImpl2 != null && (cv9VarL = bannerImpl2.l()) != null) {
                kotlinx.coroutines.flow.e.o(new bs3(cv9VarL, new b$a$e(bVar, null), 1), uq1Var);
            }
            bVar.setAdShowListener(bVar.getAdShowListener());
            return Unit.a;
        }
        if (i3 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yVar2 = (y) b_a_c.a;
        kotlin.b.b(objS);
        creativeType = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j) objS;
        switch (w.a[creativeType.ordinal()]) {
            case 1:
                b bVar7 = yVar2.c;
                com.moloco.sdk.internal.d dVar2 = (com.moloco.sdk.internal.d) bVar7.m;
                dVar2.getClass();
                ki1.C(com.moloco.sdk.internal.scheduling.b.a, null, null, new d$a(new vr9(25, bVar7, dVar2), null), 3);
                Context context4 = bVar7.f1710h;
                com.moloco.sdk.xenoss.sdkdevkit.android.core.services.i iVar2 = yVar2.d;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.u uVar2 = bVar7.j.a;
                o0 o0Var2 = bVar7.k;
                uq1 uq1Var4 = bVar7.n;
                bVar7.t = new O(context4, iVar2, uVar2, o0Var2, uq1Var4, new n(bVar7.f1711i, uq1Var4, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.p.b(context4), com.moloco.sdk.service_locator.a.a(), true, null));
                break;
            case 2:
                b bVar8 = yVar2.c;
                b bVar9 = yVar2.c;
                bVar8.u = new z(bVar9.f1710h, bVar9.f1711i.a, bVar9.k, bVar9.l, bVar9.n);
                break;
            case 3:
                b bVar10 = yVar2.c;
                com.moloco.sdk.internal.ortb.model.z zVar2 = bVar10.f1711i;
                Context context5 = bVar10.f1710h;
                com.moloco.sdk.internal.services.w wVar2 = bVar10.o;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.p pVar2 = bVar10.p;
                i1Var = zVar2.d.e;
                if (i1Var != null) {
                    xVar = i1Var.a;
                } else {
                    xVar = null;
                }
                zB = false;
                if (xVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.a aVar2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.a(context5, wVar2, pVar2, z, 34);
                Context context6 = bVar10.f1710h;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v vVar2 = bVar10.l;
                String str2 = zVar2.a;
                uq1 uq1Var5 = bVar10.n;
                f fVar2 = C.a;
                k1Var = zVar2.d.c;
                if (k1Var != null) {
                    zB = Intrinsics.b(c1Var.e, Boolean.TRUE);
                }
                fVar2.getClass();
                if (zB) {
                    c = C.ENFORCE;
                } else {
                    c = C.MEASURE;
                }
                bVar10.v = new G(context6, vVar2, aVar2, new i(str2, uq1Var5, aVar2, c, 16), bVar10.n);
                break;
            case 4:
            case 5:
            case 6:
                MolocoLogger.error$default(MolocoLogger.INSTANCE, yVar2.c.q, "Template creative types should not be used with AggregatedBanner. Use TemplateBannerView instead.", null, false, 12, null);
                break;
            case 7:
                MolocoLogger.error$default(MolocoLogger.INSTANCE, yVar2.c.q, "Unknown creative type for timeout error", null, false, 12, null);
                break;
            default:
                l2c.g();
                return null;
        }
        bVar = yVar2.c;
        uq1Var = bVar.n;
        bannerImpl = bVar.getBannerImpl();
        if (bannerImpl != null) {
            kotlinx.coroutines.flow.e.o(new bs3(cv9VarIsLoaded, new b$a$d(yVar2, null), 1), uq1Var);
        }
        bannerImpl2 = bVar.getBannerImpl();
        if (bannerImpl2 != null) {
            kotlinx.coroutines.flow.e.o(new bs3(cv9VarL, new b$a$e(bVar, null), 1), uq1Var);
        }
        bVar.setAdShowListener(bVar.getAdShowListener());
        return Unit.a;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h
    public final void a(long j, g gVar) {
        b bVar = this.c;
        ki1.C(bVar.n, null, null, new b$a$b(this, bVar, j, gVar, null), 3);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h
    public final cv9 isLoaded() {
        return this.b;
    }
}
