package com.newleaf.app.android.victor.dialog;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.bean.VipInterestTransferResp;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.m55;
import defpackage.rea;
import defpackage.ws1;
import defpackage.xw5;
import defpackage.xxa;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.dialog.SubscribeInterestTransferDialog$transferVip$1$2$invokeSuspend$$inlined$runOnMain$1", f = "SubscribeInterestTransferDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class SubscribeInterestTransferDialog$transferVip$1$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ BaseResp $resp$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ i this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubscribeInterestTransferDialog$transferVip$1$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, i iVar, BaseResp baseResp) {
        super(2, continuation);
        this.this$0 = iVar;
        this.$resp$inlined = baseResp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SubscribeInterestTransferDialog$transferVip$1$2$invokeSuspend$$inlined$runOnMain$1 subscribeInterestTransferDialog$transferVip$1$2$invokeSuspend$$inlined$runOnMain$1 = new SubscribeInterestTransferDialog$transferVip$1$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.this$0, this.$resp$inlined);
        subscribeInterestTransferDialog$transferVip$1$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return subscribeInterestTransferDialog$transferVip$1$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((SubscribeInterestTransferDialog$transferVip$1$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Account account;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        if (this.this$0.isShowing()) {
            ((xw5) this.this$0.o.getValue()).dismiss();
            boolean zIsSuccess = this.$resp$inlined.isSuccess();
            i iVar = this.this$0;
            if (zIsSuccess) {
                iVar.dismiss();
                rea.j(ji1.o(R.string.benefit_migration_toast_success));
                VipInterestTransferResp vipInterestTransferResp = (VipInterestTransferResp) this.$resp$inlined.data;
                if (vipInterestTransferResp != null && (account = vipInterestTransferResp.getAccount()) != null) {
                    xxa.a.E0(account, true);
                }
                com.newleaf.app.android.victor.manager.a.f();
                Function0 function0 = this.this$0.l;
                if (function0 != null) {
                    function0.invoke();
                }
                LiveEventBus.get(EventBusConfigKt.EVENT_VIP_SUBSCRIBE_SUCCESS).post(Boxing.boxBoolean(true));
                LiveEventBus.get(EventBusConfigKt.EVENT_VIP_SUBSCRIBE_DIALOG_SUCCESS).post("");
            } else {
                Function0 function1 = iVar.m;
                if (function1 != null) {
                    function1.invoke();
                }
                rea.j(ji1.o(R.string.benefit_migration_toast_failed));
            }
        }
        return Unit.a;
    }
}
