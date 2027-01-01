package com.newleaf.app.android.victor.dialog.vip;

import com.newleaf.app.android.victor.player.bean.UnlockModelBean;
import com.newleaf.app.android.victor.view.LoadFailView;
import defpackage.goa;
import defpackage.j2b;
import defpackage.m55;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.dialog.vip.SubscribeVipDialog$getNetData$2$invokeSuspend$lambda$0$$inlined$runOnMain$1", f = "SubscribeVipDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class SubscribeVipDialog$getNetData$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ UnlockModelBean $it$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SubscribeVipDialog this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubscribeVipDialog$getNetData$2$invokeSuspend$lambda$0$$inlined$runOnMain$1(Continuation continuation, SubscribeVipDialog subscribeVipDialog, UnlockModelBean unlockModelBean) {
        super(2, continuation);
        this.this$0 = subscribeVipDialog;
        this.$it$inlined = unlockModelBean;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SubscribeVipDialog$getNetData$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 subscribeVipDialog$getNetData$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 = new SubscribeVipDialog$getNetData$2$invokeSuspend$lambda$0$$inlined$runOnMain$1(continuation, this.this$0, this.$it$inlined);
        subscribeVipDialog$getNetData$2$invokeSuspend$lambda$0$$inlined$runOnMain$1.L$0 = obj;
        return subscribeVipDialog$getNetData$2$invokeSuspend$lambda$0$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((SubscribeVipDialog$getNetData$2$invokeSuspend$lambda$0$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LoadFailView loadFailView;
        y47 y47Var;
        LoadFailView loadFailView2;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        SubscribeVipDialog subscribeVipDialog = this.this$0;
        subscribeVipDialog.f1972h = this.$it$inlined;
        y47 y47Var2 = (y47) subscribeVipDialog.c;
        if (y47Var2 != null && (loadFailView = y47Var2.r) != null && goa.k(loadFailView) && (y47Var = (y47) this.this$0.c) != null && (loadFailView2 = y47Var.r) != null) {
            loadFailView2.f();
        }
        this.this$0.y();
        return Unit.a;
    }
}
