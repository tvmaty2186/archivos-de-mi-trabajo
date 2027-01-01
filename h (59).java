package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.a0;
import defpackage.abc;
import defpackage.apa;
import defpackage.b46;
import defpackage.cv9;
import defpackage.dpa;
import defpackage.gn8;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.uq1;
import defpackage.ws1;
import defpackage.yt9;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class h implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.g {
    public final a0 a;
    public final uq1 b;
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.h c;
    public yt9 d;
    public int e;
    public final f0 f;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.LinearGoNextActionImpl$startTimer$1", f = "LinearGoNextAction.kt", i = {}, l = {126}, m = "invokeSuspend", n = {}, s = {})
    public final class a extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.LinearGoNextActionImpl$startTimer$1$1", f = "LinearGoNextAction.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0367a extends SuspendLambda implements Function2<dpa, Continuation<? super Unit>, Object> {
            public int a;
            public /* synthetic */ int b;
            public final /* synthetic */ h c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0367a(h hVar, Continuation<? super C0367a> continuation) {
                super(2, continuation);
                this.c = hVar;
            }

            public final Object a(int i2, Continuation<? super Unit> continuation) {
                return ((C0367a) create(new dpa(i2), continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0367a c0367a = new C0367a(this.c, continuation);
                c0367a.b = ((dpa) obj).a;
                return c0367a;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a(((dpa) obj).a, (Continuation) obj2);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                m55.getCOROUTINE_SUSPENDED();
                if (this.a != 0) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
                int i2 = this.b;
                MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                this.c.getClass();
                StringBuilder sb = new StringBuilder("Updating countdown to ");
                apa apaVar = dpa.b;
                sb.append((Object) String.valueOf(((long) i2) & 4294967295L));
                MolocoLogger.info$default(molocoLogger, "LinearGoNextActionImpl", sb.toString(), null, false, 12, null);
                this.c.e = i2;
                StringBuilder sb2 = new StringBuilder("Propagating state: ");
                Object dVar = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.c.a;
                sb2.append(i2 == 0 ? dVar : new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.d(i2));
                MolocoLogger.info$default(molocoLogger, "LinearGoNextActionImpl", sb2.toString(), null, false, 12, null);
                f0 f0Var = this.c.f;
                if (i2 != 0) {
                    dVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.d(i2);
                }
                f0Var.getClass();
                f0Var.k(null, dVar);
                return Unit.a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            gn8 gn8Var;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                h hVar = h.this;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.h hVar2 = hVar.c;
                int i3 = hVar.e;
                if (hVar2 == null) {
                    hVar.c = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.h(i3, hVar.b);
                } else {
                    f0 f0Var = hVar2.b;
                    gn8 gn8VarA = d0.a(i3, hVar2.a, null);
                    f0Var.getClass();
                    f0Var.k(null, gn8VarA);
                }
                h hVar3 = h.this;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.h hVar4 = hVar3.c;
                if (hVar4 != null && (gn8Var = hVar4.c) != null) {
                    C0367a c0367a = new C0367a(hVar3, null);
                    this.a = 1;
                    if (kotlinx.coroutines.flow.e.f(gn8Var, c0367a, this) == coroutine_suspended) {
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

    public h(a0 a0Var) {
        this.a = a0Var;
        pa2 pa2Var = ow2.a;
        this.b = abc.b(b46.a);
        this.f = abc.d(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.e.a);
    }

    public final void a(long j) {
        yt9 yt9Var = this.d;
        if (yt9Var == null || yt9Var.isCancelled() || yt9Var.g0()) {
            apa apaVar = dpa.b;
            this.e = (int) j;
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "LinearGoNextActionImpl", ij6.l(j, "Start timer for duration: ", " seconds"), null, false, 12, null);
            this.d = ki1.C(this.b, null, null, new a(null), 3);
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.g
    public final cv9 l() {
        throw null;
    }
}
