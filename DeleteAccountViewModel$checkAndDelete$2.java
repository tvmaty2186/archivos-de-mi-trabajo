package com.newleaf.app.android.victor.profile.setting.deleteaccount;

import defpackage.ie2;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.setting.deleteaccount.DeleteAccountViewModel$checkAndDelete$2", f = "DeleteAccountViewModel.kt", i = {1, 1, 1}, l = {28, 37}, m = "invokeSuspend", n = {"resp", "account", "json"}, nl = {29, 39}, s = {"L$0", "L$1", "L$2"}, v = 2)
final class DeleteAccountViewModel$checkAndDelete$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ie2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeleteAccountViewModel$checkAndDelete$2(ie2 ie2Var, Continuation<? super DeleteAccountViewModel$checkAndDelete$2> continuation) {
        super(2, continuation);
        this.this$0 = ie2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DeleteAccountViewModel$checkAndDelete$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DeleteAccountViewModel$checkAndDelete$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007a, code lost:
    
        if (r5.j("delete_check", r2, r6) == r0) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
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
            if (r1 == 0) goto L29
            if (r1 == r4) goto L25
            if (r1 != r3) goto L1f
            java.lang.Object r0 = r6.L$2
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r0 = r6.L$1
            com.newleaf.app.android.victor.profile.setting.deleteaccount.DeleteAccountInfo r0 = (com.newleaf.app.android.victor.profile.setting.deleteaccount.DeleteAccountInfo) r0
            java.lang.Object r0 = r6.L$0
            com.newleaf.app.android.victor.base.BaseResp r0 = (com.newleaf.app.android.victor.base.BaseResp) r0
            kotlin.b.b(r7)
            goto L84
        L1f:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            return r2
        L25:
            kotlin.b.b(r7)
            goto L39
        L29:
            kotlin.b.b(r7)
            n3b r7 = defpackage.qp.c()
            r6.label = r4
            java.lang.Object r7 = r7.H0(r6)
            if (r7 != r0) goto L39
            goto L7c
        L39:
            com.newleaf.app.android.victor.base.BaseResp r7 = (com.newleaf.app.android.victor.base.BaseResp) r7
            boolean r1 = r7.isResponceOk()
            java.lang.String r4 = "delete_check"
            if (r1 == 0) goto L91
            T r1 = r7.data
            com.newleaf.app.android.victor.profile.setting.deleteaccount.DeleteAccountInfo r1 = (com.newleaf.app.android.victor.profile.setting.deleteaccount.DeleteAccountInfo) r1
            int r2 = r1.getCoins()
            if (r2 > 0) goto L7d
            int r2 = r1.getBonus()
            if (r2 > 0) goto L7d
            int r2 = r1.getVip_expire()
            if (r2 <= 0) goto L5a
            goto L7d
        L5a:
            com.google.gson.Gson r2 = defpackage.qc4.a
            java.lang.String r2 = r2.toJson(r1)
            ie2 r5 = r6.this$0
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r6.L$0 = r7
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r6.L$1 = r7
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r6.L$2 = r7
            r6.label = r3
            java.lang.Object r7 = r5.j(r4, r2, r6)
            if (r7 != r0) goto L84
        L7c:
            return r0
        L7d:
            ie2 r7 = r6.this$0
            mr6 r7 = r7.l
            r7.postValue(r1)
        L84:
            ie2 r6 = r6.this$0
            mr6 r6 = r6.b
            r7 = 0
            java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r7)
            r6.postValue(r7)
            goto La8
        L91:
            ie2 r7 = r6.this$0
            mr6 r7 = r7.b
            r0 = 11
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            r7.postValue(r0)
            ie2 r6 = r6.this$0
            r6.getClass()
            java.lang.String r6 = "delete_fail"
            com.newleaf.app.android.victor.profile.setting.deleteaccount.b.k(r6, r4, r2)
        La8:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.profile.setting.deleteaccount.DeleteAccountViewModel$checkAndDelete$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
