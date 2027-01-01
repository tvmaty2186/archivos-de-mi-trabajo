package com.newleaf.app.android.victor.dialog.vip;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.view.LoadFailView;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.m55;
import defpackage.rea;
import defpackage.y47;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/newleaf/app/android/victor/net/exception/ErrException;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.dialog.vip.SubscribeVipDialog$getNetData$1", f = "SubscribeVipDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class SubscribeVipDialog$getNetData$1 extends SuspendLambda implements Function2<ErrException, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SubscribeVipDialog this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubscribeVipDialog$getNetData$1(SubscribeVipDialog subscribeVipDialog, Continuation<? super SubscribeVipDialog$getNetData$1> continuation) {
        super(2, continuation);
        this.this$0 = subscribeVipDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SubscribeVipDialog$getNetData$1 subscribeVipDialog$getNetData$1 = new SubscribeVipDialog$getNetData$1(this.this$0, continuation);
        subscribeVipDialog$getNetData$1.L$0 = obj;
        return subscribeVipDialog$getNetData$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrException errException, Continuation<? super Unit> continuation) {
        return ((SubscribeVipDialog$getNetData$1) create(errException, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LoadFailView loadFailView;
        ErrException errException = (ErrException) this.L$0;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        if (ji1.w(this.this$0.getActivity())) {
            String message = errException.getMessage();
            if (message == null) {
                message = "Service failed, please try again";
            }
            rea.j(message);
        } else {
            rea.g(R.string.no_network_check_network);
        }
        y47 y47Var = (y47) this.this$0.c;
        if (y47Var != null && (loadFailView = y47Var.r) != null) {
            loadFailView.j(true);
        }
        return Unit.a;
    }
}
