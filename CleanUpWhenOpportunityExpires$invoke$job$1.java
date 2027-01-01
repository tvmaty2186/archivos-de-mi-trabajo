package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.model.AdObject;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1", f = "CleanUpWhenOpportunityExpires.kt", i = {}, l = {37, 38, 43}, m = "invokeSuspend", n = {}, s = {})
public final class CleanUpWhenOpportunityExpires$invoke$job$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ AdObject $adObject;
    int label;
    final /* synthetic */ CleanUpWhenOpportunityExpires this$0;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1$1", f = "CleanUpWhenOpportunityExpires.kt", i = {}, l = {45, 46}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ AdObject $adObject;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ CleanUpWhenOpportunityExpires this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AdObject adObject, CleanUpWhenOpportunityExpires cleanUpWhenOpportunityExpires, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$adObject = adObject;
            this.this$0 = cleanUpWhenOpportunityExpires;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$adObject, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x005f, code lost:
        
            if (r7.destroy(r6) == r0) goto L24;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1f
                if (r1 == r4) goto L19
                if (r1 != r3) goto L13
                kotlin.b.b(r7)
                goto L6b
            L13:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.j2b.h(r6)
                return r2
            L19:
                kotlin.b.b(r7)     // Catch: java.lang.Throwable -> L1d
                goto L46
            L1d:
                r7 = move-exception
                goto L4c
            L1f:
                kotlin.b.b(r7)
                java.lang.Object r7 = r6.L$0
                ws1 r7 = (defpackage.ws1) r7
                com.unity3d.ads.core.data.model.AdObject r7 = r6.$adObject
                as6 r7 = r7.getState()
                com.unity3d.ads.core.data.model.AdObjectState r1 = com.unity3d.ads.core.data.model.AdObjectState.EXPIRED
                kotlinx.coroutines.flow.f0 r7 = (kotlinx.coroutines.flow.f0) r7
                r7.j(r1)
                com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires r7 = r6.this$0
                com.unity3d.ads.core.data.model.AdObject r1 = r6.$adObject
                px8 r5 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L1d
                com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy r7 = com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires.access$getPreShowStrategy$p(r7)     // Catch: java.lang.Throwable -> L1d
                r6.label = r4     // Catch: java.lang.Throwable -> L1d
                java.lang.Object r7 = r7.onAdExpired(r1, r6)     // Catch: java.lang.Throwable -> L1d
                if (r7 != r0) goto L46
                goto L61
            L46:
                kotlin.Unit r7 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L1d
                kotlin.Result.m806constructorimpl(r7)     // Catch: java.lang.Throwable -> L1d
                goto L51
            L4c:
                px8 r1 = kotlin.Result.Companion
                defpackage.js1.u(r7)
            L51:
                com.unity3d.ads.core.data.model.AdObject r7 = r6.$adObject
                com.unity3d.ads.adplayer.AdPlayer r7 = r7.getAdPlayer()
                if (r7 == 0) goto L62
                r6.label = r3
                java.lang.Object r6 = r7.destroy(r6)
                if (r6 != r0) goto L6b
            L61:
                return r0
            L62:
                com.unity3d.ads.core.data.model.AdObject r6 = r6.$adObject
                ws1 r6 = r6.getAdScope()
                defpackage.abc.m(r6, r2)
            L6b:
                kotlin.Unit r6 = kotlin.Unit.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CleanUpWhenOpportunityExpires$invoke$job$1(AdObject adObject, CleanUpWhenOpportunityExpires cleanUpWhenOpportunityExpires, Continuation<? super CleanUpWhenOpportunityExpires$invoke$job$1> continuation) {
        super(2, continuation);
        this.$adObject = adObject;
        this.this$0 = cleanUpWhenOpportunityExpires;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CleanUpWhenOpportunityExpires$invoke$job$1(this.$adObject, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CleanUpWhenOpportunityExpires$invoke$job$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        if (r8 == r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007c, code lost:
    
        if (defpackage.ki1.S(r8, r1, r7) == r0) goto L26;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L24
            if (r1 == r5) goto L20
            if (r1 == r4) goto L1c
            if (r1 != r3) goto L16
            kotlin.b.b(r8)
            goto L7f
        L16:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r2
        L1c:
            kotlin.b.b(r8)
            goto L5b
        L20:
            kotlin.b.b(r8)
            goto L4e
        L24:
            kotlin.b.b(r8)
            com.unity3d.ads.core.data.model.AdObject r8 = r7.$adObject
            as6 r8 = r8.getTtl()
            kotlinx.coroutines.flow.f0 r8 = (kotlinx.coroutines.flow.f0) r8
            java.lang.Object r8 = r8.getValue()
            d33 r8 = (defpackage.d33) r8
            if (r8 == 0) goto L3a
            long r5 = r8.a
            goto L52
        L3a:
            com.unity3d.ads.core.data.model.AdObject r8 = r7.$adObject
            as6 r8 = r8.getTtl()
            m00 r1 = new m00
            r1.<init>(r8, r3)
            r7.label = r5
            java.lang.Object r8 = kotlinx.coroutines.flow.e.j(r1, r7)
            if (r8 != r0) goto L4e
            goto L7e
        L4e:
            d33 r8 = (defpackage.d33) r8
            long r5 = r8.a
        L52:
            r7.label = r4
            java.lang.Object r8 = defpackage.l8c.f(r5, r7)
            if (r8 != r0) goto L5b
            goto L7e
        L5b:
            com.unity3d.ads.core.data.model.AdObject r8 = r7.$adObject
            as6 r8 = r8.getState()
            kotlinx.coroutines.flow.f0 r8 = (kotlinx.coroutines.flow.f0) r8
            java.lang.Object r8 = r8.getValue()
            com.unity3d.ads.core.data.model.AdObjectState r1 = com.unity3d.ads.core.data.model.AdObjectState.SHOWING
            if (r8 == r1) goto L7f
            a67 r8 = defpackage.a67.a
            com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1$1 r1 = new com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1$1
            com.unity3d.ads.core.data.model.AdObject r4 = r7.$adObject
            com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires r5 = r7.this$0
            r1.<init>(r4, r5, r2)
            r7.label = r3
            java.lang.Object r7 = defpackage.ki1.S(r8, r1, r7)
            if (r7 != r0) goto L7f
        L7e:
            return r0
        L7f:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
