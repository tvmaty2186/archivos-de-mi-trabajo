package com.newleaf.app.android.victor.manager;

import androidx.appcompat.app.AppCompatActivity;
import defpackage.gn4;
import defpackage.ws1;
import defpackage.xw5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.manager.IAPGiftManager$queryIAPGiftSign$2", f = "IAPGiftManager.kt", i = {1, 1, 2, 2}, l = {259, 282, 286}, m = "invokeSuspend", n = {"ret", "$i$f$runOnMain", "ret", "$i$f$runOnMain"}, nl = {260, 285, 289}, s = {"L$0", "I$0", "L$0", "I$0"}, v = 2)
final class IAPGiftManager$queryIAPGiftSign$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppCompatActivity $activity;
    final /* synthetic */ int $gid;
    final /* synthetic */ xw5 $mLoadingDialog;
    final /* synthetic */ Function1<Boolean, Unit> $nextAction;
    final /* synthetic */ gn4 $viewModel;
    int I$0;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public IAPGiftManager$queryIAPGiftSign$2(int i2, AppCompatActivity appCompatActivity, gn4 gn4Var, Function1<? super Boolean, Unit> function1, xw5 xw5Var, Continuation<? super IAPGiftManager$queryIAPGiftSign$2> continuation) {
        super(2, continuation);
        this.$gid = i2;
        this.$activity = appCompatActivity;
        this.$viewModel = gn4Var;
        this.$nextAction = function1;
        this.$mLoadingDialog = xw5Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IAPGiftManager$queryIAPGiftSign$2(this.$gid, this.$activity, this.$viewModel, this.$nextAction, this.$mLoadingDialog, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((IAPGiftManager$queryIAPGiftSign$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0063, code lost:
    
        if (defpackage.ki1.S(r13, r5, r12) == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0081, code lost:
    
        if (defpackage.ki1.S(r5, r6, r12) == r0) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L25
            if (r1 == r5) goto L21
            if (r1 == r4) goto L19
            if (r1 != r3) goto L13
            goto L19
        L13:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r12)
            return r2
        L19:
            java.lang.Object r12 = r12.L$0
            com.newleaf.app.android.victor.base.BaseResp r12 = (com.newleaf.app.android.victor.base.BaseResp) r12
            kotlin.b.b(r13)
            goto L84
        L21:
            kotlin.b.b(r13)
            goto L37
        L25:
            kotlin.b.b(r13)
            n3b r13 = defpackage.qp.c()
            int r1 = r12.$gid
            r12.label = r5
            java.lang.Object r13 = r13.K(r1, r12)
            if (r13 != r0) goto L37
            goto L83
        L37:
            r8 = r13
            com.newleaf.app.android.victor.base.BaseResp r8 = (com.newleaf.app.android.victor.base.BaseResp) r8
            boolean r13 = r8.isResponceOk()
            r1 = 0
            if (r13 == 0) goto L66
            androidx.appcompat.app.AppCompatActivity r7 = r12.$activity
            if (r7 == 0) goto L66
            gn4 r9 = r12.$viewModel
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r10 = r12.$nextAction
            xw5 r11 = r12.$mLoadingDialog
            pa2 r13 = defpackage.ow2.a
            yg4 r13 = defpackage.b46.a
            com.newleaf.app.android.victor.manager.IAPGiftManager$queryIAPGiftSign$2$invokeSuspend$$inlined$runOnMain$1 r5 = new com.newleaf.app.android.victor.manager.IAPGiftManager$queryIAPGiftSign$2$invokeSuspend$$inlined$runOnMain$1
            r6 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11)
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r12.L$0 = r2
            r12.I$0 = r1
            r12.label = r4
            java.lang.Object r12 = defpackage.ki1.S(r13, r5, r12)
            if (r12 != r0) goto L84
            goto L83
        L66:
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r13 = r12.$nextAction
            xw5 r4 = r12.$mLoadingDialog
            pa2 r5 = defpackage.ow2.a
            yg4 r5 = defpackage.b46.a
            com.newleaf.app.android.victor.manager.IAPGiftManager$queryIAPGiftSign$2$invokeSuspend$$inlined$runOnMain$2 r6 = new com.newleaf.app.android.victor.manager.IAPGiftManager$queryIAPGiftSign$2$invokeSuspend$$inlined$runOnMain$2
            r6.<init>(r2, r13, r4)
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r12.L$0 = r13
            r12.I$0 = r1
            r12.label = r3
            java.lang.Object r12 = defpackage.ki1.S(r5, r6, r12)
            if (r12 != r0) goto L84
        L83:
            return r0
        L84:
            kotlin.Unit r12 = kotlin.Unit.a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.manager.IAPGiftManager$queryIAPGiftSign$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
