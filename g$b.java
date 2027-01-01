package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsExtractor;
import defpackage.e88;
import defpackage.gr3;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ws1;
import defpackage.x39;
import defpackage.xh5;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.CountdownFlowKt$countdownSecondsStateFlow$1", f = "CountdownFlow.kt", i = {0, 0}, l = {83, 87, TsExtractor.TS_STREAM_TYPE_DVBSUBS}, m = "invokeSuspend", n = {"$this$channelFlow", "countdownJob"}, s = {"L$0", "L$1"})
public final class g$b extends SuspendLambda implements Function2<e88, Continuation<? super Unit>, Object> {
    public Object a;
    public int b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Ref$IntRef d;
    public final /* synthetic */ gr3 e;
    public final /* synthetic */ Ref$IntRef f;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.CountdownFlowKt$countdownSecondsStateFlow$1$startCountdown$1", f = "CountdownFlow.kt", i = {}, l = {65}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ Ref$IntRef b;
        public final /* synthetic */ Ref$ObjectRef<xh5> c;
        public final /* synthetic */ Ref$IntRef d;
        public final /* synthetic */ e88 e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ref$IntRef ref$IntRef, Ref$ObjectRef<xh5> ref$ObjectRef, Ref$IntRef ref$IntRef2, e88 e88Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.b = ref$IntRef;
            this.c = ref$ObjectRef;
            this.d = ref$IntRef2;
            this.e = e88Var;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.b, this.c, this.d, this.e, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object, kotlin.Unit] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            try {
                if (i2 == 0) {
                    kotlin.b.b(obj);
                    x39 x39Var = new x39(new g$a(this.b.element, null));
                    f0 f0Var = new f0(this.b, this.d, this.e);
                    this.a = 1;
                    if (x39Var.collect(f0Var, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                }
                this.c.element = null;
                this = Unit.a;
                return this;
            } catch (Throwable th) {
                this.c.element = null;
                throw th;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g$b(Ref$IntRef ref$IntRef, gr3 gr3Var, Ref$IntRef ref$IntRef2, Continuation<? super g$b> continuation) {
        super(2, continuation);
        this.d = ref$IntRef;
        this.e = gr3Var;
        this.f = ref$IntRef2;
    }

    /* JADX WARN: Type inference failed for: r7v2, types: [T, yt9] */
    public static final void b(Ref$IntRef ref$IntRef, Ref$ObjectRef<xh5> ref$ObjectRef, e88 e88Var, Ref$IntRef ref$IntRef2) {
        if (ref$IntRef.element == 0 || ref$ObjectRef.element != null) {
            return;
        }
        ref$ObjectRef.element = ki1.C(e88Var, null, null, new b(ref$IntRef, ref$ObjectRef, ref$IntRef2, e88Var, null), 3);
    }

    public static final void c(Ref$ObjectRef<xh5> ref$ObjectRef) {
        xh5 xh5Var = ref$ObjectRef.element;
        if (xh5Var != null) {
            xh5Var.h(null);
        }
        ref$ObjectRef.element = null;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(e88 e88Var, Continuation<? super Unit> continuation) {
        return ((g$b) create(e88Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        g$b g_b = new g$b(this.d, this.e, this.f, continuation);
        g_b.c = obj;
        return g_b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x006d, code lost:
    
        if (kotlinx.coroutines.channels.c.a(r4, r9, r8) == r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0083, code lost:
    
        if (r9.collect(r3, r8) == r0) goto L23;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r8.b
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L29
            if (r1 == r4) goto L1d
            if (r1 == r3) goto L19
            if (r1 != r2) goto L13
            goto L19
        L13:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r8)
            return r5
        L19:
            kotlin.b.b(r9)
            goto L86
        L1d:
            java.lang.Object r1 = r8.a
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref$ObjectRef) r1
            java.lang.Object r4 = r8.c
            e88 r4 = (defpackage.e88) r4
            kotlin.b.b(r9)
            goto L51
        L29:
            kotlin.b.b(r9)
            java.lang.Object r9 = r8.c
            e88 r9 = (defpackage.e88) r9
            kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
            r1.<init>()
            kotlin.jvm.internal.Ref$IntRef r6 = r8.d
            int r6 = r6.element
            dpa r7 = new dpa
            r7.<init>(r6)
            r8.c = r9
            r8.a = r1
            r8.b = r4
            r4 = r9
            b88 r4 = (defpackage.b88) r4
            kotlinx.coroutines.channels.a r4 = r4.f
            java.lang.Object r4 = r4.x(r7, r8)
            if (r4 != r0) goto L50
            goto L85
        L50:
            r4 = r9
        L51:
            gr3 r9 = r8.e
            kotlin.jvm.internal.Ref$IntRef r6 = r8.f
            kotlin.jvm.internal.Ref$IntRef r7 = r8.d
            if (r9 != 0) goto L70
            b(r6, r1, r4, r7)
            com.moloco.sdk.acm.services.d r9 = new com.moloco.sdk.acm.services.d
            r2 = 12
            r9.<init>(r1, r2)
            r8.c = r5
            r8.a = r5
            r8.b = r3
            java.lang.Object r8 = kotlinx.coroutines.channels.c.a(r4, r9, r8)
            if (r8 != r0) goto L86
            goto L85
        L70:
            gr3 r9 = kotlinx.coroutines.flow.e.g(r9)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.e0 r3 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.e0
            r3.<init>(r6, r1, r4, r7)
            r8.c = r5
            r8.a = r5
            r8.b = r2
            java.lang.Object r8 = r9.collect(r3, r8)
            if (r8 != r0) goto L86
        L85:
            return r0
        L86:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.g$b.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public static final Unit b(Ref$ObjectRef ref$ObjectRef) {
        c(ref$ObjectRef);
        return Unit.a;
    }
}
