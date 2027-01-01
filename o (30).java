package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render;

import android.content.Context;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.o0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.i0;
import defpackage.j2b;
import defpackage.js1;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class o extends p {
    public final long a;

    public o(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o) && this.a == ((o) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return js1.j(new StringBuilder("Preparing(totalDurationMillis="), this.a, ')');
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.VastPrivacyIconImpl$1", f = "VastPrivacyIcon.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {})
    public final class a extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ w b;
        public final /* synthetic */ Context c;
        public final /* synthetic */ Integer d;
        public final /* synthetic */ Integer e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(w wVar, Context context, Integer num, Integer num2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.b = wVar;
            this.c = context;
            this.d = num;
            this.e = num2;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.b, this.c, this.d, this.e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            t tVar = null;
            try {
                if (i2 == 0) {
                    kotlin.b.b(obj);
                    w wVar = this.b;
                    i0 i0Var = wVar.a;
                    if (i0Var != null) {
                        Context context = this.c;
                        com.moloco.sdk.xenoss.sdkdevkit.android.core.services.i iVar = wVar.c;
                        o0 o0Var = wVar.d;
                        Integer num = this.d;
                        int iIntValue = num != null ? num.intValue() : 0;
                        Integer num2 = this.e;
                        int iIntValue2 = num2 != null ? num2.intValue() : 0;
                        com.moloco.sdk.service_locator.i iVar2 = new com.moloco.sdk.service_locator.i(22);
                        com.moloco.sdk.acm.http.b bVar = new com.moloco.sdk.acm.http.b(21);
                        this.a = 1;
                        objF = com.moloco.sdk.internal.publisher.w.f(i0Var, context, iVar, o0Var, iIntValue, iIntValue2, iVar2, bVar, false, null, this);
                        if (objF == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    this.b.g.j(tVar);
                    return Unit.a;
                }
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
                objF = obj;
                tVar = (t) objF;
                this.b.g.j(tVar);
            } catch (Exception unused) {
                if (tVar != null) {
                    tVar.destroy();
                }
                this.b.destroy();
            }
            return Unit.a;
        }

        public static final Unit a() {
            return Unit.a;
        }

        public static final Unit a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c cVar) {
            return Unit.a;
        }
    }
}
