package com.newleaf.app.android.victor.profile.store;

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
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.store.StoreViewModel$checkComebackPopToast$1", f = "StoreViewModel.kt", i = {1, 1}, l = {249, 260}, m = "invokeSuspend", n = {"ret", "$i$f$runOnMain"}, nl = {248, 263}, s = {"L$0", "I$0"}, v = 2)
final class StoreViewModel$checkComebackPopToast$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int I$0;
    Object L$0;
    int label;

    public StoreViewModel$checkComebackPopToast$1(Continuation<? super StoreViewModel$checkComebackPopToast$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StoreViewModel$checkComebackPopToast$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((StoreViewModel$checkComebackPopToast$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0079  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0090, code lost:
    
        if (defpackage.ki1.S(r1, r4, r6) == r0) goto L37;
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
            r5 = 0
            if (r1 == 0) goto L23
            if (r1 == r4) goto L1f
            if (r1 != r3) goto L19
            java.lang.Object r6 = r6.L$0
            com.newleaf.app.android.victor.base.BaseResp r6 = (com.newleaf.app.android.victor.base.BaseResp) r6
            kotlin.b.b(r7)
            goto L93
        L19:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            return r5
        L1f:
            kotlin.b.b(r7)
            goto L47
        L23:
            kotlin.b.b(r7)
            n3b r7 = defpackage.qp.c()
            com.newleaf.app.android.victor.manager.l r1 = defpackage.xxa.a
            com.newleaf.app.android.victor.bean.UserInfo r1 = r1.B()
            if (r1 == 0) goto L3d
            com.newleaf.app.android.victor.bean.ComebackPackagePop r1 = r1.getComebackPagePop()
            if (r1 == 0) goto L3d
            int r1 = r1.getUserType()
            goto L3e
        L3d:
            r1 = r2
        L3e:
            r6.label = r4
            java.lang.Object r7 = r7.m(r1, r6)
            if (r7 != r0) goto L47
            goto L92
        L47:
            com.newleaf.app.android.victor.base.BaseResp r7 = (com.newleaf.app.android.victor.base.BaseResp) r7
            boolean r1 = r7.isSuccess()
            if (r1 == 0) goto L93
            T r1 = r7.data
            if (r1 == 0) goto L79
            com.newleaf.app.android.victor.dialog.bean.ComebackInfo r1 = (com.newleaf.app.android.victor.dialog.bean.ComebackInfo) r1
            java.util.List r1 = r1.getIap_list()
            java.util.Collection r1 = (java.util.Collection) r1
            if (r1 == 0) goto L63
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L93
        L63:
            T r1 = r7.data
            com.newleaf.app.android.victor.dialog.bean.ComebackInfo r1 = (com.newleaf.app.android.victor.dialog.bean.ComebackInfo) r1
            if (r1 == 0) goto L6e
            java.util.List r1 = r1.getVip_list()
            goto L6f
        L6e:
            r1 = r5
        L6f:
            java.util.Collection r1 = (java.util.Collection) r1
            if (r1 == 0) goto L79
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L93
        L79:
            pa2 r1 = defpackage.ow2.a
            yg4 r1 = defpackage.b46.a
            com.newleaf.app.android.victor.profile.store.StoreViewModel$checkComebackPopToast$1$invokeSuspend$$inlined$runOnMain$1 r4 = new com.newleaf.app.android.victor.profile.store.StoreViewModel$checkComebackPopToast$1$invokeSuspend$$inlined$runOnMain$1
            r4.<init>(r5)
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r6.L$0 = r7
            r6.I$0 = r2
            r6.label = r3
            java.lang.Object r6 = defpackage.ki1.S(r1, r4, r6)
            if (r6 != r0) goto L93
        L92:
            return r0
        L93:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.profile.store.StoreViewModel$checkComebackPopToast$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
