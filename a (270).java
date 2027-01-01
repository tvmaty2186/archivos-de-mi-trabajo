package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.loader;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.internal.m0;
import com.moloco.sdk.internal.n0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.c;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.c.b;
import defpackage.abc;
import defpackage.b46;
import defpackage.cv9;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.uq1;
import defpackage.ws1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a implements h {
    public final String a;
    public final ws1 b;
    public final c c;
    public final f0 d;
    public final f0 e;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.loader.WebViewAdLoad$load$1", f = "WebviewAdLoad.kt", i = {}, l = {21}, m = "invokeSuspend", n = {}, s = {})
    public final class b extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ long c;
        public final /* synthetic */ g d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j, g gVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.c = j;
            this.d = gVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new b(this.c, this.d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                a aVar = a.this;
                c cVar = aVar.c;
                String str = aVar.a;
                long j = this.c;
                this.a = 1;
                cVar.getClass();
                pa2 pa2Var = ow2.a;
                obj = ki1.S(b46.a, cVar.new b(str, j, null), this);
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
            if (n0Var instanceof m0) {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "WebViewAdLoad", "WebViewAdLoad: load success", null, false, 12, null);
                a.this.d.j(Boxing.boxBoolean(true));
                g gVar = this.d;
                if (gVar != null) {
                    gVar.a();
                }
            } else {
                if (!(n0Var instanceof l0)) {
                    l2c.g();
                    return null;
                }
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "WebViewAdLoad", "WebViewAdLoad: load failure", null, false, 12, null);
                a.this.d.j(Boxing.boxBoolean(false));
                g gVar2 = this.d;
                if (gVar2 != null) {
                    gVar2.a((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c) ((l0) n0Var).a);
                }
            }
            return Unit.a;
        }
    }

    public a(String str, uq1 uq1Var, c cVar) {
        str.getClass();
        uq1Var.getClass();
        cVar.getClass();
        this.a = str;
        this.b = uq1Var;
        this.c = cVar;
        f0 f0VarD = abc.d(Boolean.FALSE);
        this.d = f0VarD;
        this.e = f0VarD;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h
    public final void a(long j, g gVar) {
        ki1.C(this.b, null, null, new b(j, gVar, null), 3);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h
    public final cv9 isLoaded() {
        return this.e;
    }
}
