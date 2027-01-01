package com.newleaf.app.android.victor.dialog.vip;

import androidx.appcompat.app.AppCompatActivity;
import com.newleaf.app.android.victor.player.view.h;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ws1;
import defpackage.xw5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.dialog.vip.ShowSubscribeVipDialogHelper$showDialog2$job$2", f = "ShowSubscribeVipDialogHelper.kt", i = {1, 1, 1, 1, 1, 1, 2, 2}, l = {Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, 165, 169}, m = "invokeSuspend", n = {"ret", "it", "dialog", "$completion$iv", "$i$a$-let-ShowSubscribeVipDialogHelper$showDialog2$job$2$1", "$i$f$runOnMain", "ret", "$i$f$runOnMain"}, nl = {Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, 168, 172}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "L$0", "I$0"}, v = 2)
final class ShowSubscribeVipDialogHelper$showDialog2$job$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppCompatActivity $activity;
    final /* synthetic */ Function2<Integer, SubscribeVipDialog, Unit> $callBack;
    final /* synthetic */ xw5 $loadingDialog;
    final /* synthetic */ String $orderSrc;
    final /* synthetic */ String $pageName;
    final /* synthetic */ String $sceneName;
    final /* synthetic */ h $viewModel;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ShowSubscribeVipDialogHelper$showDialog2$job$2(h hVar, String str, String str2, String str3, Function2<? super Integer, ? super SubscribeVipDialog, Unit> function2, AppCompatActivity appCompatActivity, xw5 xw5Var, Continuation<? super ShowSubscribeVipDialogHelper$showDialog2$job$2> continuation) {
        super(2, continuation);
        this.$viewModel = hVar;
        this.$orderSrc = str;
        this.$pageName = str2;
        this.$sceneName = str3;
        this.$callBack = function2;
        this.$activity = appCompatActivity;
        this.$loadingDialog = xw5Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShowSubscribeVipDialogHelper$showDialog2$job$2(this.$viewModel, this.$orderSrc, this.$pageName, this.$sceneName, this.$callBack, this.$activity, this.$loadingDialog, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ShowSubscribeVipDialogHelper$showDialog2$job$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00cc A[PHI: r2
      0x00cc: PHI (r2v5 com.newleaf.app.android.victor.base.BaseResp) = 
      (r2v4 com.newleaf.app.android.victor.base.BaseResp)
      (r2v4 com.newleaf.app.android.victor.base.BaseResp)
      (r2v4 com.newleaf.app.android.victor.base.BaseResp)
      (r2v16 com.newleaf.app.android.victor.base.BaseResp)
     binds: [B:16:0x0059, B:18:0x005f, B:20:0x00c9, B:10:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00ee, code lost:
    
        if (defpackage.ki1.S(r5, r8, r16) == r1) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.dialog.vip.ShowSubscribeVipDialogHelper$showDialog2$job$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
