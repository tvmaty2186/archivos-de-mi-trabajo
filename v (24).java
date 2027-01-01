package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.ws1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class v implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.j b;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes3.dex */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.VastProgressBarKt$VastProgressBar$1$1", f = "VastProgressBar.kt", i = {}, l = {65, 67, Sdk.SDKMetric.SDKMetricType.BANNER_SIZE_NEGOTIATED_VALUE}, m = "invokeSuspend", n = {}, s = {})
    public final class a extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ androidx.compose.animation.core.a b;
        public final /* synthetic */ float c;
        public final /* synthetic */ boolean d;
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.compose.animation.core.a aVar, float f, boolean z, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p pVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.b = aVar;
            this.c = f;
            this.d = z;
            this.e = pVar;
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

        /* JADX WARN: Code restructure failed: missing block: B:20:0x005c, code lost:
        
            if (androidx.compose.animation.core.a.c(r6, r1, r2, r5) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0067, code lost:
        
            if (r6.f(r5) == r0) goto L24;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
                int r1 = r5.a
                r2 = 3
                r3 = 1
                r4 = 2
                if (r1 == 0) goto L24
                if (r1 == r3) goto L20
                if (r1 == r4) goto L1c
                if (r1 != r2) goto L15
                kotlin.b.b(r6)
                goto L6a
            L15:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.j2b.h(r5)
                r5 = 0
                return r5
            L1c:
                kotlin.b.b(r6)
                goto L6c
            L20:
                kotlin.b.b(r6)
                goto L38
            L24:
                kotlin.b.b(r6)
                androidx.compose.animation.core.a r6 = r5.b
                float r1 = r5.c
                java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r1)
                r5.a = r3
                java.lang.Object r6 = r6.e(r1, r5)
                if (r6 != r0) goto L38
                goto L69
            L38:
                boolean r6 = r5.d
                if (r6 == 0) goto L5f
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p r6 = r5.e
                boolean r6 = r6 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.n
                if (r6 == 0) goto L5f
                androidx.compose.animation.core.a r6 = r5.b
                r1 = 1065353216(0x3f800000, float:1.0)
                java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r1)
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p r2 = r5.e
                int r2 = com.facebook.appevents.i.n(r2)
                k53 r3 = defpackage.k53.b
                qla r2 = defpackage.d12.S(r2, r3, r4)
                r5.a = r4
                java.lang.Object r5 = androidx.compose.animation.core.a.c(r6, r1, r2, r5)
                if (r5 != r0) goto L6c
                goto L69
            L5f:
                androidx.compose.animation.core.a r6 = r5.b
                r5.a = r2
                java.lang.Object r5 = r6.f(r5)
                if (r5 != r0) goto L6a
            L69:
                return r0
            L6a:
                kotlin.Unit r5 = kotlin.Unit.a
            L6c:
                kotlin.Unit r5 = kotlin.Unit.a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.v.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public /* synthetic */ v(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.j jVar, int i2) {
        this.a = i2;
        this.b = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2;
        int i3 = this.a;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.j jVar = this.b;
        switch (i3) {
            case 0:
                i2 = ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.f) jVar).G;
                break;
            default:
                i2 = ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.f) jVar).G;
                break;
        }
        return Long.valueOf(i2);
    }
}
