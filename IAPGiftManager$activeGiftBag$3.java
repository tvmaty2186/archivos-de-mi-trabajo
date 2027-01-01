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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.manager.IAPGiftManager$activeGiftBag$3", f = "IAPGiftManager.kt", i = {1, 1, 2, 2}, l = {155, 282, 286}, m = "invokeSuspend", n = {"ret", "$i$f$runOnMain", "ret", "$i$f$runOnMain"}, nl = {156, 285, 289}, s = {"L$0", "I$0", "L$0", "I$0"}, v = 2)
final class IAPGiftManager$activeGiftBag$3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppCompatActivity $activity;
    final /* synthetic */ int $gid;
    final /* synthetic */ xw5 $mLoadingDialog;
    final /* synthetic */ boolean $needShowDialog;
    final /* synthetic */ Function1<Boolean, Unit> $nextAction;
    final /* synthetic */ Function0<Unit> $onWebRenderComplete;
    final /* synthetic */ Function0<Unit> $paySuccessAction;
    final /* synthetic */ Function1<Function0<Unit>, Unit> $refreshAction;
    final /* synthetic */ gn4 $viewModel;
    int I$0;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public IAPGiftManager$activeGiftBag$3(int i2, AppCompatActivity appCompatActivity, boolean z, xw5 xw5Var, Function1<? super Function0<Unit>, Unit> function1, gn4 gn4Var, Function1<? super Boolean, Unit> function2, Function0<Unit> function0, Function0<Unit> function3, Continuation<? super IAPGiftManager$activeGiftBag$3> continuation) {
        super(2, continuation);
        this.$gid = i2;
        this.$activity = appCompatActivity;
        this.$needShowDialog = z;
        this.$mLoadingDialog = xw5Var;
        this.$refreshAction = function1;
        this.$viewModel = gn4Var;
        this.$nextAction = function2;
        this.$paySuccessAction = function0;
        this.$onWebRenderComplete = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IAPGiftManager$activeGiftBag$3(this.$gid, this.$activity, this.$needShowDialog, this.$mLoadingDialog, this.$refreshAction, this.$viewModel, this.$nextAction, this.$paySuccessAction, this.$onWebRenderComplete, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((IAPGiftManager$activeGiftBag$3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x009e, code lost:
    
        if (defpackage.ki1.S(r4, r7, r18) == r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00bd, code lost:
    
        if (defpackage.ki1.S(r7, r8, r18) == r1) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            r18 = this;
            r0 = r18
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L2a
            if (r2 == r6) goto L24
            if (r2 == r5) goto L1b
            if (r2 != r4) goto L15
            goto L1b
        L15:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r0)
            return r3
        L1b:
            java.lang.Object r0 = r0.L$0
            com.newleaf.app.android.victor.base.BaseResp r0 = (com.newleaf.app.android.victor.base.BaseResp) r0
            kotlin.b.b(r19)
            goto Lc0
        L24:
            kotlin.b.b(r19)
            r2 = r19
            goto L3d
        L2a:
            kotlin.b.b(r19)
            n3b r2 = defpackage.qp.c()
            int r7 = r0.$gid
            r0.label = r6
            java.lang.Object r2 = r2.b1(r7, r0)
            if (r2 != r1) goto L3d
            goto Lbf
        L3d:
            r13 = r2
            com.newleaf.app.android.victor.base.BaseResp r13 = (com.newleaf.app.android.victor.base.BaseResp) r13
            boolean r2 = r13.isResponceOk()
            r7 = 0
            if (r2 == 0) goto La1
            androidx.appcompat.app.AppCompatActivity r2 = r0.$activity
            if (r2 == 0) goto La1
            com.newleaf.app.android.victor.util.g r2 = com.newleaf.app.android.victor.util.g.a
            com.newleaf.app.android.victor.manager.l r2 = defpackage.xxa.a
            long r3 = r2.z()
            java.lang.String r8 = "key_close_panel_count_"
            java.lang.String r3 = defpackage.y02.i(r3, r8)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r7)
            com.newleaf.app.android.victor.util.g.X(r4, r3)
            long r2 = r2.z()
            java.lang.String r4 = "key_open_panel_count_"
            java.lang.String r2 = defpackage.y02.i(r2, r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)
            com.newleaf.app.android.victor.util.g.X(r3, r2)
            boolean r9 = r0.$needShowDialog
            xw5 r10 = r0.$mLoadingDialog
            kotlin.jvm.functions.Function1<kotlin.jvm.functions.Function0<kotlin.Unit>, kotlin.Unit> r11 = r0.$refreshAction
            androidx.appcompat.app.AppCompatActivity r12 = r0.$activity
            gn4 r14 = r0.$viewModel
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r15 = r0.$nextAction
            kotlin.jvm.functions.Function0<kotlin.Unit> r2 = r0.$paySuccessAction
            kotlin.jvm.functions.Function0<kotlin.Unit> r3 = r0.$onWebRenderComplete
            pa2 r4 = defpackage.ow2.a
            yg4 r4 = defpackage.b46.a
            r6 = r7
            com.newleaf.app.android.victor.manager.IAPGiftManager$activeGiftBag$3$invokeSuspend$$inlined$runOnMain$1 r7 = new com.newleaf.app.android.victor.manager.IAPGiftManager$activeGiftBag$3$invokeSuspend$$inlined$runOnMain$1
            r8 = 0
            r16 = r2
            r17 = r3
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)
            r0.L$0 = r2
            r0.I$0 = r6
            r0.label = r5
            java.lang.Object r0 = defpackage.ki1.S(r4, r7, r0)
            if (r0 != r1) goto Lc0
            goto Lbf
        La1:
            r6 = r7
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r2 = r0.$nextAction
            xw5 r5 = r0.$mLoadingDialog
            pa2 r7 = defpackage.ow2.a
            yg4 r7 = defpackage.b46.a
            com.newleaf.app.android.victor.manager.IAPGiftManager$activeGiftBag$3$invokeSuspend$$inlined$runOnMain$2 r8 = new com.newleaf.app.android.victor.manager.IAPGiftManager$activeGiftBag$3$invokeSuspend$$inlined$runOnMain$2
            r8.<init>(r3, r2, r5)
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)
            r0.L$0 = r2
            r0.I$0 = r6
            r0.label = r4
            java.lang.Object r0 = defpackage.ki1.S(r7, r8, r0)
            if (r0 != r1) goto Lc0
        Lbf:
            return r1
        Lc0:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.manager.IAPGiftManager$activeGiftBag$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
