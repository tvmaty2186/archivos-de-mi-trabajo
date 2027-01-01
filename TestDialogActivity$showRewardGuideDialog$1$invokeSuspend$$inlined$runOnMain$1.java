package com.newleaf.app.android.victor.dialog;

import defpackage.gp2;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ra;
import defpackage.ss;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.dialog.TestDialogActivity$showRewardGuideDialog$1$invokeSuspend$$inlined$runOnMain$1", f = "TestDialogActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class TestDialogActivity$showRewardGuideDialog$1$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref$ObjectRef $lottieResource1$inlined;
    final /* synthetic */ Ref$ObjectRef $lottieResource2$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ TestDialogActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TestDialogActivity$showRewardGuideDialog$1$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, TestDialogActivity testDialogActivity, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2) {
        super(2, continuation);
        this.this$0 = testDialogActivity;
        this.$lottieResource1$inlined = ref$ObjectRef;
        this.$lottieResource2$inlined = ref$ObjectRef2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TestDialogActivity$showRewardGuideDialog$1$invokeSuspend$$inlined$runOnMain$1 testDialogActivity$showRewardGuideDialog$1$invokeSuspend$$inlined$runOnMain$1 = new TestDialogActivity$showRewardGuideDialog$1$invokeSuspend$$inlined$runOnMain$1(continuation, this.this$0, this.$lottieResource1$inlined, this.$lottieResource2$inlined);
        testDialogActivity$showRewardGuideDialog$1$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return testDialogActivity$showRewardGuideDialog$1$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((TestDialogActivity$showRewardGuideDialog$1$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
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
        this.this$0.M = new RewardGuideDialog();
        TestDialogActivity testDialogActivity = this.this$0;
        RewardGuideDialog rewardGuideDialog = testDialogActivity.M;
        if (rewardGuideDialog != null) {
            String str = (String) this.$lottieResource1$inlined.element;
            if (str == null) {
                str = "";
            }
            rewardGuideDialog.f1953i = str;
            String str2 = (String) this.$lottieResource2$inlined.element;
            rewardGuideDialog.j = str2 != null ? str2 : "";
            ((ra) testDialogActivity.B()).t.getGlobalVisibleRect(rewardGuideDialog.k);
            rewardGuideDialog.o = gp2.c;
            rewardGuideDialog.p = ss.e;
            rewardGuideDialog.q = ss.f;
            rewardGuideDialog.show(this.this$0.getSupportFragmentManager(), "RewardGuideDialog");
        }
        return Unit.a;
    }
}
