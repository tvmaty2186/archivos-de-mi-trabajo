package com.newleaf.app.android.victor.dialog.vip;

import androidx.appcompat.app.AppCompatActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.m55;
import defpackage.rea;
import defpackage.xw5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/newleaf/app/android/victor/net/exception/ErrException;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.dialog.vip.ShowSubscribeVipDialogHelper$showDialog2$job$1", f = "ShowSubscribeVipDialogHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class ShowSubscribeVipDialogHelper$showDialog2$job$1 extends SuspendLambda implements Function2<ErrException, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppCompatActivity $activity;
    final /* synthetic */ Function2<Integer, SubscribeVipDialog, Unit> $callBack;
    final /* synthetic */ xw5 $loadingDialog;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ShowSubscribeVipDialogHelper$showDialog2$job$1(AppCompatActivity appCompatActivity, xw5 xw5Var, Function2<? super Integer, ? super SubscribeVipDialog, Unit> function2, Continuation<? super ShowSubscribeVipDialogHelper$showDialog2$job$1> continuation) {
        super(2, continuation);
        this.$activity = appCompatActivity;
        this.$loadingDialog = xw5Var;
        this.$callBack = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ShowSubscribeVipDialogHelper$showDialog2$job$1 showSubscribeVipDialogHelper$showDialog2$job$1 = new ShowSubscribeVipDialogHelper$showDialog2$job$1(this.$activity, this.$loadingDialog, this.$callBack, continuation);
        showSubscribeVipDialogHelper$showDialog2$job$1.L$0 = obj;
        return showSubscribeVipDialogHelper$showDialog2$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrException errException, Continuation<? super Unit> continuation) {
        return ((ShowSubscribeVipDialogHelper$showDialog2$job$1) create(errException, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ErrException errException = (ErrException) this.L$0;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        if (ji1.w(this.$activity)) {
            String message = errException.getMessage();
            if (message == null) {
                message = "Service failed, please try again";
            }
            rea.j(message);
        } else {
            rea.g(R.string.no_network_check_network);
        }
        this.$loadingDialog.dismiss();
        this.$callBack.invoke(Boxing.boxInt(4), null);
        return Unit.a;
    }
}
