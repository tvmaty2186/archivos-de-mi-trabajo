package com.newleaf.app.android.victor.hall.discover.dialog;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.hall.bean.PlayCompletedFeedbackCouponsBean;
import defpackage.j2b;
import defpackage.m55;
import defpackage.n3b;
import defpackage.qp;
import defpackage.tj1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lcom/newleaf/app/android/victor/base/BaseResp;", "Lcom/newleaf/app/android/victor/hall/bean/PlayCompletedFeedbackCouponsBean;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.dialog.CompletedPlayFeedbackDialog$feedback$1$responseBean$3", f = "CompletedPlayFeedbackDialog.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
public final class CompletedPlayFeedbackDialog$feedback$1$responseBean$3 extends SuspendLambda implements Function1<Continuation<? super BaseResp<PlayCompletedFeedbackCouponsBean>>, Object> {
    final /* synthetic */ boolean $isLike;
    int label;
    final /* synthetic */ tj1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompletedPlayFeedbackDialog$feedback$1$responseBean$3(tj1 tj1Var, boolean z, Continuation<? super CompletedPlayFeedbackDialog$feedback$1$responseBean$3> continuation) {
        super(1, continuation);
        this.this$0 = tj1Var;
        this.$isLike = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new CompletedPlayFeedbackDialog$feedback$1$responseBean$3(this.this$0, this.$isLike, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super BaseResp<PlayCompletedFeedbackCouponsBean>> continuation) {
        return ((CompletedPlayFeedbackDialog$feedback$1$responseBean$3) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.b.b(obj);
                return obj;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        n3b n3bVarC = qp.c();
        String bookId = this.this$0.l.getBookId();
        boolean z = this.$isLike;
        this.label = 1;
        Object objE0 = n3bVarC.e0(bookId, z ? 1 : 0, this);
        return objE0 == coroutine_suspended ? coroutine_suspended : objE0;
    }
}
