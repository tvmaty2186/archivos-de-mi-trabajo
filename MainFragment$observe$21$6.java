package com.newleaf.app.android.victor.hall;

import defpackage.dq8;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.MainFragment$observe$21$6", f = "MainFragment.kt", i = {1, 1, 1}, l = {1842, 1846}, m = "invokeSuspend", n = {"resp", "$this$invokeSuspend_u24lambda_u240", "$i$a$-apply-MainFragment$observe$21$6$1"}, nl = {1841, 1865}, s = {"L$0", "L$2", "I$0"}, v = 2)
final class MainFragment$observe$21$6 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ dq8 $myListQuery;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ MainFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainFragment$observe$21$6(dq8 dq8Var, MainFragment mainFragment, Continuation<? super MainFragment$observe$21$6> continuation) {
        super(2, continuation);
        this.$myListQuery = dq8Var;
        this.this$0 = mainFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainFragment$observe$21$6(this.$myListQuery, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((MainFragment$observe$21$6) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x007b, code lost:
    
        if (defpackage.ki1.S(r6, r7, r8) == r0) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L25
            if (r1 == r4) goto L21
            if (r1 != r3) goto L1b
            java.lang.Object r0 = r8.L$2
            com.newleaf.app.android.victor.bean.MsgRedPointBean r0 = (com.newleaf.app.android.victor.bean.MsgRedPointBean) r0
            java.lang.Object r8 = r8.L$0
            com.newleaf.app.android.victor.base.BaseResp r8 = (com.newleaf.app.android.victor.base.BaseResp) r8
            kotlin.b.b(r9)
            goto L7e
        L1b:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r8)
            return r2
        L21:
            kotlin.b.b(r9)
            goto L3e
        L25:
            kotlin.b.b(r9)
            java.lang.Class<gi1> r9 = defpackage.gi1.class
            java.lang.Object r9 = defpackage.ji1.n(r9)
            r9.getClass()
            gi1 r9 = (defpackage.gi1) r9
            r8.label = r4
            java.lang.String r1 = "1"
            java.lang.Object r9 = r9.H(r4, r4, r1, r8)
            if (r9 != r0) goto L3e
            goto L7d
        L3e:
            com.newleaf.app.android.victor.base.BaseResp r9 = (com.newleaf.app.android.victor.base.BaseResp) r9
            boolean r1 = r9.isResponceOk()
            if (r1 == 0) goto L7e
            eq8 r1 = defpackage.eq8.a
            dq8 r4 = r8.$myListQuery
            T r5 = r9.data
            r5.getClass()
            com.newleaf.app.android.victor.bean.MsgRedPointBean r5 = (com.newleaf.app.android.victor.bean.MsgRedPointBean) r5
            r1.a(r4, r5)
            T r1 = r9.data
            com.newleaf.app.android.victor.hall.MainFragment r4 = r8.this$0
            r5 = r1
            com.newleaf.app.android.victor.bean.MsgRedPointBean r5 = (com.newleaf.app.android.victor.bean.MsgRedPointBean) r5
            pa2 r6 = defpackage.ow2.a
            yg4 r6 = defpackage.b46.a
            com.newleaf.app.android.victor.hall.MainFragment$observe$21$6$1$1 r7 = new com.newleaf.app.android.victor.hall.MainFragment$observe$21$6$1$1
            r7.<init>(r9, r5, r4, r2)
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r8.L$0 = r9
            r8.L$1 = r1
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r8.L$2 = r9
            r9 = 0
            r8.I$0 = r9
            r8.label = r3
            java.lang.Object r8 = defpackage.ki1.S(r6, r7, r8)
            if (r8 != r0) goto L7e
        L7d:
            return r0
        L7e:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.MainFragment$observe$21$6.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
