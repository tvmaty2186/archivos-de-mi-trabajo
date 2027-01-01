package com.newleaf.app.android.victor.manager;

import androidx.appcompat.app.AppCompatActivity;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.player.bean.IAPGiftActiveInfo;
import defpackage.gn4;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import defpackage.xr2;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.manager.IAPGiftManager$queryIAPGiftSign$2$invokeSuspend$$inlined$runOnMain$1", f = "IAPGiftManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class IAPGiftManager$queryIAPGiftSign$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppCompatActivity $activity$inlined;
    final /* synthetic */ xw5 $mLoadingDialog$inlined;
    final /* synthetic */ Function1 $nextAction$inlined;
    final /* synthetic */ BaseResp $ret$inlined;
    final /* synthetic */ gn4 $viewModel$inlined;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IAPGiftManager$queryIAPGiftSign$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, AppCompatActivity appCompatActivity, BaseResp baseResp, gn4 gn4Var, Function1 function1, xw5 xw5Var) {
        super(2, continuation);
        this.$activity$inlined = appCompatActivity;
        this.$ret$inlined = baseResp;
        this.$viewModel$inlined = gn4Var;
        this.$nextAction$inlined = function1;
        this.$mLoadingDialog$inlined = xw5Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        IAPGiftManager$queryIAPGiftSign$2$invokeSuspend$$inlined$runOnMain$1 iAPGiftManager$queryIAPGiftSign$2$invokeSuspend$$inlined$runOnMain$1 = new IAPGiftManager$queryIAPGiftSign$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.$activity$inlined, this.$ret$inlined, this.$viewModel$inlined, this.$nextAction$inlined, this.$mLoadingDialog$inlined);
        iAPGiftManager$queryIAPGiftSign$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return iAPGiftManager$queryIAPGiftSign$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((IAPGiftManager$queryIAPGiftSign$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        AppCompatActivity appCompatActivity = this.$activity$inlined;
        T t = this.$ret$inlined.data;
        t.getClass();
        gn4 gn4Var = this.$viewModel$inlined;
        Function1 function1 = this.$nextAction$inlined;
        a.i(appCompatActivity, (IAPGiftActiveInfo) t, gn4Var, function1, new xr2(function1, 9), null);
        xw5 xw5Var = this.$mLoadingDialog$inlined;
        if (xw5Var != null) {
            xw5Var.dismiss();
        }
        return Unit.a;
    }
}
