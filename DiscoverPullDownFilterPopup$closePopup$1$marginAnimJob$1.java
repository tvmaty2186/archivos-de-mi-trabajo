package com.newleaf.app.android.victor.dialog;

import android.animation.ValueAnimator;
import defpackage.j2b;
import defpackage.m55;
import defpackage.qr2;
import defpackage.ra8;
import defpackage.rr2;
import defpackage.ws1;
import defpackage.zl7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.dialog.DiscoverPullDownFilterPopup$closePopup$1$marginAnimJob$1", f = "DiscoverPullDownFilterPopup.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class DiscoverPullDownFilterPopup$closePopup$1$marginAnimJob$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverPullDownFilterPopup$closePopup$1$marginAnimJob$1(c cVar, Continuation<? super DiscoverPullDownFilterPopup$closePopup$1$marginAnimJob$1> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiscoverPullDownFilterPopup$closePopup$1$marginAnimJob$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverPullDownFilterPopup$closePopup$1$marginAnimJob$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        ValueAnimator valueAnimator = this.this$0.l;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
        }
        ValueAnimator valueAnimator2 = this.this$0.l;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator valueAnimator3 = this.this$0.l;
        if (valueAnimator3 != null) {
            valueAnimator3.removeAllListeners();
        }
        c cVar = this.this$0;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, -cVar.a().r.getHeight());
        c cVar2 = this.this$0;
        valueAnimatorOfFloat.setDuration(267L);
        valueAnimatorOfFloat.setInterpolator(zl7.b(0.7f, 0.0f, 0.86f, 0.0f));
        valueAnimatorOfFloat.addUpdateListener(new qr2(cVar2, 1));
        valueAnimatorOfFloat.addListener(new ra8(1, new rr2(cVar2, 0)));
        cVar.l = valueAnimatorOfFloat;
        ValueAnimator valueAnimator4 = this.this$0.l;
        if (valueAnimator4 == null) {
            return null;
        }
        valueAnimator4.start();
        return Unit.a;
    }
}
