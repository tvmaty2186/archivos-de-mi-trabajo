package com.moloco.sdk.internal.ilrd;

import defpackage.ws1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(c = "com.moloco.sdk.internal.ilrd.IlrdEventsRepository$storeEventsToPersistentStorage$2", f = "IlrdEventsRepository.kt", i = {}, l = {448, 455}, m = "invokeSuspend", n = {}, s = {})
public final class IlrdEventsRepository$l extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    public int a;
    public final /* synthetic */ a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IlrdEventsRepository$l(a aVar, Continuation<? super IlrdEventsRepository$l> continuation) {
        super(2, continuation);
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((IlrdEventsRepository$l) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IlrdEventsRepository$l(this.b, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0036, code lost:
    
        if (r5.b("ilrd_events_store", r4) == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005f, code lost:
    
        if (r2.a("ilrd_events_store", r5, r4) == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r4.a
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L1d
            if (r1 == r2) goto L19
            if (r1 != r3) goto L12
            kotlin.b.b(r5)
            goto L62
        L12:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r4)
            r4 = 0
            return r4
        L19:
            kotlin.b.b(r5)
            goto L39
        L1d:
            kotlin.b.b(r5)
            com.moloco.sdk.internal.ilrd.a r5 = r4.b
            java.util.ArrayList r5 = r5.r
            boolean r5 = r5.isEmpty()
            java.lang.String r1 = "ilrd_events_store"
            if (r5 == 0) goto L3c
            com.moloco.sdk.internal.ilrd.a r5 = r4.b
            com.moloco.sdk.internal.services.d r5 = r5.l
            r4.a = r2
            java.lang.Object r4 = r5.b(r1, r4)
            if (r4 != r0) goto L39
            goto L61
        L39:
            kotlin.Unit r4 = kotlin.Unit.a
            return r4
        L3c:
            com.moloco.sdk.r3 r5 = com.moloco.sdk.s3.g()
            com.moloco.sdk.internal.ilrd.a r2 = r4.b
            java.util.ArrayList r2 = r2.r
            r5.a(r2)
            com.google.protobuf.GeneratedMessageLite r5 = r5.build()
            com.moloco.sdk.s3 r5 = (com.moloco.sdk.s3) r5
            byte[] r5 = r5.toByteArray()
            java.lang.String r5 = android.util.Base64.encodeToString(r5, r3)
            com.moloco.sdk.internal.ilrd.a r2 = r4.b
            com.moloco.sdk.internal.services.d r2 = r2.l
            r4.a = r3
            java.lang.Object r4 = r2.a(r1, r5, r4)
            if (r4 != r0) goto L62
        L61:
            return r0
        L62:
            kotlin.Unit r4 = kotlin.Unit.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.ilrd.IlrdEventsRepository$l.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
