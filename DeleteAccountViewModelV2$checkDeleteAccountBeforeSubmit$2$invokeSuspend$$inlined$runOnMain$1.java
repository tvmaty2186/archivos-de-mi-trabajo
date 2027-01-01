package com.newleaf.app.android.victor.profile.setting.deleteaccount.v2;

import com.newleaf.app.android.victor.bean.Account;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountViewModelV2$checkDeleteAccountBeforeSubmit$2$invokeSuspend$$inlined$runOnMain$1", f = "DeleteAccountViewModelV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class DeleteAccountViewModelV2$checkDeleteAccountBeforeSubmit$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Account $account$inlined;
    final /* synthetic */ DeleteAccountInfoResp $data$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeleteAccountViewModelV2$checkDeleteAccountBeforeSubmit$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, b bVar, DeleteAccountInfoResp deleteAccountInfoResp, Account account) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$data$inlined = deleteAccountInfoResp;
        this.$account$inlined = account;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DeleteAccountViewModelV2$checkDeleteAccountBeforeSubmit$2$invokeSuspend$$inlined$runOnMain$1 deleteAccountViewModelV2$checkDeleteAccountBeforeSubmit$2$invokeSuspend$$inlined$runOnMain$1 = new DeleteAccountViewModelV2$checkDeleteAccountBeforeSubmit$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.this$0, this.$data$inlined, this.$account$inlined);
        deleteAccountViewModelV2$checkDeleteAccountBeforeSubmit$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return deleteAccountViewModelV2$checkDeleteAccountBeforeSubmit$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DeleteAccountViewModelV2$checkDeleteAccountBeforeSubmit$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        this.this$0.B = false;
        this.this$0.y = this.$data$inlined.getDeleteCount();
        this.this$0.z = this.$data$inlined.getMaxLimit();
        this.this$0.w = this.$data$inlined.getCancelSubscription();
        this.this$0.x = this.$account$inlined;
        return Unit.a;
    }
}
