package com.moloco.sdk.internal.ilrd;

import com.moloco.sdk.internal.MolocoLogger;
import defpackage.d33;
import defpackage.dv9;
import defpackage.hq0;
import defpackage.ij6;
import defpackage.j18;
import defpackage.j2b;
import defpackage.jl1;
import defpackage.ki1;
import defpackage.kl1;
import defpackage.l8c;
import defpackage.m55;
import defpackage.uy9;
import defpackage.v06;
import defpackage.w64;
import defpackage.ws1;
import java.text.SimpleDateFormat;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class d implements w64 {
    public static final d a;
    public static final j18 b;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.ilrd.IlrdScheduler$schedule$2", f = "IlrdScheduler.kt", i = {}, l = {56}, m = "invokeSuspend", n = {}, s = {})
    public final class b extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ l b;
        public final /* synthetic */ long c;
        public final /* synthetic */ Function1<Continuation<? super Unit>, Object> d;

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @DebugMetadata(c = "com.moloco.sdk.internal.ilrd.IlrdScheduler$schedule$2$1", f = "IlrdScheduler.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
            public int a;
            public final /* synthetic */ l b;
            public final /* synthetic */ Function1<Continuation<? super Unit>, Object> c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(l lVar, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.b = lVar;
                this.c = function1;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
                return ((a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.b, this.c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                int i2 = this.a;
                if (i2 == 0) {
                    kotlin.b.b(obj);
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdScheduler", dv9.l(new StringBuilder("Task "), this.b.c, " invoked"), null, false, 12, null);
                    Function1<Continuation<? super Unit>, Object> function1 = this.c;
                    this.a = 1;
                    if (function1.invoke(this) == coroutine_suspended) {
                        return coroutine_suspended;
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
        /* JADX WARN: Multi-variable type inference failed */
        public b(l lVar, long j, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.b = lVar;
            this.c = j;
            this.d = function1;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.b, this.c, this.d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String strValueOf;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                this.b.b.getClass();
                long jF = d33.f(this.c) + System.currentTimeMillis();
                SimpleDateFormat simpleDateFormat = this.b.e;
                if (simpleDateFormat == null || (strValueOf = simpleDateFormat.format(Boxing.boxLong(jF))) == null) {
                    strValueOf = String.valueOf(jF);
                }
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdScheduler", ij6.q(new StringBuilder("Task "), this.b.c, " scheduled at ", strValueOf), null, false, 12, null);
                long j = this.c;
                this.a = 1;
                if (l8c.f(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            l lVar = this.b;
            ki1.C(lVar.a, null, null, new a(lVar, this.d, null), 3);
            return Unit.a;
        }
    }

    static {
        d dVar = new d();
        a = dVar;
        j18 j18Var = new j18("com.moloco.sdk.internal.ilrd.IlrdActiveSession.SessionData", dVar, 4);
        j18Var.j("sessionId", false);
        j18Var.j("impressionCounts", false);
        j18Var.j("isExpired", false);
        j18Var.j("sessionStartTs", false);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{uy9.a, com.moloco.sdk.internal.ilrd.b.a, hq0.a, v06.a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        int i2 = 0;
        boolean zY = false;
        String strJ = null;
        c cVar = null;
        long jF = 0;
        boolean z = true;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            if (iT == -1) {
                z = false;
            } else if (iT == 0) {
                strJ = jl1VarB.j(j18Var, 0);
                i2 |= 1;
            } else if (iT == 1) {
                cVar = (c) jl1VarB.D(j18Var, 1, com.moloco.sdk.internal.ilrd.b.a, cVar);
                i2 |= 2;
            } else if (iT == 2) {
                zY = jl1VarB.y(j18Var, 2);
                i2 |= 4;
            } else {
                if (iT != 3) {
                    j2b.d(iT);
                    return null;
                }
                jF = jl1VarB.f(j18Var, 3);
                i2 |= 8;
            }
        }
        jl1VarB.c(j18Var);
        return new e(i2, strJ, cVar, zY, jF);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        e eVar = (e) obj;
        eVar.getClass();
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        kl1VarB.o(j18Var, 0, eVar.a);
        kl1VarB.e(j18Var, 1, com.moloco.sdk.internal.ilrd.b.a, eVar.b);
        kl1VarB.n(j18Var, 2, eVar.c);
        kl1VarB.s(j18Var, 3, eVar.d);
        kl1VarB.c(j18Var);
    }
}
