package com.newleaf.app.android.victor.hall.discover.dialog;

import android.content.Context;
import com.newleaf.app.android.victor.hall.bean.PlayCompletedFeedbackCouponsBean;
import defpackage.j2b;
import defpackage.lt8;
import defpackage.m55;
import defpackage.op0;
import defpackage.tj1;
import defpackage.vj1;
import defpackage.ws1;
import defpackage.xo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.dialog.CompletedPlayFeedbackDialog$feedback$1", f = "CompletedPlayFeedbackDialog.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, nl = {103}, s = {}, v = 2)
final class CompletedPlayFeedbackDialog$feedback$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isLike;
    int label;
    final /* synthetic */ tj1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompletedPlayFeedbackDialog$feedback$1(tj1 tj1Var, boolean z, Continuation<? super CompletedPlayFeedbackDialog$feedback$1> continuation) {
        super(2, continuation);
        this.this$0 = tj1Var;
        this.$isLike = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CompletedPlayFeedbackDialog$feedback$1(this.this$0, this.$isLike, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CompletedPlayFeedbackDialog$feedback$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objA;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            xo xoVar = new xo(13);
            tj1 tj1Var = this.this$0;
            op0 op0Var = new op0(tj1Var, 17);
            CompletedPlayFeedbackDialog$feedback$1$responseBean$3 completedPlayFeedbackDialog$feedback$1$responseBean$3 = new CompletedPlayFeedbackDialog$feedback$1$responseBean$3(tj1Var, this.$isLike, null);
            this.label = 1;
            objA = com.newleaf.app.android.victor.util.ext.a.a(xoVar, op0Var, completedPlayFeedbackDialog$feedback$1$responseBean$3, this);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            objA = obj;
        }
        PlayCompletedFeedbackCouponsBean playCompletedFeedbackCouponsBean = (PlayCompletedFeedbackCouponsBean) objA;
        if (playCompletedFeedbackCouponsBean != null) {
            tj1 tj1Var2 = this.this$0;
            boolean z = this.$isLike;
            if (playCompletedFeedbackCouponsBean.getCouponInfo() != null) {
                Context context = tj1Var2.d;
                context.getClass();
                new vj1(context, z, playCompletedFeedbackCouponsBean.getCouponInfo(), tj1Var2.l).show();
                com.newleaf.app.android.victor.report.kissreport.c.W(lt8.a, "main_scene", "discover", playCompletedFeedbackCouponsBean.getCouponInfo().getBookId(), "", Boxing.boxInt(0), "movie_ticket", (int) (playCompletedFeedbackCouponsBean.getCouponInfo().isPreview() == 1 ? playCompletedFeedbackCouponsBean.getCouponInfo().getValidCountdownTime() / 86400 : playCompletedFeedbackCouponsBean.getCouponInfo().getDisValidCountdownTime() / 86400), Integer.parseInt(playCompletedFeedbackCouponsBean.getCouponInfo().getCouponNum()), "free_gift_get", "finish_play_feedback", null, null, 0, null, 0, 31744);
                tj1Var2.dismiss();
            } else {
                tj1Var2.dismiss();
            }
        }
        return Unit.a;
    }
}
