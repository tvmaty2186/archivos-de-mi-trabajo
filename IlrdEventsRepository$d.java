package com.moloco.sdk.internal.ilrd;

import defpackage.ws1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(c = "com.moloco.sdk.internal.ilrd.IlrdEventsRepository$onEvent$1", f = "IlrdEventsRepository.kt", i = {0, 0, 1, 1, 2, 2}, l = {499, 251, 259, 267}, m = "invokeSuspend", n = {"shouldSend", "$this$withLock_u24default$iv", "shouldSend", "$this$withLock_u24default$iv", "shouldSend", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
public final class IlrdEventsRepository$d extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public int e;
    public final /* synthetic */ a f;
    public final /* synthetic */ j g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IlrdEventsRepository$d(a aVar, j jVar, Continuation<? super IlrdEventsRepository$d> continuation) {
        super(2, continuation);
        this.f = aVar;
        this.g = jVar;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((IlrdEventsRepository$d) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IlrdEventsRepository$d(this.f, this.g, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x011f A[Catch: all -> 0x004a, TryCatch #1 {all -> 0x004a, blocks: (B:15:0x0045, B:42:0x00ee, B:44:0x011f, B:46:0x0125, B:49:0x0152), top: B:78:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0124  */
    /* JADX WARN: Code duplicated, block: B:48:0x0151  */
    /* JADX WARN: Code duplicated, block: B:49:0x0152 A[Catch: all -> 0x004a, TRY_LEAVE, TryCatch #1 {all -> 0x004a, blocks: (B:15:0x0045, B:42:0x00ee, B:44:0x011f, B:46:0x0125, B:49:0x0152), top: B:78:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0157  */
    /* JADX WARN: Code duplicated, block: B:55:0x0164  */
    /* JADX WARN: Code duplicated, block: B:56:0x0166  */
    /* JADX WARN: Code duplicated, block: B:58:0x0169 A[Catch: all -> 0x0178, TryCatch #0 {all -> 0x0178, blocks: (B:12:0x0030, B:53:0x015a, B:58:0x0169, B:62:0x017c, B:63:0x017e), top: B:76:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x017c A[Catch: all -> 0x0178, TryCatch #0 {all -> 0x0178, blocks: (B:12:0x0030, B:53:0x015a, B:58:0x0169, B:62:0x017c, B:63:0x017e), top: B:76:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0187  */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0195, code lost:
    
        if (com.moloco.sdk.internal.ilrd.a.d(r1, r20) == r2) goto L68;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 419
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.ilrd.IlrdEventsRepository$d.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
