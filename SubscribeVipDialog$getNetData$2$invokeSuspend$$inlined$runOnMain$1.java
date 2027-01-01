package com.newleaf.app.android.victor.dialog.vip;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.view.LoadFailView;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rea;
import defpackage.ws1;
import defpackage.y47;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.dialog.vip.SubscribeVipDialog$getNetData$2$invokeSuspend$$inlined$runOnMain$1", f = "SubscribeVipDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class SubscribeVipDialog$getNetData$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ BaseResp $ret$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SubscribeVipDialog this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubscribeVipDialog$getNetData$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, BaseResp baseResp, SubscribeVipDialog subscribeVipDialog) {
        super(2, continuation);
        this.$ret$inlined = baseResp;
        this.this$0 = subscribeVipDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SubscribeVipDialog$getNetData$2$invokeSuspend$$inlined$runOnMain$1 subscribeVipDialog$getNetData$2$invokeSuspend$$inlined$runOnMain$1 = new SubscribeVipDialog$getNetData$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.$ret$inlined, this.this$0);
        subscribeVipDialog$getNetData$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return subscribeVipDialog$getNetData$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((SubscribeVipDialog$getNetData$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LoadFailView loadFailView;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        String str = this.$ret$inlined.msg;
        if (str == null) {
            str = "Service failed, please try again";
        }
        rea.j(str);
        y47 y47Var = (y47) this.this$0.c;
        if (y47Var != null && (loadFailView = y47Var.r) != null) {
            loadFailView.j(true);
        }
        return Unit.a;
    }
}
