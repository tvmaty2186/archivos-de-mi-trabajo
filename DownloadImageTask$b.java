package io.bidmachine.nativead.tasks;

import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
final class DownloadImageTask$b extends SuspendLambda implements Function2 {
    int a;
    final /* synthetic */ io.bidmachine.nativead.tasks.a b;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a extends SuspendLambda implements Function2 {
        int a;
        final /* synthetic */ io.bidmachine.nativead.tasks.a b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(io.bidmachine.nativead.tasks.a aVar, Continuation continuation) {
            super(2, continuation);
            this.b = aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new a(this.b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objA;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                io.bidmachine.nativead.tasks.a aVar = this.b;
                this.a = 1;
                objA = aVar.a(this);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
                objA = ((Result) obj).getValue();
            }
            if (Result.m812isFailureimpl(objA)) {
                return null;
            }
            return objA;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadImageTask$b(io.bidmachine.nativead.tasks.a aVar, Continuation continuation) {
        super(2, continuation);
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ws1 ws1Var, Continuation continuation) {
        return ((DownloadImageTask$b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DownloadImageTask$b(this.b, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
    
        if (r7 == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0079, code lost:
    
        if (r7 == r0) goto L28;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
        /*
            r7 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r7.a
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L21
            if (r1 == r4) goto L1d
            if (r1 == r3) goto L19
            if (r1 != r2) goto L13
            goto L19
        L13:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r5
        L19:
            kotlin.b.b(r8)
            goto L7c
        L1d:
            kotlin.b.b(r8)
            goto L3c
        L21:
            kotlin.b.b(r8)
            io.bidmachine.nativead.tasks.a r8 = r7.b
            io.bidmachine.util.b r8 = r8.e
            ns1 r8 = r8.a()
            io.bidmachine.nativead.tasks.DownloadImageTask$b$a r1 = new io.bidmachine.nativead.tasks.DownloadImageTask$b$a
            io.bidmachine.nativead.tasks.a r6 = r7.b
            r1.<init>(r6, r5)
            r7.a = r4
            java.lang.Object r8 = defpackage.ki1.S(r8, r1, r7)
            if (r8 != r0) goto L3c
            goto L7b
        L3c:
            android.net.Uri r8 = (android.net.Uri) r8
            io.bidmachine.nativead.tasks.a r1 = r7.b
            if (r8 == 0) goto L5f
            r7.a = r3
            io.bidmachine.util.b r2 = r1.e
            ns1 r2 = r2.b()
            io.bidmachine.nativead.tasks.DownloadImageTask$e r3 = new io.bidmachine.nativead.tasks.DownloadImageTask$e
            r3.<init>(r1, r8, r5)
            java.lang.Object r7 = defpackage.ki1.S(r2, r3, r7)
            java.lang.Object r8 = defpackage.m55.getCOROUTINE_SUSPENDED()
            if (r7 != r8) goto L5a
            goto L5c
        L5a:
            kotlin.Unit r7 = kotlin.Unit.a
        L5c:
            if (r7 != r0) goto L7c
            goto L7b
        L5f:
            r7.a = r2
            io.bidmachine.util.b r8 = r1.e
            ns1 r8 = r8.b()
            io.bidmachine.nativead.tasks.DownloadImageTask$d r2 = new io.bidmachine.nativead.tasks.DownloadImageTask$d
            r2.<init>(r1, r5)
            java.lang.Object r7 = defpackage.ki1.S(r8, r2, r7)
            java.lang.Object r8 = defpackage.m55.getCOROUTINE_SUSPENDED()
            if (r7 != r8) goto L77
            goto L79
        L77:
            kotlin.Unit r7 = kotlin.Unit.a
        L79:
            if (r7 != r0) goto L7c
        L7b:
            return r0
        L7c:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.nativead.tasks.DownloadImageTask$b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
