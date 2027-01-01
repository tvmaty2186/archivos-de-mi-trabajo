package com.moloco.sdk.internal.services.bidtoken;

import com.facebook.react.bridge.BaseJavaModule;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.a0;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.internal.m0;
import com.moloco.sdk.internal.n0;
import com.moloco.sdk.internal.services.bidtoken.c.a;
import com.tapjoy.TJAdUnitConstants;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.rv;
import defpackage.u82;
import defpackage.uq1;
import defpackage.yt9;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class r {
    public final c a;
    public final uq1 b;
    public final q c;
    public boolean d = true;
    public final kotlinx.coroutines.sync.a e = rv.a();
    public yt9 f;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.services.bidtoken.ClientBidTokenServiceImpl", f = "ClientBidTokenService.kt", i = {0, 0, 0, 0, 0}, l = {191}, m = "bidToken-BWLJW6A", n = {"this", "metricsRecorder", "publicKey", "bidTokenConfig", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    public final class a extends ContinuationImpl {
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public Object e;
        public /* synthetic */ Object f;
        public final /* synthetic */ o g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f1694h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(o oVar, Continuation<? super a> continuation) {
            super(continuation);
            this.g = oVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f = obj;
            this.f1694h |= Integer.MIN_VALUE;
            Object objA = this.g.a(null, null, null, this);
            return objA == m55.getCOROUTINE_SUSPENDED() ? objA : Result.m805boximpl(objA);
        }
    }

    public r(c cVar, uq1 uq1Var, q qVar) {
        this.a = cVar;
        this.b = uq1Var;
        this.c = qVar;
    }

    public static final void c(r rVar, String str) {
        rVar.getClass();
        MolocoLogger.debugBuildLog$default(MolocoLogger.INSTANCE, "ServerBidTokenServiceImpl", "[Thread: " + Thread.currentThread().getName() + "] " + str, false, 4, null);
    }

    public static void d(String str) {
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "ServerBidTokenServiceImpl", "[Thread: " + Thread.currentThread().getName() + "][sbt] " + str, null, false, 12, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object a(com.moloco.sdk.acm.recorder.b bVar, j jVar, boolean z, boolean z2, ContinuationImpl continuationImpl) throws Throwable {
        z$b z_b;
        j jVar2;
        boolean z3;
        r rVar;
        boolean z4;
        com.moloco.sdk.acm.i iVar;
        com.moloco.sdk.acm.recorder.b bVar2;
        n0 n0Var;
        r rVar2;
        if (continuationImpl instanceof z$b) {
            z_b = (z$b) continuationImpl;
            int i2 = z_b.f1696i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                z_b.f1696i = i2 - Integer.MIN_VALUE;
            } else {
                z_b = new z$b(this, continuationImpl);
            }
        } else {
            z_b = new z$b(this, continuationImpl);
        }
        Object obj = z_b.g;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = z_b.f1696i;
        if (i3 != 0) {
            if (i3 == 1) {
                z4 = z_b.f;
                boolean z5 = z_b.e;
                iVar = (com.moloco.sdk.acm.i) z_b.d;
                j jVar3 = (j) z_b.c;
                com.moloco.sdk.acm.recorder.b bVar3 = (com.moloco.sdk.acm.recorder.b) z_b.b;
                rVar = (r) z_b.a;
                kotlin.b.b(obj);
                z3 = z5;
                jVar2 = jVar3;
                bVar2 = bVar3;
            } else {
                if (i3 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n0Var = (n0) z_b.b;
                rVar2 = (r) z_b.a;
                kotlin.b.b(obj);
            }
            j jVar4 = (j) ((m0) n0Var).a;
            rVar2.d = false;
            return jVar4;
        }
        kotlin.b.b(obj);
        com.moloco.sdk.acm.recorder.c cVar = (com.moloco.sdk.acm.recorder.c) bVar;
        com.moloco.sdk.acm.i iVarC = cVar.c(com.moloco.sdk.internal.client_metrics_data.e.ServerBidTokenFetch.c());
        d("[Thread: " + Thread.currentThread().getName() + "] fetchServerBidToken");
        z_b.a = this;
        z_b.b = cVar;
        jVar2 = jVar;
        z_b.c = jVar2;
        z_b.d = iVarC;
        z3 = z;
        z_b.e = z3;
        z_b.f = z2;
        z_b.f1696i = 1;
        pa2 pa2Var = ow2.a;
        Object objS = ki1.S(u82.b, this.a.new a(cVar, null), z_b);
        if (objS != coroutine_suspended) {
            rVar = this;
            z4 = z2;
            iVar = iVarC;
            obj = objS;
            bVar2 = cVar;
        }
        return coroutine_suspended;
        n0 n0Var2 = (n0) obj;
        if (n0Var2 instanceof l0) {
            com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.ServerBidTokenFetch.c());
            com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.Result;
            dVar.a(dVar2.c(), "failure");
            com.moloco.sdk.internal.client_metrics_data.d dVar3 = com.moloco.sdk.internal.client_metrics_data.d.Reason;
            String strC = dVar3.c();
            a0 a0Var = (a0) ((l0) n0Var2).a;
            dVar.a(strC, String.valueOf(a0Var.b));
            dVar.a("initial_fetch", String.valueOf(rVar.d));
            dVar.a("was_expiring", String.valueOf(z4));
            dVar.a(BaseJavaModule.METHOD_TYPE_ASYNC, String.valueOf(z3));
            com.moloco.sdk.acm.recorder.c cVar2 = (com.moloco.sdk.acm.recorder.c) bVar2;
            cVar2.a(dVar);
            iVar.a(dVar2.c(), "failure");
            iVar.a(dVar3.c(), String.valueOf(a0Var.b));
            iVar.a("initial_fetch", String.valueOf(rVar.d));
            iVar.a("was_expiring", String.valueOf(z4));
            iVar.a(BaseJavaModule.METHOD_TYPE_ASYNC, String.valueOf(z3));
            cVar2.b(iVar);
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "ServerBidTokenServiceImpl", "bidtoken request failed: " + a0Var.b + ", details: " + a0Var.a, null, false, 12, null);
            return jVar2;
        }
        if (!(n0Var2 instanceof m0)) {
            l2c.g();
            return null;
        }
        com.moloco.sdk.acm.d dVar4 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.ServerBidTokenFetch.c());
        com.moloco.sdk.internal.client_metrics_data.d dVar5 = com.moloco.sdk.internal.client_metrics_data.d.Result;
        dVar4.a(dVar5.c(), "success");
        dVar4.a("initial_fetch", String.valueOf(rVar.d));
        dVar4.a("was_expiring", String.valueOf(z4));
        dVar4.a(BaseJavaModule.METHOD_TYPE_ASYNC, String.valueOf(z3));
        com.moloco.sdk.acm.recorder.c cVar3 = (com.moloco.sdk.acm.recorder.c) bVar2;
        cVar3.a(dVar4);
        iVar.a(dVar5.c(), "success");
        iVar.a("initial_fetch", String.valueOf(rVar.d));
        iVar.a("was_expiring", String.valueOf(z4));
        iVar.a(BaseJavaModule.METHOD_TYPE_ASYNC, String.valueOf(z3));
        cVar3.b(iVar);
        com.moloco.sdk.acm.d dVar6 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.ServerBidTokenCached.c());
        dVar6.a(dVar5.c(), TJAdUnitConstants.String.FALSE);
        dVar6.a("initial_fetch", String.valueOf(rVar.d));
        dVar6.a(BaseJavaModule.METHOD_TYPE_ASYNC, String.valueOf(z3));
        cVar3.a(dVar6);
        d("[Thread: " + Thread.currentThread().getName() + "] bidtoken request success");
        kotlinx.coroutines.sync.a aVar = rVar.e;
        z$c z_c = new z$c(rVar, n0Var2, null);
        z_b.a = rVar;
        z_b.b = n0Var2;
        z_b.c = null;
        z_b.d = null;
        z_b.f1696i = 2;
        if (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a.i(aVar, z_c, z_b) != coroutine_suspended) {
            n0Var = n0Var2;
            rVar2 = rVar;
            j jVar5 = (j) ((m0) n0Var).a;
            rVar2.d = false;
            return jVar5;
        }
        return coroutine_suspended;
    }

    public final Object b(com.moloco.sdk.acm.recorder.c cVar, m.a aVar) {
        d("[Thread: " + Thread.currentThread().getName() + "] Fetching bidToken(), acquiring lock");
        return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a.i(this.e, new z$a(this, cVar, null), aVar);
    }
}
