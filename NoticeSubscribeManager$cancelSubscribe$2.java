package com.newleaf.app.android.victor.notice;

import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.notice.NoticeSubscribeManager$cancelSubscribe$2", f = "NoticeSubscribeManager.kt", i = {1, 1}, l = {281, 282}, m = "invokeSuspend", n = {"it", "$i$a$-let-NoticeSubscribeManager$cancelSubscribe$2$1"}, nl = {282, 307}, s = {"L$0", "I$0"}, v = 2)
final class NoticeSubscribeManager$cancelSubscribe$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoticeSubscribeManager$cancelSubscribe$2(c cVar, String str, Continuation<? super NoticeSubscribeManager$cancelSubscribe$2> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$bookId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NoticeSubscribeManager$cancelSubscribe$2(this.this$0, this.$bookId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NoticeSubscribeManager$cancelSubscribe$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
    
        if (defpackage.ki1.S(r5, r6, r7) == r0) goto L17;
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
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L17
            java.lang.Object r7 = r7.L$0
            com.newleaf.app.android.victor.notice.bean.GetTrailerCouponResp r7 = (com.newleaf.app.android.victor.notice.bean.GetTrailerCouponResp) r7
            kotlin.b.b(r8)
            goto L54
        L17:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r2
        L1d:
            kotlin.b.b(r8)
            goto L31
        L21:
            kotlin.b.b(r8)
            com.newleaf.app.android.victor.notice.c r8 = r7.this$0
            java.lang.String r1 = r7.$bookId
            r7.label = r4
            java.lang.Object r8 = com.newleaf.app.android.victor.notice.c.b(r8, r1, r7)
            if (r8 != r0) goto L31
            goto L53
        L31:
            com.newleaf.app.android.victor.notice.bean.GetTrailerCouponResp r8 = (com.newleaf.app.android.victor.notice.bean.GetTrailerCouponResp) r8
            if (r8 == 0) goto L54
            java.lang.String r1 = r7.$bookId
            com.newleaf.app.android.victor.notice.c r4 = r7.this$0
            pa2 r5 = defpackage.ow2.a
            yg4 r5 = defpackage.b46.a
            com.newleaf.app.android.victor.notice.NoticeSubscribeManager$cancelSubscribe$2$1$1 r6 = new com.newleaf.app.android.victor.notice.NoticeSubscribeManager$cancelSubscribe$2$1$1
            r6.<init>(r8, r1, r4, r2)
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r8
            r8 = 0
            r7.I$0 = r8
            r7.label = r3
            java.lang.Object r7 = defpackage.ki1.S(r5, r6, r7)
            if (r7 != r0) goto L54
        L53:
            return r0
        L54:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.notice.NoticeSubscribeManager$cancelSubscribe$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
